package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class g01<T> implements vz0 {
    public final /* synthetic */ vz0<T> a;
    public final /* synthetic */ zs2<Throwable> b;

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", l = {158}, m = "emit")
    public static final class a extends z90 {
        public g01 a;
        public /* synthetic */ Object b;
        public final /* synthetic */ g01<T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(g01<? super T> g01Var, x90<? super a> x90Var) {
            super(x90Var);
            this.c = g01Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g01(vz0<? super T> vz0Var, zs2<Throwable> zs2Var) {
        this.a = vz0Var;
        this.b = zs2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(T r5, defpackage.x90<? super defpackage.jq3> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof g01.a
            if (r0 == 0) goto L13
            r0 = r6
            g01$a r0 = (g01.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            g01$a r0 = new g01$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            g01 r5 = r0.a
            defpackage.jk2.r(r6)     // Catch: java.lang.Throwable -> L29
            goto L43
        L29:
            r6 = move-exception
            goto L49
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            defpackage.jk2.r(r6)
            vz0<T> r6 = r4.a     // Catch: java.lang.Throwable -> L46
            r0.a = r4     // Catch: java.lang.Throwable -> L46
            r0.d = r3     // Catch: java.lang.Throwable -> L46
            java.lang.Object r5 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L46
            if (r5 != r1) goto L43
            return r1
        L43:
            jq3 r5 = defpackage.jq3.a
            return r5
        L46:
            r5 = move-exception
            r6 = r5
            r5 = r4
        L49:
            zs2<java.lang.Throwable> r5 = r5.b
            r5.a = r6
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g01.emit(java.lang.Object, x90):java.lang.Object");
    }
}
