package com.yandex.metrica.impl.ob;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
class Ra implements InterfaceC0876z8 {

    @NonNull
    private final O8 a;

    public Ra(@NonNull O8 o8, @NonNull String str) {
        this.a = o8;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0876z8
    public void a(@NonNull String str, @NonNull byte[] bArr) {
        SQLiteDatabase sQLiteDatabaseA;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseA = this.a.a();
            if (sQLiteDatabaseA != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("data_key", str);
                    contentValues.put("value", bArr);
                    sQLiteDatabaseA.insertWithOnConflict("binary_data", null, contentValues, 5);
                } catch (Throwable unused) {
                    sQLiteDatabase = sQLiteDatabaseA;
                    sQLiteDatabaseA = sQLiteDatabase;
                }
            }
        } catch (Throwable unused2) {
        }
        this.a.a(sQLiteDatabaseA);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC0876z8
    public void b(@NonNull String str) {
        SQLiteDatabase sQLiteDatabaseA;
        try {
            sQLiteDatabaseA = this.a.a();
            if (sQLiteDatabaseA != null) {
                try {
                    new ContentValues().put("data_key", str);
                    sQLiteDatabaseA.delete("binary_data", "data_key = ?", new String[]{str});
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            sQLiteDatabaseA = null;
        }
        this.a.a(sQLiteDatabaseA);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f A[Catch: all -> 0x0047, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0047, blocks: (B:8:0x001e, B:10:0x0024, B:12:0x002a, B:16:0x003f), top: B:28:0x001e }] */
    @Override // com.yandex.metrica.impl.ob.InterfaceC0876z8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] a(@androidx.annotation.NonNull java.lang.String r12) {
        /*
            r11 = this;
            r0 = 0
            com.yandex.metrica.impl.ob.O8 r1 = r11.a     // Catch: java.lang.Throwable -> L45
            android.database.sqlite.SQLiteDatabase r1 = r1.a()     // Catch: java.lang.Throwable -> L45
            if (r1 == 0) goto L43
            java.lang.String r3 = "binary_data"
            r4 = 0
            java.lang.String r5 = "data_key = ?"
            r10 = 1
            java.lang.String[] r6 = new java.lang.String[r10]     // Catch: java.lang.Throwable -> L43
            r2 = 0
            r6[r2] = r12     // Catch: java.lang.Throwable -> L43
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r1
            android.database.Cursor r12 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L43
            if (r12 == 0) goto L3d
            int r2 = r12.getCount()     // Catch: java.lang.Throwable -> L47
            if (r2 != r10) goto L3d
            boolean r2 = r12.moveToFirst()     // Catch: java.lang.Throwable -> L47
            if (r2 == 0) goto L3d
            java.lang.String r2 = "value"
            int r2 = r12.getColumnIndexOrThrow(r2)     // Catch: java.lang.Throwable -> L47
            byte[] r0 = r12.getBlob(r2)     // Catch: java.lang.Throwable -> L47
            com.yandex.metrica.impl.ob.U2.a(r12)
            com.yandex.metrica.impl.ob.O8 r12 = r11.a
            r12.a(r1)
            return r0
        L3d:
            if (r12 == 0) goto L47
            r12.getCount()     // Catch: java.lang.Throwable -> L47
            goto L47
        L43:
            r12 = r0
            goto L47
        L45:
            r12 = r0
            r1 = r12
        L47:
            com.yandex.metrica.impl.ob.U2.a(r12)
            com.yandex.metrica.impl.ob.O8 r12 = r11.a
            r12.a(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.Ra.a(java.lang.String):byte[]");
    }
}
