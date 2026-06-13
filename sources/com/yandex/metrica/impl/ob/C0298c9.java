package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;
import com.yandex.metrica.impl.ob.R8;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.c9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0298c9 extends S8 {
    @Override // com.yandex.metrica.impl.ob.S8
    public void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS device_id_info");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS api_level_info");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS preferences");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS startup");
        sQLiteDatabase.execSQL(R8.a.b.b);
        sQLiteDatabase.execSQL(R8.a.InterfaceC0119a.b);
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS permissions");
    }
}
