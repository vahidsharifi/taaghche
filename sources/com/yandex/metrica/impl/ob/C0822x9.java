package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.x9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0822x9 extends S8 {
    @Override // com.yandex.metrica.impl.ob.S8
    public void a(@NonNull SQLiteDatabase sQLiteDatabase) {
        Locale locale = Locale.US;
        sQLiteDatabase.execSQL(String.format(locale, "ALTER TABLE %s ADD COLUMN %s INTEGER DEFAULT %d", "reports", "global_number", 0));
        sQLiteDatabase.execSQL(String.format(locale, "ALTER TABLE %s ADD COLUMN %s INTEGER DEFAULT %d", "reports", "number_of_type", 0));
    }
}
