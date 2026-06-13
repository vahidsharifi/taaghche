package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class y03 {

    @ie0(c = "ir.taaghche.repository.utils.SafeApiCallKt", f = "safeApiCall.kt", l = {11}, m = "safeApiCall")
    public static final class a<T> extends z90 {
        public /* synthetic */ Object a;
        public int b;

        public a(x90<? super a> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return y03.a(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> java.lang.Object a(defpackage.y31<? super defpackage.x90<? super defpackage.ox2<T>>, ? extends java.lang.Object> r4, defpackage.x90<? super defpackage.zx2<? extends T>> r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof y03.a
            if (r0 == 0) goto L13
            r0 = r5
            y03$a r0 = (y03.a) r0
            int r1 = r0.b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b = r1
            goto L18
        L13:
            y03$a r0 = new y03$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.jk2.r(r5)     // Catch: java.lang.Exception -> L57
            goto L3b
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            defpackage.jk2.r(r5)
            r0.b = r3     // Catch: java.lang.Exception -> L57
            java.lang.Object r5 = r4.invoke(r0)     // Catch: java.lang.Exception -> L57
            if (r5 != r1) goto L3b
            return r1
        L3b:
            ox2 r5 = (defpackage.ox2) r5     // Catch: java.lang.Exception -> L57
            boolean r4 = r5.b()     // Catch: java.lang.Exception -> L57
            if (r4 == 0) goto L4d
            T r4 = r5.b     // Catch: java.lang.Exception -> L57
            if (r4 == 0) goto L4d
            zx2$c r5 = new zx2$c     // Catch: java.lang.Exception -> L57
            r5.<init>(r4)     // Catch: java.lang.Exception -> L57
            return r5
        L4d:
            zx2$b r4 = new zx2$b     // Catch: java.lang.Exception -> L57
            nx2 r5 = r5.a     // Catch: java.lang.Exception -> L57
            java.lang.String r5 = r5.d     // Catch: java.lang.Exception -> L57
            r4.<init>(r5)     // Catch: java.lang.Exception -> L57
            return r4
        L57:
            r4 = move-exception
            boolean r5 = r4 instanceof retrofit2.HttpException
            if (r5 == 0) goto L64
            zx2$b r4 = new zx2$b
            java.lang.String r5 = "HttpException"
            r4.<init>(r5)
            goto L77
        L64:
            boolean r4 = r4 instanceof java.io.IOException
            if (r4 == 0) goto L70
            zx2$b r4 = new zx2$b
            java.lang.String r5 = "IOException"
            r4.<init>(r5)
            goto L77
        L70:
            zx2$b r4 = new zx2$b
            java.lang.String r5 = "error"
            r4.<init>(r5)
        L77:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y03.a(y31, x90):java.lang.Object");
    }
}
