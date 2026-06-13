package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class Q8 implements O8 {
    private final C0796w8 a;

    public Q8(C0796w8 c0796w8) {
        this.a = c0796w8;
    }

    @Override // com.yandex.metrica.impl.ob.O8
    @Nullable
    public SQLiteDatabase a() {
        try {
            return this.a.getWritableDatabase();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.yandex.metrica.impl.ob.O8
    public void a(@Nullable SQLiteDatabase sQLiteDatabase) {
    }
}
