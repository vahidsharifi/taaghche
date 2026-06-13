package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ju<T> extends vz<T> {
    public final m41<zk2<? super T>, x90<? super jq3>, Object> e;

    @ie0(c = "kotlinx.coroutines.flow.CallbackFlowBuilder", f = "Builders.kt", l = {336}, m = "collectTo")
    public static final class a extends z90 {
        public zk2 a;
        public /* synthetic */ Object b;
        public final /* synthetic */ ju<T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ju<T> juVar, x90<? super a> x90Var) {
            super(x90Var);
            this.c = juVar;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.e(null, this);
        }
    }

    public ju(m41 m41Var) {
        super(m41Var, yp0.a, -2, gs.SUSPEND);
        this.e = m41Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.uz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object e(defpackage.zk2<? super T> r5, defpackage.x90<? super defpackage.jq3> r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ju.a
            if (r0 == 0) goto L13
            r0 = r6
            ju$a r0 = (ju.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ju$a r0 = new ju$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            zk2 r5 = r0.a
            defpackage.jk2.r(r6)
            goto L46
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            defpackage.jk2.r(r6)
            r0.a = r5
            r0.d = r3
            m41<zk2<? super T>, x90<? super jq3>, java.lang.Object> r6 = r4.d
            java.lang.Object r6 = r6.mo4invoke(r5, r0)
            if (r6 != r1) goto L41
            goto L43
        L41:
            jq3 r6 = defpackage.jq3.a
        L43:
            if (r6 != r1) goto L46
            return r1
        L46:
            boolean r5 = r5.isClosedForSend()
            if (r5 == 0) goto L4f
            jq3 r5 = defpackage.jq3.a
            return r5
        L4f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            r5.<init>(r6)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ju.e(zk2, x90):java.lang.Object");
    }

    @Override // defpackage.uz
    public final uz<T> f(qa0 qa0Var, int i, gs gsVar) {
        return new ju(this.e, qa0Var, i, gsVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ju(m41<? super zk2<? super T>, ? super x90<? super jq3>, ? extends Object> m41Var, qa0 qa0Var, int i, gs gsVar) {
        super(m41Var, qa0Var, i, gsVar);
        this.e = m41Var;
    }
}
