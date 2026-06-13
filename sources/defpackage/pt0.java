package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.dataprovider.eventflowbus.flow.EventFlowBuilderImpel$subscribeCold$2", f = "EventFlowBuilderImpel.kt", l = {84}, m = "invokeSuspend")
public final class pt0 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ ot0<sa> b;
    public final /* synthetic */ y31<sa, jq3> c;

    @ie0(c = "ir.taaghche.dataprovider.eventflowbus.flow.EventFlowBuilderImpel$subscribeCold$2$2", f = "EventFlowBuilderImpel.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements o41<vz0<? super qe2<? extends sa, ? extends vy0>>, Throwable, x90<? super jq3>, Object> {
        public final /* synthetic */ ot0<sa> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ot0<sa> ot0Var, x90<? super a> x90Var) {
            super(3, x90Var);
            this.a = ot0Var;
        }

        @Override // defpackage.o41
        public final Object invoke(vz0<? super qe2<? extends sa, ? extends vy0>> vz0Var, Throwable th, x90<? super jq3> x90Var) throws Throwable {
            a aVar = new a(this.a, x90Var);
            jq3 jq3Var = jq3.a;
            aVar.invokeSuspend(jq3Var);
            return jq3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            this.a.b.getClass();
            return jq3.a;
        }
    }

    @ie0(c = "ir.taaghche.dataprovider.eventflowbus.flow.EventFlowBuilderImpel$subscribeCold$2$3", f = "EventFlowBuilderImpel.kt", l = {101}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<qe2<? extends sa, ? extends vy0>, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ ot0<sa> c;
        public final /* synthetic */ y31<sa, jq3> d;

        @ie0(c = "ir.taaghche.dataprovider.eventflowbus.flow.EventFlowBuilderImpel$subscribeCold$2$3$1", f = "EventFlowBuilderImpel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public final /* synthetic */ y31<sa, jq3> a;
            public final /* synthetic */ sa b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(y31<sa, jq3> y31Var, sa saVar, x90<? super a> x90Var) {
                super(2, x90Var);
                this.a = y31Var;
                this.b = saVar;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new a(this.a, this.b, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
                a aVar = (a) create(xa0Var, x90Var);
                jq3 jq3Var = jq3.a;
                aVar.invokeSuspend(jq3Var);
                return jq3Var;
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                jk2.r(obj);
                this.a.invoke(this.b);
                return jq3.a;
            }
        }

        /* JADX INFO: renamed from: pt0$b$b, reason: collision with other inner class name */
        @ie0(c = "ir.taaghche.dataprovider.eventflowbus.flow.EventFlowBuilderImpel$subscribeCold$2$3$2", f = "EventFlowBuilderImpel.kt", l = {}, m = "invokeSuspend")
        public static final class C0168b extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
            public final /* synthetic */ y31<sa, jq3> a;
            public final /* synthetic */ sa b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0168b(y31<sa, jq3> y31Var, sa saVar, x90<? super C0168b> x90Var) {
                super(2, x90Var);
                this.a = y31Var;
                this.b = saVar;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new C0168b(this.a, this.b, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) throws Throwable {
                C0168b c0168b = (C0168b) create(xa0Var, x90Var);
                jq3 jq3Var = jq3.a;
                c0168b.invokeSuspend(jq3Var);
                return jq3Var;
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                jk2.r(obj);
                this.a.invoke(this.b);
                return jq3.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ot0<sa> ot0Var, y31<sa, jq3> y31Var, x90<? super b> x90Var) {
            super(2, x90Var);
            this.c = ot0Var;
            this.d = y31Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            b bVar = new b(this.c, this.d, x90Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(qe2<? extends sa, ? extends vy0> qe2Var, x90<? super jq3> x90Var) {
            return ((b) create(qe2Var, x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
        @Override // defpackage.zi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
            /*
                r9 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r9.a
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L1a
                if (r1 != r3) goto L12
                java.lang.Object r0 = r9.b
                um1 r0 = (defpackage.um1) r0
                defpackage.jk2.r(r10)
                goto L75
            L12:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1a:
                defpackage.jk2.r(r10)
                java.lang.Object r10 = r9.b
                qe2 r10 = (defpackage.qe2) r10
                A r1 = r10.a
                java.lang.String r4 = "null cannot be cast to non-null type T of ir.taaghche.dataprovider.eventflowbus.flow.EventFlowBuilderImpel.subscribeCold"
                defpackage.kb.d(r1, r4)
                sa r1 = (defpackage.sa) r1
                B r10 = r10.b
                vy0 r10 = (defpackage.vy0) r10
                ot0<sa> r4 = r9.c
                ut0<T extends kb> r4 = r4.b
                boolean r5 = r4.f
                r6 = 0
                r7 = 3
                if (r5 == 0) goto L53
                boolean r5 = r10.a
                if (r5 != 0) goto L51
                ta0 r4 = r4.c
                xa0 r4 = defpackage.ic.b(r4)
                pt0$b$a r5 = new pt0$b$a
                y31<sa, jq3> r8 = r9.d
                r5.<init>(r8, r1, r2)
                um1 r1 = defpackage.m80.f(r4, r2, r6, r5, r7)
                r10.a = r3
                r10 = r1
                goto L64
            L51:
                r10 = r2
                goto L64
            L53:
                ta0 r10 = r4.c
                xa0 r10 = defpackage.ic.b(r10)
                pt0$b$b r4 = new pt0$b$b
                y31<sa, jq3> r5 = r9.d
                r4.<init>(r5, r1, r2)
                um1 r10 = defpackage.m80.f(r10, r2, r6, r4, r7)
            L64:
                if (r10 == 0) goto L76
                r9.b = r10
                r9.a = r3
                r1 = r10
                an1 r1 = (defpackage.an1) r1
                java.lang.Object r1 = r1.q0(r9)
                if (r1 != r0) goto L74
                return r0
            L74:
                r0 = r10
            L75:
                r10 = r0
            L76:
                if (r10 == 0) goto L7b
                r10.a(r2)
            L7b:
                jq3 r10 = defpackage.jq3.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: pt0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class c implements tz0<qe2<? extends sa, ? extends vy0>> {
        public final /* synthetic */ tz0 a;
        public final /* synthetic */ ot0 b;

        public static final class a<T> implements vz0 {
            public final /* synthetic */ vz0 a;
            public final /* synthetic */ ot0 b;

            /* JADX INFO: renamed from: pt0$c$a$a, reason: collision with other inner class name */
            @ie0(c = "ir.taaghche.dataprovider.eventflowbus.flow.EventFlowBuilderImpel$subscribeCold$2$invokeSuspend$$inlined$filter$1$2", f = "EventFlowBuilderImpel.kt", l = {224}, m = "emit")
            public static final class C0169a extends z90 {
                public /* synthetic */ Object a;
                public int b;

                public C0169a(x90 x90Var) {
                    super(x90Var);
                }

                @Override // defpackage.zi
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(vz0 vz0Var, ot0 ot0Var) {
                this.a = vz0Var;
                this.b = ot0Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // defpackage.vz0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(java.lang.Object r6, defpackage.x90 r7) throws java.lang.Throwable {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof pt0.c.a.C0169a
                    if (r0 == 0) goto L13
                    r0 = r7
                    pt0$c$a$a r0 = (pt0.c.a.C0169a) r0
                    int r1 = r0.b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.b = r1
                    goto L18
                L13:
                    pt0$c$a$a r0 = new pt0$c$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.a
                    ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                    int r2 = r0.b
                    r3 = 1
                    if (r2 == 0) goto L2f
                    if (r2 != r3) goto L27
                    defpackage.jk2.r(r7)
                    goto L52
                L27:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L2f:
                    defpackage.jk2.r(r7)
                    vz0 r7 = r5.a
                    r2 = r6
                    qe2 r2 = (defpackage.qe2) r2
                    A r2 = r2.a
                    java.lang.Class r2 = r2.getClass()
                    ot0 r4 = r5.b
                    ut0<T extends kb> r4 = r4.b
                    java.lang.Class<T extends kb> r4 = r4.a
                    boolean r2 = defpackage.kb.a(r2, r4)
                    if (r2 == 0) goto L52
                    r0.b = r3
                    java.lang.Object r6 = r7.emit(r6, r0)
                    if (r6 != r1) goto L52
                    return r1
                L52:
                    jq3 r6 = defpackage.jq3.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: pt0.c.a.emit(java.lang.Object, x90):java.lang.Object");
            }
        }

        public c(tz0 tz0Var, ot0 ot0Var) {
            this.a = tz0Var;
            this.b = ot0Var;
        }

        @Override // defpackage.tz0
        public final Object collect(vz0<? super qe2<? extends sa, ? extends vy0>> vz0Var, x90 x90Var) {
            Object objCollect = this.a.collect(new a(vz0Var, this.b), x90Var);
            return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt0(ot0<sa> ot0Var, y31<sa, jq3> y31Var, x90<? super pt0> x90Var) {
        super(2, x90Var);
        this.b = ot0Var;
        this.c = y31Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new pt0(this.b, this.c, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((pt0) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            ga3 ga3VarA = jk2.a(this.b.a.a);
            ot0<sa> ot0Var = this.b;
            tz0 e01Var = new e01(new c(ga3VarA, ot0Var), new a(ot0Var, null));
            if (!(e01Var instanceof wu)) {
                e01Var = new xu(e01Var);
            }
            b bVar = new b(this.b, this.c, null);
            this.a = 1;
            if (jk2.g(e01Var, bVar, this) == ya0Var) {
                return ya0Var;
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
