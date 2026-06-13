package defpackage;

import defpackage.ua0;

/* JADX INFO: loaded from: classes3.dex */
public final class q5 extends p implements ua0 {
    private volatile Object _preHandler;

    public q5() {
        super(ua0.a.a);
        this._preHandler = this;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    @Override // defpackage.ua0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleException(java.lang.Throwable r7) {
        /*
            r6 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 1
            r2 = 0
            r3 = 26
            if (r3 > r0) goto Le
            r3 = 28
            if (r0 >= r3) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            if (r0 == 0) goto L59
            java.lang.Object r0 = r6._preHandler
            r3 = 0
            if (r0 == r6) goto L19
            java.lang.reflect.Method r0 = (java.lang.reflect.Method) r0
            goto L3f
        L19:
            java.lang.Class<java.lang.Thread> r0 = java.lang.Thread.class
            java.lang.String r4 = "getUncaughtExceptionPreHandler"
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L3c
            java.lang.reflect.Method r0 = r0.getDeclaredMethod(r4, r5)     // Catch: java.lang.Throwable -> L3c
            int r4 = r0.getModifiers()     // Catch: java.lang.Throwable -> L3c
            boolean r4 = java.lang.reflect.Modifier.isPublic(r4)     // Catch: java.lang.Throwable -> L3c
            if (r4 == 0) goto L38
            int r4 = r0.getModifiers()     // Catch: java.lang.Throwable -> L3c
            boolean r4 = java.lang.reflect.Modifier.isStatic(r4)     // Catch: java.lang.Throwable -> L3c
            if (r4 == 0) goto L38
            goto L39
        L38:
            r1 = 0
        L39:
            if (r1 == 0) goto L3c
            goto L3d
        L3c:
            r0 = r3
        L3d:
            r6._preHandler = r0
        L3f:
            if (r0 == 0) goto L48
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.Object r0 = r0.invoke(r3, r1)
            goto L49
        L48:
            r0 = r3
        L49:
            boolean r1 = r0 instanceof java.lang.Thread.UncaughtExceptionHandler
            if (r1 == 0) goto L50
            r3 = r0
            java.lang.Thread$UncaughtExceptionHandler r3 = (java.lang.Thread.UncaughtExceptionHandler) r3
        L50:
            if (r3 == 0) goto L59
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r3.uncaughtException(r0, r7)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q5.handleException(java.lang.Throwable):void");
    }
}
