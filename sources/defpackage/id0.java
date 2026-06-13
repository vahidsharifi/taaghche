package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import nene.downloadmanager.exceptions.NeneException;
import nene.downloadmanager.exceptions.NeneRuntimeException;

/* JADX INFO: loaded from: classes3.dex */
public class id0 extends SQLiteOpenHelper {
    public static final String b = f72.b("DatabaseHelper");
    public static final String[] c = {"_id", "sourceUrl", "destFilePath", "key", w61.COL_TAG, "status", "detailedStatus", "serverSize", "localSize", CrashlyticsController.FIREBASE_TIMESTAMP};
    public boolean a;

    public id0(Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, 6);
        this.a = false;
    }

    public static byte[] I(Object obj) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            objectOutputStream.writeObject(obj);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                objectOutputStream.close();
            } catch (IOException e2) {
                f72.h(b, e2);
            }
            return byteArray;
        } catch (IOException e3) {
            e = e3;
            throw new NeneException("IOException when serializing", e);
        } catch (Throwable th2) {
            th = th2;
            objectOutputStream2 = objectOutputStream;
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e4) {
                    f72.h(b, e4);
                }
            }
            throw th;
        }
    }

    public static ContentValues g(xm0 xm0Var) {
        ContentValues contentValues = new ContentValues();
        String[] strArr = c;
        contentValues.put(strArr[0], Integer.valueOf(xm0Var.a));
        contentValues.put(strArr[1], xm0Var.b);
        contentValues.put(strArr[2], xm0Var.c);
        contentValues.put(strArr[3], xm0Var.d);
        try {
            contentValues.put(strArr[4], I(xm0Var.e));
            contentValues.put(strArr[5], Integer.valueOf(xm0Var.f));
            contentValues.put(strArr[6], Integer.valueOf(xm0Var.g));
            contentValues.put(strArr[7], Long.valueOf(xm0Var.h));
            contentValues.put(strArr[8], Long.valueOf(xm0Var.i));
            contentValues.put(strArr[9], Long.valueOf(xm0Var.j));
            int length = strArr.length;
            return contentValues;
        } catch (NeneException e) {
            StringBuilder sbA = p12.a("Exception when serializing, ");
            sbA.append(xm0Var.e);
            throw new NeneRuntimeException(sbA.toString(), e);
        }
    }

    public static xm0 x(Cursor cursor) throws Throwable {
        Throwable th;
        ObjectInputStream objectInputStream;
        int length = c.length;
        cursor.getColumnCount();
        int i = cursor.getInt(0);
        String string = cursor.getString(1);
        String string2 = cursor.getString(2);
        String string3 = cursor.getString(3);
        try {
            try {
                objectInputStream = new ObjectInputStream(new ByteArrayInputStream(cursor.getBlob(4)));
            } catch (Throwable th2) {
                th = th2;
                objectInputStream = null;
            }
        } catch (IOException e) {
            e = e;
        } catch (ClassNotFoundException e2) {
            e = e2;
        }
        try {
            Object object = objectInputStream.readObject();
            try {
                objectInputStream.close();
            } catch (IOException e3) {
                f72.h(b, e3);
            }
            xm0 xm0Var = new xm0(i, string, string2, string3, object, cursor.getInt(5), cursor.getInt(6), cursor.getLong(7), cursor.getLong(8), cursor.getLong(9));
            int length2 = c.length;
            return xm0Var;
        } catch (IOException e4) {
            e = e4;
            throw new NeneException("Exception in deserialization", e);
        } catch (ClassNotFoundException e5) {
            e = e5;
            throw new NeneException("Exception in deserialization", e);
        } catch (Throwable th3) {
            th = th3;
            if (objectInputStream == null) {
                throw th;
            }
            try {
                objectInputStream.close();
                throw th;
            } catch (IOException e6) {
                f72.h(b, e6);
                throw th;
            }
        }
    }

    public long E(xm0 xm0Var) {
        xm0Var.j = System.currentTimeMillis();
        ContentValues contentValuesG = g(xm0Var);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        long jInsert = writableDatabase.insert("DownloadItem", null, contentValuesG);
        writableDatabase.close();
        return jInsert;
    }

    public int N(xm0 xm0Var) {
        ContentValues contentValuesG = g(xm0Var);
        SQLiteDatabase writableDatabase = getWritableDatabase();
        int iUpdate = writableDatabase.update("DownloadItem", contentValuesG, h0.a(new StringBuilder(), c[0], "=?"), new String[]{Integer.toString(xm0Var.a)});
        writableDatabase.close();
        return iUpdate;
    }

    public void a() {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.delete("DownloadItem", null, null);
        writableDatabase.close();
    }

    public int b(xm0 xm0Var) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        int iDelete = writableDatabase.delete("DownloadItem", h0.a(new StringBuilder(), c[0], "=?"), new String[]{Integer.toString(xm0Var.a)});
        writableDatabase.close();
        return iDelete;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.a = true;
        sQLiteDatabase.execSQL("CREATE TABLE DownloadItem(\"_id\" INTEGER PRIMARY KEY NOT NULL , \"sourceUrl\" TEXT , \"destFilePath\" TEXT , \"key\" TEXT , \"tag\" BLOB , \"status\" INTEGER NOT NULL , \"detailedStatus\" INTEGER NOT NULL , \"serverSize\" INTEGER NOT NULL , \"localSize\" INTEGER NOT NULL , \"timestamp\" INTEGER NOT NULL);");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.a = true;
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS DownloadItem");
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.a = true;
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS DownloadItem");
        onCreate(sQLiteDatabase);
    }

    public String toString() {
        return getClass().getSimpleName() + ".toString(): This method implementation is commented because of poor performance. Uncomment the code to get whole database in a String.";
    }

    public List<xm0> y() {
        Cursor cursorQuery = null;
        try {
            ArrayList arrayList = new ArrayList();
            cursorQuery = getReadableDatabase().query("DownloadItem", c, null, null, null, null, null);
            cursorQuery.moveToFirst();
            while (!cursorQuery.isAfterLast()) {
                arrayList.add(x(cursorQuery));
                cursorQuery.moveToNext();
            }
            cursorQuery.close();
            return arrayList;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }
}
