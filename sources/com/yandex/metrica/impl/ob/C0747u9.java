package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0747u9 extends S8 {
    @Override // com.yandex.metrica.impl.ob.S8
    public void a(@NonNull SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(String.format(Locale.US, "ALTER TABLE %s ADD COLUMN %s INTEGER DEFAULT %d", "reports", "first_occurrence_status", 0));
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS binary_data (data_key TEXT PRIMARY KEY,value BLOB)");
    }
}
