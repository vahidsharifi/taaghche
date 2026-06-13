package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rt0 {
    public final v52<qe2<sa, vy0>> a = (ha3) ia3.b(0, null, 7);
    public final v52<qe2<fc, vy0>> b = (ha3) ia3.b(1, null, 6);

    /* JADX INFO: loaded from: classes3.dex */
    @ie0(c = "ir.taaghche.dataprovider.eventflowbus.flow.EventFlowBus$publishColdEvent$1", f = "EventFlowBus.kt", l = {26}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ sa c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(sa saVar, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = saVar;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return rt0.this.new a(this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type x90 to rt0$a for r6v1 'this'  x90
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.zi
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r6.a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                defpackage.jk2.r(r7)
                goto L32
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L15:
                defpackage.jk2.r(r7)
                rt0 r7 = defpackage.rt0.this
                v52<qe2<sa, vy0>> r7 = r7.a
                qe2 r1 = new qe2
                sa r3 = r6.c
                vy0 r4 = new vy0
                r5 = 0
                r4.<init>(r5)
                r1.<init>(r3, r4)
                r6.a = r2
                java.lang.Object r7 = r7.emit(r1, r6)
                if (r7 != r0) goto L32
                return r0
            L32:
                jq3 r7 = defpackage.jq3.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: rt0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @ie0(c = "ir.taaghche.dataprovider.eventflowbus.flow.EventFlowBus$publishHotEvent$1", f = "EventFlowBus.kt", l = {32}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ fc c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(fc fcVar, x90<? super b> x90Var) {
            super(2, x90Var);
            this.c = fcVar;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return rt0.this.new b(this.c, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((b) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type x90 to rt0$b for r6v1 'this'  x90
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.zi
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r6.a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                defpackage.jk2.r(r7)
                goto L32
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L15:
                defpackage.jk2.r(r7)
                rt0 r7 = defpackage.rt0.this
                v52<qe2<fc, vy0>> r7 = r7.b
                qe2 r1 = new qe2
                fc r3 = r6.c
                vy0 r4 = new vy0
                r5 = 0
                r4.<init>(r5)
                r1.<init>(r3, r4)
                r6.a = r2
                java.lang.Object r7 = r7.emit(r1, r6)
                if (r7 != r0) goto L32
                return r0
            L32:
                jq3 r7 = defpackage.jq3.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: rt0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void a(um1 um1Var) {
        if (um1Var != null) {
            st0.a(um1Var);
        }
    }

    public final <T extends sa> ot0<T> b(Class<T> cls) {
        return new ot0<>(this, new ut0(cls, false));
    }

    public final <T extends fc> ot0<T> c(Class<T> cls) {
        return new ot0<>(this, new ut0(cls, true));
    }

    public final void d(sa saVar) {
        m80.f(ic.b(ql0.c), null, 0, new a(saVar, null), 3);
    }

    public final void e(fc fcVar) {
        m80.f(ic.b(ql0.c), null, 0, new b(fcVar, null), 3);
    }
}
