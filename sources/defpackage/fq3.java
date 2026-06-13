package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fq3<T> implements vz0<T> {
    public final qa0 a;
    public final Object b;
    public final m41<T, x90<? super jq3>, Object> c;

    @ie0(c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", f = "ChannelFlow.kt", l = {212}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<T, x90<? super jq3>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ vz0<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(vz0<? super T> vz0Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.c = vz0Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            a aVar = new a(this.c, x90Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(Object obj, x90<? super jq3> x90Var) {
            return ((a) create(obj, x90Var)).invokeSuspend(jq3.a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type x90 to fq3$a for r3v1 'this'  x90
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.zi
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
                int r1 = r3.a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                defpackage.jk2.r(r4)
                goto L25
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L15:
                defpackage.jk2.r(r4)
                java.lang.Object r4 = r3.b
                vz0<T> r1 = r3.c
                r3.a = r2
                java.lang.Object r4 = r1.emit(r4, r3)
                if (r4 != r0) goto L25
                return r0
            L25:
                jq3 r4 = defpackage.jq3.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: fq3.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public fq3(vz0<? super T> vz0Var, qa0 qa0Var) {
        this.a = qa0Var;
        this.b = tk3.b(qa0Var);
        this.c = new a(vz0Var, null);
    }

    @Override // defpackage.vz0
    public final Object emit(T t, x90<? super jq3> x90Var) {
        Object objM = l.m(this.a, t, this.b, this.c, x90Var);
        return objM == ya0.COROUTINE_SUSPENDED ? objM : jq3.a;
    }
}
