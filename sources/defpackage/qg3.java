package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qg3<T> implements vz0<T> {
    public final vz0<T> a;
    public final m41<vz0<? super T>, x90<? super jq3>, Object> b;

    @ie0(c = "kotlinx.coroutines.flow.SubscribedFlowCollector", f = "Share.kt", l = {419, 423}, m = "onSubscription")
    public static final class a extends z90 {
        public qg3 a;
        public z03 b;
        public /* synthetic */ Object c;
        public final /* synthetic */ qg3<T> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(qg3<T> qg3Var, x90<? super a> x90Var) {
            super(x90Var);
            this.d = qg3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.b(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public qg3(vz0<? super T> vz0Var, m41<? super vz0<? super T>, ? super x90<? super jq3>, ? extends Object> m41Var) {
        this.a = vz0Var;
        this.b = m41Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [z03] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.x90<? super defpackage.jq3> r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof qg3.a
            if (r0 == 0) goto L13
            r0 = r7
            qg3$a r0 = (qg3.a) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            qg3$a r0 = new qg3$a
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.c
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.jk2.r(r7)
            goto L71
        L2a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L32:
            z03 r2 = r0.b
            qg3 r4 = r0.a
            defpackage.jk2.r(r7)     // Catch: java.lang.Throwable -> L77
            goto L58
        L3a:
            defpackage.jk2.r(r7)
            z03 r2 = new z03
            vz0<T> r7 = r6.a
            qa0 r5 = r0.getContext()
            r2.<init>(r7, r5)
            m41<vz0<? super T>, x90<? super jq3>, java.lang.Object> r7 = r6.b     // Catch: java.lang.Throwable -> L77
            r0.a = r6     // Catch: java.lang.Throwable -> L77
            r0.b = r2     // Catch: java.lang.Throwable -> L77
            r0.e = r4     // Catch: java.lang.Throwable -> L77
            java.lang.Object r7 = r7.mo4invoke(r2, r0)     // Catch: java.lang.Throwable -> L77
            if (r7 != r1) goto L57
            return r1
        L57:
            r4 = r6
        L58:
            r2.releaseIntercepted()
            vz0<T> r7 = r4.a
            boolean r2 = r7 instanceof defpackage.qg3
            if (r2 == 0) goto L74
            qg3 r7 = (defpackage.qg3) r7
            r2 = 0
            r0.a = r2
            r0.b = r2
            r0.e = r3
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r1) goto L71
            return r1
        L71:
            jq3 r7 = defpackage.jq3.a
            return r7
        L74:
            jq3 r7 = defpackage.jq3.a
            return r7
        L77:
            r7 = move-exception
            r2.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qg3.b(x90):java.lang.Object");
    }

    @Override // defpackage.vz0
    public final Object emit(T t, x90<? super jq3> x90Var) {
        return this.a.emit(t, x90Var);
    }
}
