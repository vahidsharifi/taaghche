package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class d01 implements tz0<Object> {
    public final /* synthetic */ m41 a;
    public final /* synthetic */ tz0 b;

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {116, 120}, m = "collect")
    public static final class a extends z90 {
        public /* synthetic */ Object a;
        public int b;
        public d01 d;
        public vz0 e;
        public z03 f;

        public a(x90 x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return d01.this.collect(null, this);
        }
    }

    public d01(m41 m41Var, tz0 tz0Var) {
        this.a = m41Var;
        this.b = tz0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.tz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(defpackage.vz0<? super java.lang.Object> r7, defpackage.x90<? super defpackage.jq3> r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof d01.a
            if (r0 == 0) goto L13
            r0 = r8
            d01$a r0 = (d01.a) r0
            int r1 = r0.b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.b = r1
            goto L18
        L13:
            d01$a r0 = new d01$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.b
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.jk2.r(r8)
            goto L73
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L32:
            z03 r7 = r0.f
            vz0 r2 = r0.e
            d01 r4 = r0.d
            defpackage.jk2.r(r8)     // Catch: java.lang.Throwable -> L3c
            goto L5e
        L3c:
            r8 = move-exception
            goto L7a
        L3e:
            defpackage.jk2.r(r8)
            z03 r8 = new z03
            qa0 r2 = r0.getContext()
            r8.<init>(r7, r2)
            m41 r2 = r6.a     // Catch: java.lang.Throwable -> L76
            r0.d = r6     // Catch: java.lang.Throwable -> L76
            r0.e = r7     // Catch: java.lang.Throwable -> L76
            r0.f = r8     // Catch: java.lang.Throwable -> L76
            r0.b = r4     // Catch: java.lang.Throwable -> L76
            java.lang.Object r2 = r2.mo4invoke(r8, r0)     // Catch: java.lang.Throwable -> L76
            if (r2 != r1) goto L5b
            return r1
        L5b:
            r4 = r6
            r2 = r7
            r7 = r8
        L5e:
            r7.releaseIntercepted()
            tz0 r7 = r4.b
            r8 = 0
            r0.d = r8
            r0.e = r8
            r0.f = r8
            r0.b = r3
            java.lang.Object r7 = r7.collect(r2, r0)
            if (r7 != r1) goto L73
            return r1
        L73:
            jq3 r7 = defpackage.jq3.a
            return r7
        L76:
            r7 = move-exception
            r5 = r8
            r8 = r7
            r7 = r5
        L7a:
            r7.releaseIntercepted()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.collect(vz0, x90):java.lang.Object");
    }
}
