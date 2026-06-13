package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class zz<T, R> extends xz<T, R> {
    public final o41<vz0<? super R>, T, x90<? super jq3>, Object> e;

    @ie0(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", l = {27}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ zz<T, R> c;
        public final /* synthetic */ vz0<R> d;

        /* JADX INFO: renamed from: zz$a$a, reason: collision with other inner class name */
        public static final class C0206a<T> implements vz0 {
            public final /* synthetic */ zs2<um1> a;
            public final /* synthetic */ xa0 b;
            public final /* synthetic */ zz<T, R> c;
            public final /* synthetic */ vz0<R> d;

            /* JADX INFO: renamed from: zz$a$a$a, reason: collision with other inner class name */
            @ie0(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", l = {34}, m = "invokeSuspend")
            public static final class C0207a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
                public int a;
                public final /* synthetic */ zz<T, R> b;
                public final /* synthetic */ vz0<R> c;
                public final /* synthetic */ T d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C0207a(zz<T, R> zzVar, vz0<? super R> vz0Var, T t, x90<? super C0207a> x90Var) {
                    super(2, x90Var);
                    this.b = zzVar;
                    this.c = vz0Var;
                    this.d = t;
                }

                @Override // defpackage.zi
                public final x90<jq3> create(Object obj, x90<?> x90Var) {
                    return new C0207a(this.b, this.c, this.d, x90Var);
                }

                @Override // defpackage.m41
                /* JADX INFO: renamed from: invoke */
                public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
                    return ((C0207a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
                    jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to zz$a$a$a for r4v1 'this'  java.lang.Object
                    	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
                    	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
                    	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
                    	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
                    	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
                    */
                @Override // defpackage.zi
                public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                    /*
                        r4 = this;
                        ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                        int r1 = r4.a
                        r2 = 1
                        if (r1 == 0) goto L15
                        if (r1 != r2) goto Ld
                        defpackage.jk2.r(r5)
                        goto L29
                    Ld:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r0)
                        throw r5
                    L15:
                        defpackage.jk2.r(r5)
                        zz<T, R> r5 = r4.b
                        o41<vz0<? super R>, T, x90<? super jq3>, java.lang.Object> r5 = r5.e
                        vz0<R> r1 = r4.c
                        T r3 = r4.d
                        r4.a = r2
                        java.lang.Object r5 = r5.invoke(r1, r3, r4)
                        if (r5 != r0) goto L29
                        return r0
                    L29:
                        jq3 r5 = defpackage.jq3.a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: zz.a.C0206a.C0207a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX INFO: renamed from: zz$a$a$b */
            @ie0(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", l = {30}, m = "emit")
            public static final class b extends z90 {
                public C0206a a;
                public Object b;
                public um1 c;
                public /* synthetic */ Object d;
                public final /* synthetic */ C0206a<T> e;
                public int f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(C0206a<? super T> c0206a, x90<? super b> x90Var) {
                    super(x90Var);
                    this.e = c0206a;
                }

                @Override // defpackage.zi
                public final Object invokeSuspend(Object obj) {
                    this.d = obj;
                    this.f |= Integer.MIN_VALUE;
                    return this.e.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0206a(zs2<um1> zs2Var, xa0 xa0Var, zz<T, R> zzVar, vz0<? super R> vz0Var) {
                this.a = zs2Var;
                this.b = xa0Var;
                this.c = zzVar;
                this.d = vz0Var;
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
                    boolean r0 = r9 instanceof zz.a.C0206a.b
                    if (r0 == 0) goto L13
                    r0 = r9
                    zz$a$a$b r0 = (zz.a.C0206a.b) r0
                    int r1 = r0.f
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f = r1
                    goto L18
                L13:
                    zz$a$a$b r0 = new zz$a$a$b
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.d
                    ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                    int r2 = r0.f
                    r3 = 1
                    if (r2 == 0) goto L33
                    if (r2 != r3) goto L2b
                    java.lang.Object r8 = r0.b
                    zz$a$a r0 = r0.a
                    defpackage.jk2.r(r9)
                    goto L56
                L2b:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L33:
                    defpackage.jk2.r(r9)
                    zs2<um1> r9 = r7.a
                    T r9 = r9.a
                    um1 r9 = (defpackage.um1) r9
                    if (r9 == 0) goto L55
                    kotlinx.coroutines.flow.internal.ChildCancelledException r2 = new kotlinx.coroutines.flow.internal.ChildCancelledException
                    r2.<init>()
                    r9.a(r2)
                    r0.a = r7
                    r0.b = r8
                    r0.c = r9
                    r0.f = r3
                    java.lang.Object r9 = r9.q0(r0)
                    if (r9 != r1) goto L55
                    return r1
                L55:
                    r0 = r7
                L56:
                    zs2<um1> r9 = r0.a
                    xa0 r1 = r0.b
                    r2 = 4
                    zz$a$a$a r4 = new zz$a$a$a
                    zz<T, R> r5 = r0.c
                    vz0<R> r0 = r0.d
                    r6 = 0
                    r4.<init>(r5, r0, r8, r6)
                    um1 r8 = defpackage.m80.f(r1, r6, r2, r4, r3)
                    r9.a = r8
                    jq3 r8 = defpackage.jq3.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: zz.a.C0206a.emit(java.lang.Object, x90):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(zz<T, R> zzVar, vz0<? super R> vz0Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = zzVar;
            this.d = vz0Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.c, this.d, x90Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type x90 to zz$a for r7v1 'this'  x90
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.zi
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r7.a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                defpackage.jk2.r(r8)
                goto L35
            Ld:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L15:
                defpackage.jk2.r(r8)
                java.lang.Object r8 = r7.b
                xa0 r8 = (defpackage.xa0) r8
                zs2 r1 = new zs2
                r1.<init>()
                zz<T, R> r3 = r7.c
                tz0<S> r4 = r3.d
                zz$a$a r5 = new zz$a$a
                vz0<R> r6 = r7.d
                r5.<init>(r1, r8, r3, r6)
                r7.a = r2
                java.lang.Object r8 = r4.collect(r5, r7)
                if (r8 != r0) goto L35
                return r0
            L35:
                jq3 r8 = defpackage.jq3.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: zz.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public zz(o41 o41Var, tz0 tz0Var) {
        super(tz0Var, yp0.a, -2, gs.SUSPEND);
        this.e = o41Var;
    }

    @Override // defpackage.uz
    public final uz<R> f(qa0 qa0Var, int i, gs gsVar) {
        return new zz(this.e, this.d, qa0Var, i, gsVar);
    }

    @Override // defpackage.xz
    public final Object j(vz0<? super R> vz0Var, x90<? super jq3> x90Var) {
        Object objF = ic.f(new a(this, vz0Var, null), x90Var);
        return objF == ya0.COROUTINE_SUSPENDED ? objF : jq3.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public zz(o41<? super vz0<? super R>, ? super T, ? super x90<? super jq3>, ? extends Object> o41Var, tz0<? extends T> tz0Var, qa0 qa0Var, int i, gs gsVar) {
        super(tz0Var, qa0Var, i, gsVar);
        this.e = o41Var;
    }
}
