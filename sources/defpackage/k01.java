package defpackage;

import androidx.renderscript.ScriptIntrinsicBLAS;

/* JADX INFO: loaded from: classes3.dex */
public final class k01 implements vz0<Object> {
    public final /* synthetic */ m41 a;
    public final /* synthetic */ vz0 b;

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda-6$$inlined$collectWhile$1", f = "Limit.kt", l = {ScriptIntrinsicBLAS.RIGHT, 143}, m = "emit")
    public static final class a extends z90 {
        public k01 a;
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
            return k01.this.emit(null, this);
        }
    }

    public k01(m41 m41Var, vz0 vz0Var) {
        this.a = m41Var;
        this.b = vz0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.vz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r8, defpackage.x90<? super defpackage.jq3> r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof k01.a
            if (r0 == 0) goto L13
            r0 = r9
            k01$a r0 = (k01.a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            k01$a r0 = new k01$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            k01 r8 = r0.a
            defpackage.jk2.r(r9)
            goto L6e
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L34:
            java.lang.Object r8 = r0.e
            k01 r2 = r0.a
            defpackage.jk2.r(r9)
            r6 = r9
            r9 = r8
            r8 = r2
            r2 = r6
            goto L55
        L40:
            defpackage.jk2.r(r9)
            m41 r9 = r7.a
            r0.a = r7
            r0.e = r8
            r0.c = r4
            java.lang.Object r9 = r9.mo4invoke(r8, r0)
            if (r9 != r1) goto L52
            return r1
        L52:
            r2 = r9
            r9 = r8
            r8 = r7
        L55:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L6d
            vz0 r2 = r8.b
            r0.a = r8
            r5 = 0
            r0.e = r5
            r0.c = r3
            java.lang.Object r9 = r2.emit(r9, r0)
            if (r9 != r1) goto L6e
            return r1
        L6d:
            r4 = 0
        L6e:
            if (r4 == 0) goto L73
            jq3 r8 = defpackage.jq3.a
            return r8
        L73:
            kotlinx.coroutines.flow.internal.AbortFlowException r9 = new kotlinx.coroutines.flow.internal.AbortFlowException
            r9.<init>(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k01.emit(java.lang.Object, x90):java.lang.Object");
    }
}
