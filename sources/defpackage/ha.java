package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ha implements oa {
    public final /* synthetic */ la a;

    public ha(la laVar) {
        this.a = laVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0017 A[Catch: all -> 0x0035, TryCatch #1 {, blocks: (B:4:0x0003, B:13:0x0011, B:18:0x0017, B:20:0x0024, B:21:0x0028, B:15:0x0013, B:28:0x0033, B:29:0x0034, B:5:0x0004, B:11:0x000e, B:25:0x0030, B:26:0x0031, B:6:0x0005), top: B:34:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(@androidx.annotation.NonNull java.lang.Runnable r5, java.lang.Runnable r6) {
        /*
            r4 = this;
            la r0 = r4.a
            monitor-enter(r0)
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L35
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L32
            android.app.Application r1 = r0.a     // Catch: java.lang.Throwable -> L2f
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Ld
            r1 = 1
            goto Le
        Ld:
            r1 = 0
        Le:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L13
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            goto L15
        L13:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            r2 = 0
        L15:
            if (r2 == 0) goto L2d
            ja r1 = new ja     // Catch: java.lang.Throwable -> L35
            r1.<init>(r0, r5, r6)     // Catch: java.lang.Throwable -> L35
            java.lang.Thread r6 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L35
            android.os.HandlerThread r2 = r0.k     // Catch: java.lang.Throwable -> L35
            if (r6 != r2) goto L28
            r5.run()     // Catch: java.lang.Throwable -> L35
            goto L2d
        L28:
            android.os.Handler r5 = r0.l     // Catch: java.lang.Throwable -> L35
            r5.post(r1)     // Catch: java.lang.Throwable -> L35
        L2d:
            monitor-exit(r0)
            return
        L2f:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r5     // Catch: java.lang.Throwable -> L32
        L32:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L35
            throw r5     // Catch: java.lang.Throwable -> L35
        L35:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ha.a(java.lang.Runnable, java.lang.Runnable):void");
    }
}
