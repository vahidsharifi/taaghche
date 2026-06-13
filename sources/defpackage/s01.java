package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class s01<T> implements vz0 {
    public final /* synthetic */ vz0<xh1<? extends T>> a;
    public final /* synthetic */ ys2 b;

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1", f = "Transform.kt", l = {65}, m = "emit")
    public static final class a extends z90 {
        public /* synthetic */ Object a;
        public final /* synthetic */ s01<T> b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(s01<? super T> s01Var, x90<? super a> x90Var) {
            super(x90Var);
            this.b = s01Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s01(vz0<? super xh1<? extends T>> vz0Var, ys2 ys2Var) {
        this.a = vz0Var;
        this.b = ys2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(T r8, defpackage.x90<? super defpackage.jq3> r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof s01.a
            if (r0 == 0) goto L13
            r0 = r9
            s01$a r0 = (s01.a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            s01$a r0 = new s01$a
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.jk2.r(r9)
            goto L4c
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L2f:
            defpackage.jk2.r(r9)
            vz0<xh1<? extends T>> r9 = r7.a
            xh1 r2 = new xh1
            ys2 r4 = r7.b
            int r5 = r4.a
            int r6 = r5 + 1
            r4.a = r6
            if (r5 < 0) goto L4f
            r2.<init>(r5, r8)
            r0.c = r3
            java.lang.Object r8 = r9.emit(r2, r0)
            if (r8 != r1) goto L4c
            return r1
        L4c:
            jq3 r8 = defpackage.jq3.a
            return r8
        L4f:
            java.lang.ArithmeticException r8 = new java.lang.ArithmeticException
            java.lang.String r9 = "Index overflow has happened"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s01.emit(java.lang.Object, x90):java.lang.Object");
    }
}
