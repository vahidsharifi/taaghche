package com.google.android.gms.internal.clearcut;

import android.os.Build;
import android.os.UserManager;

/* JADX INFO: loaded from: classes2.dex */
public class zzaa {
    public static volatile UserManager a;
    public static volatile boolean b;

    static {
        b = !(Build.VERSION.SDK_INT >= 24);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean zze(android.content.Context r4) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 24
            r2 = 0
            r3 = 1
            if (r0 < r1) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            if (r0 == 0) goto L41
            boolean r0 = com.google.android.gms.internal.clearcut.zzaa.b
            if (r0 != 0) goto L3e
            android.os.UserManager r0 = com.google.android.gms.internal.clearcut.zzaa.a
            if (r0 != 0) goto L33
            java.lang.Class<com.google.android.gms.internal.clearcut.zzaa> r1 = com.google.android.gms.internal.clearcut.zzaa.class
            monitor-enter(r1)
            android.os.UserManager r0 = com.google.android.gms.internal.clearcut.zzaa.a     // Catch: java.lang.Throwable -> L30
            if (r0 != 0) goto L2e
            java.lang.Class<android.os.UserManager> r0 = android.os.UserManager.class
            java.lang.Object r4 = r4.getSystemService(r0)     // Catch: java.lang.Throwable -> L30
            android.os.UserManager r4 = (android.os.UserManager) r4     // Catch: java.lang.Throwable -> L30
            com.google.android.gms.internal.clearcut.zzaa.a = r4     // Catch: java.lang.Throwable -> L30
            if (r4 != 0) goto L2d
            com.google.android.gms.internal.clearcut.zzaa.b = r3     // Catch: java.lang.Throwable -> L30
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L30
            r0 = 1
            goto L3e
        L2d:
            r0 = r4
        L2e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L30
            goto L33
        L30:
            r4 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L30
            throw r4
        L33:
            boolean r0 = r0.isUserUnlocked()
            com.google.android.gms.internal.clearcut.zzaa.b = r0
            if (r0 == 0) goto L3e
            r4 = 0
            com.google.android.gms.internal.clearcut.zzaa.a = r4
        L3e:
            if (r0 != 0) goto L41
            return r3
        L41:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.clearcut.zzaa.zze(android.content.Context):boolean");
    }
}
