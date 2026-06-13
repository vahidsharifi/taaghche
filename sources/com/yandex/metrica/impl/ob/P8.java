package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public class P8 implements O8 {
    private final Context a;
    private final String b;

    @NonNull
    private final F8 c;

    @NonNull
    private final C0363en d;
    private C0796w8 e;

    @VisibleForTesting
    public P8(@NonNull Context context, @NonNull String str, @NonNull C0363en c0363en, @NonNull F8 f8) {
        this.a = context;
        this.b = str;
        this.d = c0363en;
        this.c = f8;
    }

    @Override // com.yandex.metrica.impl.ob.O8
    @Nullable
    @WorkerThread
    public synchronized SQLiteDatabase a() {
        C0796w8 c0796w8;
        try {
            this.d.a();
            c0796w8 = new C0796w8(this.a, this.b, this.c);
            this.e = c0796w8;
        } catch (Throwable unused) {
            return null;
        }
        return c0796w8.getWritableDatabase();
    }

    @Override // com.yandex.metrica.impl.ob.O8
    @WorkerThread
    public synchronized void a(@Nullable SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase != null) {
            try {
                sQLiteDatabase.close();
            } catch (Throwable unused) {
            }
        }
        U2.a((Closeable) this.e);
        this.d.b();
        this.e = null;
    }
}
