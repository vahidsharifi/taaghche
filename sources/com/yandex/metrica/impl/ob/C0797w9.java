package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.w9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0797w9 extends S8 {
    @Override // com.yandex.metrica.impl.ob.S8
    public void a(@NonNull SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete("reports", "session_id = ?", new String[]{String.valueOf(-2L)});
        sQLiteDatabase.delete("sessions", "id = ?", new String[]{String.valueOf(-2L)});
    }
}
