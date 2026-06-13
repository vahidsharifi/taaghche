package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.Closeable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0796w8 extends SQLiteOpenHelper implements Closeable {

    @NonNull
    private final String a;
    private final Lm b;
    public final F8 c;

    public C0796w8(Context context, @NonNull String str, F8 f8) {
        this(context, str, f8, Cm.a());
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @Nullable
    public SQLiteDatabase getReadableDatabase() {
        try {
            return super.getReadableDatabase();
        } catch (Throwable th) {
            this.b.a(th, "", new Object[0]);
            this.b.b("Could not get readable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.a);
            ((Qh) Rh.a()).reportError("db_read_error", th);
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @Nullable
    public SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (Throwable th) {
            this.b.a(th, "", new Object[0]);
            this.b.b("Could not get writable database %s due to an exception. AppMetrica SDK may behave unexpectedly.", this.a);
            ((Qh) Rh.a()).reportError("db_write_error", th);
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.c.a(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.c.a(sQLiteDatabase, i, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        this.c.b(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.c.b(sQLiteDatabase, i, i2);
    }

    @VisibleForTesting
    public C0796w8(Context context, @NonNull String str, F8 f8, @NonNull Lm lm) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, R8.a);
        this.c = f8;
        this.a = str;
        this.b = lm;
    }
}
