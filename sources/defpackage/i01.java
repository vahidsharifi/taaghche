package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class i01<T> implements vz0 {
    public final /* synthetic */ ys2 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ vz0<T> c;

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", f = "Limit.kt", l = {25}, m = "emit")
    public static final class a extends z90 {
        public /* synthetic */ Object a;
        public final /* synthetic */ i01<T> b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(i01<? super T> i01Var, x90<? super a> x90Var) {
            super(x90Var);
            this.b = i01Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return this.b.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i01(ys2 ys2Var, int i, vz0<? super T> vz0Var) {
        this.a = ys2Var;
        this.b = i;
        this.c = vz0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(T r6, defpackage.x90<? super defpackage.jq3> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof i01.a
            if (r0 == 0) goto L13
            r0 = r7
            i01$a r0 = (i01.a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            i01$a r0 = new i01$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            defpackage.jk2.r(r7)
            goto L45
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            defpackage.jk2.r(r7)
            ys2 r7 = r5.a
            int r2 = r7.a
            int r4 = r5.b
            if (r2 < r4) goto L48
            vz0<T> r7 = r5.c
            r0.c = r3
            java.lang.Object r6 = r7.emit(r6, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            jq3 r6 = defpackage.jq3.a
            return r6
        L48:
            int r2 = r2 + r3
            r7.a = r2
            jq3 r6 = defpackage.jq3.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i01.emit(java.lang.Object, x90):java.lang.Object");
    }
}
