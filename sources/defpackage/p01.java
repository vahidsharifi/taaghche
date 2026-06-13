package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", l = {214, 218, 219, 225}, m = "invokeSuspend")
public final class p01 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ ta3 b;
    public final /* synthetic */ tz0<Object> c;
    public final /* synthetic */ v52<Object> d;
    public final /* synthetic */ Object e;

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<Integer, x90<? super Boolean>, Object> {
        public /* synthetic */ int a;

        public a(x90<? super a> x90Var) {
            super(2, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(x90Var);
            aVar.a = ((Number) obj).intValue();
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Integer num, x90<? super Boolean> x90Var) {
            return ((a) create(Integer.valueOf(num.intValue()), x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            return Boolean.valueOf(this.a > 0);
        }
    }

    @ie0(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", l = {227}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<ra3, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ tz0<Object> c;
        public final /* synthetic */ v52<Object> d;
        public final /* synthetic */ Object e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(tz0<Object> tz0Var, v52<Object> v52Var, Object obj, x90<? super b> x90Var) {
            super(2, x90Var);
            this.c = tz0Var;
            this.d = v52Var;
            this.e = obj;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            b bVar = new b(this.c, this.d, this.e, x90Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(ra3 ra3Var, x90<? super jq3> x90Var) {
            return ((b) create(ra3Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                int iOrdinal = ((ra3) this.b).ordinal();
                if (iOrdinal == 0) {
                    tz0<Object> tz0Var = this.c;
                    v52<Object> v52Var = this.d;
                    this.a = 1;
                    if (tz0Var.collect(v52Var, this) == ya0Var) {
                        return ya0Var;
                    }
                } else if (iOrdinal == 2) {
                    Object obj2 = this.e;
                    if (obj2 == ia3.a) {
                        this.d.a();
                    } else {
                        this.d.c(obj2);
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jk2.r(obj);
            }
            return jq3.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p01(ta3 ta3Var, tz0<Object> tz0Var, v52<Object> v52Var, Object obj, x90<? super p01> x90Var) {
        super(2, x90Var);
        this.b = ta3Var;
        this.c = tz0Var;
        this.d = v52Var;
        this.e = obj;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new p01(this.b, this.c, this.d, this.e, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((p01) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    @Override // defpackage.zi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
            int r1 = r7.a
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L24
            if (r1 == r5) goto L1f
            if (r1 == r4) goto L1b
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L13
            goto L1f
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            defpackage.jk2.r(r8)
            goto L53
        L1f:
            defpackage.jk2.r(r8)
            goto L9f
        L24:
            defpackage.jk2.r(r8)
            ta3 r8 = r7.b
            qe3 r1 = ta3.a.b
            if (r8 != r1) goto L3a
            tz0<java.lang.Object> r8 = r7.c
            v52<java.lang.Object> r1 = r7.d
            r7.a = r5
            java.lang.Object r8 = r8.collect(r1, r7)
            if (r8 != r0) goto L9f
            return r0
        L3a:
            re3 r1 = ta3.a.c
            r5 = 0
            if (r8 != r1) goto L60
            v52<java.lang.Object> r8 = r7.d
            ue3 r8 = r8.g()
            p01$a r1 = new p01$a
            r1.<init>(r5)
            r7.a = r4
            java.lang.Object r8 = defpackage.jk2.m(r8, r1, r7)
            if (r8 != r0) goto L53
            return r0
        L53:
            tz0<java.lang.Object> r8 = r7.c
            v52<java.lang.Object> r1 = r7.d
            r7.a = r3
            java.lang.Object r8 = r8.collect(r1, r7)
            if (r8 != r0) goto L9f
            return r0
        L60:
            v52<java.lang.Object> r1 = r7.d
            ue3 r1 = r1.g()
            tz0 r8 = r8.a(r1)
            y31<java.lang.Object, java.lang.Object> r1 = defpackage.a01.a
            boolean r1 = r8 instanceof defpackage.ue3
            if (r1 == 0) goto L71
            goto L8b
        L71:
            y31<java.lang.Object, java.lang.Object> r1 = defpackage.a01.a
            m41<java.lang.Object, java.lang.Object, java.lang.Boolean> r3 = defpackage.a01.b
            boolean r4 = r8 instanceof defpackage.yl0
            if (r4 == 0) goto L85
            r4 = r8
            yl0 r4 = (defpackage.yl0) r4
            y31<T, java.lang.Object> r6 = r4.b
            if (r6 != r1) goto L85
            m41<java.lang.Object, java.lang.Object, java.lang.Boolean> r1 = r4.c
            if (r1 != r3) goto L85
            goto L8b
        L85:
            yl0 r1 = new yl0
            r1.<init>(r8)
            r8 = r1
        L8b:
            p01$b r1 = new p01$b
            tz0<java.lang.Object> r3 = r7.c
            v52<java.lang.Object> r4 = r7.d
            java.lang.Object r6 = r7.e
            r1.<init>(r3, r4, r6, r5)
            r7.a = r2
            java.lang.Object r8 = defpackage.jk2.g(r8, r1, r7)
            if (r8 != r0) goto L9f
            return r0
        L9f:
            jq3 r8 = defpackage.jq3.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p01.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
