package com.yandex.metrica.impl.ob;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.m9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0548m9 extends S8 {
    @Override // com.yandex.metrica.impl.ob.S8
    public void a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE reports ADD COLUMN environment TEXT ");
        sQLiteDatabase.execSQL("ALTER TABLE reports ADD COLUMN user_info TEXT ");
        StringBuilder sb = new StringBuilder();
        sb.append("ALTER TABLE ");
        sb.append("reports");
        defpackage.i0.c(sb, " ADD COLUMN ", "session_type", " INTEGER DEFAULT ");
        EnumC0874z6 enumC0874z6 = EnumC0874z6.FOREGROUND;
        sb.append(enumC0874z6.a());
        sQLiteDatabase.execSQL(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UPDATE ");
        sb2.append("reports");
        defpackage.i0.c(sb2, " SET ", "session_type", " = ");
        EnumC0874z6 enumC0874z62 = EnumC0874z6.BACKGROUND;
        sb2.append(enumC0874z62.a());
        sb2.append(" WHERE ");
        sb2.append("session_id");
        sb2.append(" = ");
        sb2.append(-2L);
        sQLiteDatabase.execSQL(sb2.toString());
        sQLiteDatabase.execSQL("ALTER TABLE sessions ADD COLUMN server_time_offset INTEGER ");
        StringBuilder sb3 = new StringBuilder();
        defpackage.i0.d(sb3, "ALTER TABLE ", "sessions", " ADD COLUMN ", "type");
        sb3.append(" INTEGER DEFAULT ");
        sb3.append(enumC0874z6.a());
        sQLiteDatabase.execSQL(sb3.toString());
        StringBuilder sb4 = new StringBuilder();
        sb4.append("UPDATE ");
        defpackage.i0.d(sb4, "sessions", " SET ", "type", " = ");
        sb4.append(enumC0874z62.a());
        sb4.append(" WHERE ");
        sb4.append("id");
        sb4.append(" = ");
        sb4.append(-2L);
        sQLiteDatabase.execSQL(sb4.toString());
    }
}
