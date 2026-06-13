package com.yandex.metrica.impl.ob;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class P7 implements Wm<File, K7, String> {

    @NonNull
    private final C0820x7 a;

    @VisibleForTesting
    public P7(@NonNull C0820x7 c0820x7) {
        this.a = c0820x7;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #0 {all -> 0x003b, blocks: (B:3:0x0001, B:5:0x0007, B:9:0x0018, B:13:0x0021, B:15:0x0027, B:11:0x001d), top: B:20:0x0001 }] */
    @Override // com.yandex.metrica.impl.ob.Wm
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a(@androidx.annotation.NonNull java.io.File r4, @androidx.annotation.NonNull com.yandex.metrica.impl.ob.K7 r5) {
        /*
            r3 = this;
            r0 = 0
            java.lang.String r4 = r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L3b
            if (r4 == 0) goto L20
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L3b
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L3b
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L1c
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L1c
            r1 = 2147483647(0x7fffffff, float:NaN)
            byte[] r1 = com.yandex.metrica.impl.ob.V0.a(r4, r1)     // Catch: java.lang.Throwable -> L1d
            com.yandex.metrica.impl.ob.U2.a(r4)     // Catch: java.lang.Throwable -> L3b
            goto L21
        L1c:
            r4 = r0
        L1d:
            com.yandex.metrica.impl.ob.U2.a(r4)     // Catch: java.lang.Throwable -> L3b
        L20:
            r1 = r0
        L21:
            boolean r4 = com.yandex.metrica.impl.ob.U2.a(r1)     // Catch: java.lang.Throwable -> L3b
            if (r4 != 0) goto L3b
            com.yandex.metrica.impl.ob.x7 r4 = r3.a     // Catch: java.lang.Throwable -> L3b
            com.yandex.metrica.impl.ob.L7 r2 = new com.yandex.metrica.impl.ob.L7     // Catch: java.lang.Throwable -> L3b
            r2.<init>(r1, r5)     // Catch: java.lang.Throwable -> L3b
            com.yandex.metrica.impl.ob.Of r4 = r4.b(r2)     // Catch: java.lang.Throwable -> L3b
            byte[] r4 = com.yandex.metrica.impl.ob.AbstractC0339e.a(r4)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r4 = com.yandex.metrica.impl.ob.V0.a(r4)     // Catch: java.lang.Throwable -> L3b
            return r4
        L3b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.P7.a(java.io.File, com.yandex.metrica.impl.ob.K7):java.lang.String");
    }
}
