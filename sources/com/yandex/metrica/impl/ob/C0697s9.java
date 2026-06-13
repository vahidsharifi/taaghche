package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0697s9 extends S8 {
    @Override // com.yandex.metrica.impl.ob.S8
    public void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE sessions ADD COLUMN obtained_before_first_sync INTEGER DEFAULT 0");
    }
}
