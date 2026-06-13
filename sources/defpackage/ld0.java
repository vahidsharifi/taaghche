package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteQueryBuilder;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class ld0 implements Closeable {
    public static final String[] e = {"oid"};
    public final Context a;
    public final ContentValues b;
    public final a c;
    public kd0 d;

    public interface a {
    }

    public ld0(Context context, ContentValues contentValues, @NonNull a aVar) {
        this.a = context;
        this.b = contentValues;
        this.c = aVar;
        this.d = new kd0(this, context);
    }

    public final long E(@NonNull ContentValues contentValues) {
        Long lValueOf = null;
        Cursor cursorX = null;
        while (lValueOf == null) {
            try {
                try {
                    lValueOf = Long.valueOf(y().insertOrThrow("logs", null, contentValues));
                } catch (SQLiteFullException e2) {
                    if (cursorX == null) {
                        String asString = contentValues.getAsString(Constants.FirelogAnalytics.PARAM_PRIORITY);
                        SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
                        sQLiteQueryBuilder.appendWhere("priority <= ?");
                        cursorX = x(sQLiteQueryBuilder, e, new String[]{asString}, "priority , oid");
                    }
                    if (!cursorX.moveToNext()) {
                        throw e2;
                    }
                    b(cursorX.getLong(0));
                }
            } catch (RuntimeException unused) {
                lValueOf = -1L;
                String.format("Failed to insert values (%s) to database %s.", contentValues.toString(), "com.microsoft.appcenter.persistence");
            }
        }
        if (cursorX != null) {
            try {
                cursorX.close();
            } catch (RuntimeException unused2) {
            }
        }
        return lValueOf.longValue();
    }

    public final ContentValues a(Cursor cursor) {
        ContentValues contentValues = this.b;
        ContentValues contentValues2 = new ContentValues();
        for (int i = 0; i < cursor.getColumnCount(); i++) {
            if (!cursor.isNull(i)) {
                String columnName = cursor.getColumnName(i);
                if (columnName.equals("oid")) {
                    contentValues2.put(columnName, Long.valueOf(cursor.getLong(i)));
                } else {
                    Object obj = contentValues.get(columnName);
                    if (obj instanceof byte[]) {
                        contentValues2.put(columnName, cursor.getBlob(i));
                    } else if (obj instanceof Double) {
                        contentValues2.put(columnName, Double.valueOf(cursor.getDouble(i)));
                    } else if (obj instanceof Float) {
                        contentValues2.put(columnName, Float.valueOf(cursor.getFloat(i)));
                    } else if (obj instanceof Integer) {
                        contentValues2.put(columnName, Integer.valueOf(cursor.getInt(i)));
                    } else if (obj instanceof Long) {
                        contentValues2.put(columnName, Long.valueOf(cursor.getLong(i)));
                    } else if (obj instanceof Short) {
                        contentValues2.put(columnName, Short.valueOf(cursor.getShort(i)));
                    } else if (obj instanceof Boolean) {
                        contentValues2.put(columnName, Boolean.valueOf(cursor.getInt(i) == 1));
                    } else {
                        contentValues2.put(columnName, cursor.getString(i));
                    }
                }
            }
        }
        return contentValues2;
    }

    public final void b(@IntRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_LONG) long j) {
        g("oid", Long.valueOf(j));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.d.close();
        } catch (RuntimeException unused) {
        }
    }

    public final int g(@NonNull String str, @Nullable Object obj) {
        String[] strArr = {String.valueOf(obj)};
        try {
            return y().delete("logs", str + " = ?", strArr);
        } catch (RuntimeException unused) {
            String.format("Failed to delete values that match condition=\"%s\" and values=\"%s\" from database %s.", th3.a(str, " = ?"), Arrays.toString(strArr), "com.microsoft.appcenter.persistence");
            return 0;
        }
    }

    public final Cursor x(@Nullable SQLiteQueryBuilder sQLiteQueryBuilder, String[] strArr, @Nullable String[] strArr2, @Nullable String str) {
        sQLiteQueryBuilder.setTables("logs");
        return sQLiteQueryBuilder.query(y(), strArr, null, strArr2, null, null, str);
    }

    @VisibleForTesting
    public final SQLiteDatabase y() {
        try {
            return this.d.getWritableDatabase();
        } catch (RuntimeException unused) {
            this.a.deleteDatabase("com.microsoft.appcenter.persistence");
            return this.d.getWritableDatabase();
        }
    }
}
