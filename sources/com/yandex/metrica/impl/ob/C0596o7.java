package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.o7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0596o7 {
    public static final C0596o7 a = new C0596o7();

    private C0596o7() {
    }

    public static final C0571n7 a(Throwable th) {
        return a.a(th, 1, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final com.yandex.metrica.impl.ob.C0571n7 a(java.lang.Throwable r10, int r11, int r12) {
        /*
            r9 = this;
            java.lang.Class r0 = r10.getClass()
            java.lang.String r2 = r0.getName()
            java.lang.String r3 = r10.getMessage()
            r0 = 0
            java.lang.StackTraceElement[] r1 = r10.getStackTrace()     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            java.lang.StackTraceElement[] r1 = new java.lang.StackTraceElement[r0]
        L14:
            java.lang.String r4 = "Utils.getStackTraceSafely(throwable)"
            defpackage.kb.e(r1, r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = r1.length
            r4.<init>(r5)
            int r5 = r1.length
            r6 = 0
        L21:
            if (r6 >= r5) goto L30
            r7 = r1[r6]
            com.yandex.metrica.impl.ob.l7 r8 = new com.yandex.metrica.impl.ob.l7
            r8.<init>(r7)
            r4.add(r8)
            int r6 = r6 + 1
            goto L21
        L30:
            java.lang.Throwable r10 = r10.getCause()
            r1 = 0
            if (r10 == 0) goto L4e
            if (r12 >= r11) goto L3b
            r5 = 1
            goto L3c
        L3b:
            r5 = 0
        L3c:
            if (r5 == 0) goto L3f
            goto L40
        L3f:
            r10 = r1
        L40:
            if (r10 == 0) goto L4e
            com.yandex.metrica.impl.ob.o7 r5 = com.yandex.metrica.impl.ob.C0596o7.a
            int r6 = r12 + 1
            r7 = 30
            com.yandex.metrica.impl.ob.n7 r10 = r5.a(r10, r7, r6)
            r5 = r10
            goto L4f
        L4e:
            r5 = r1
        L4f:
            r10 = 19
            boolean r10 = com.yandex.metrica.impl.ob.U2.a(r10)
            if (r10 == 0) goto L60
            if (r12 >= r11) goto L60
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>(r0)
            r6 = r10
            goto L61
        L60:
            r6 = r1
        L61:
            com.yandex.metrica.impl.ob.n7 r10 = new com.yandex.metrica.impl.ob.n7
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.metrica.impl.ob.C0596o7.a(java.lang.Throwable, int, int):com.yandex.metrica.impl.ob.n7");
    }
}
