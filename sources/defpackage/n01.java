package defpackage;

import androidx.renderscript.ScriptIntrinsicBLAS;

/* JADX INFO: loaded from: classes3.dex */
public final class n01 implements vz0<Object> {
    public final /* synthetic */ m41 a;
    public final /* synthetic */ zs2 b;

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", f = "Reduce.kt", l = {ScriptIntrinsicBLAS.RIGHT}, m = "emit")
    public static final class a extends z90 {
        public n01 a;
        public /* synthetic */ Object b;
        public int c;
        public Object e;

        public a(x90 x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.c |= Integer.MIN_VALUE;
            return n01.this.emit(null, this);
        }
    }

    public n01(m41 m41Var, zs2 zs2Var) {
        this.a = m41Var;
        this.b = zs2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r5, defpackage.x90<? super defpackage.jq3> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof n01.a
            if (r0 == 0) goto L13
            r0 = r6
            n01$a r0 = (n01.a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            n01$a r0 = new n01$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r5 = r0.e
            n01 r0 = r0.a
            defpackage.jk2.r(r6)
            goto L46
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            defpackage.jk2.r(r6)
            m41 r6 = r4.a
            r0.a = r4
            r0.e = r5
            r0.c = r3
            java.lang.Object r6 = r6.mo4invoke(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            r0 = r4
        L46:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L53
            zs2 r6 = r0.b
            r6.a = r5
            r3 = 0
        L53:
            if (r3 == 0) goto L58
            jq3 r5 = defpackage.jq3.a
            return r5
        L58:
            kotlinx.coroutines.flow.internal.AbortFlowException r5 = new kotlinx.coroutines.flow.internal.AbortFlowException
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n01.emit(java.lang.Object, x90):java.lang.Object");
    }
}
