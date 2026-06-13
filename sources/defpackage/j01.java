package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class j01 implements tz0<Object> {
    public final /* synthetic */ tz0 a;
    public final /* synthetic */ m41 b;

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", f = "Limit.kt", l = {124}, m = "collect")
    public static final class a extends z90 {
        public /* synthetic */ Object a;
        public int b;
        public k01 d;

        public a(x90 x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return j01.this.collect(null, this);
        }
    }

    public j01(tz0 tz0Var, m41 m41Var) {
        this.a = tz0Var;
        this.b = m41Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.tz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(defpackage.vz0<? super java.lang.Object> r6, defpackage.x90<? super defpackage.jq3> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof j01.a
            if (r0 == 0) goto L13
            r0 = r7
            j01$a r0 = (j01.a) r0
            int r1 = r0.b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b = r1
            goto L18
        L13:
            j01$a r0 = new j01$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.b
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            k01 r6 = r0.d
            defpackage.jk2.r(r7)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L29
            goto L51
        L29:
            r7 = move-exception
            goto L4d
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            defpackage.jk2.r(r7)
            tz0 r7 = r5.a
            k01 r2 = new k01
            m41 r4 = r5.b
            r2.<init>(r4, r6)
            r0.d = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4a
            r0.b = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4a
            java.lang.Object r6 = r7.collect(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4a
            if (r6 != r1) goto L51
            return r1
        L4a:
            r6 = move-exception
            r7 = r6
            r6 = r2
        L4d:
            vz0<?> r0 = r7.a
            if (r0 != r6) goto L54
        L51:
            jq3 r6 = defpackage.jq3.a
            return r6
        L54:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j01.collect(vz0, x90):java.lang.Object");
    }
}
