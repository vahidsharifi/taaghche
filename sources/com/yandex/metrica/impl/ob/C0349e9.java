package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.e9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0349e9 extends S8 {
    @Override // com.yandex.metrica.impl.ob.S8
    public void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS api_level_info");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS device_id_info");
    }
}
