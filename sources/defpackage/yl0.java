package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class yl0<T> implements tz0<T> {
    public final tz0<T> a;
    public final y31<T, Object> b;
    public final m41<Object, Object, Boolean> c;

    public static final class a<T> implements vz0 {
        public final /* synthetic */ yl0<T> a;
        public final /* synthetic */ zs2<Object> b;
        public final /* synthetic */ vz0<T> c;

        /* JADX INFO: renamed from: yl0$a$a, reason: collision with other inner class name */
        @ie0(c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", f = "Distinct.kt", l = {81}, m = "emit")
        public static final class C0204a extends z90 {
            public /* synthetic */ Object a;
            public final /* synthetic */ a<T> b;
            public int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0204a(a<? super T> aVar, x90<? super C0204a> x90Var) {
                super(x90Var);
                this.b = aVar;
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return this.b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(yl0<T> yl0Var, zs2<Object> zs2Var, vz0<? super T> vz0Var) {
            this.a = yl0Var;
            this.b = zs2Var;
            this.c = vz0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.vz0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(T r6, defpackage.x90<? super defpackage.jq3> r7) throws java.lang.Throwable {
            /*
                r5 = this;
                boolean r0 = r7 instanceof yl0.a.C0204a
                if (r0 == 0) goto L13
                r0 = r7
                yl0$a$a r0 = (yl0.a.C0204a) r0
                int r1 = r0.c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.c = r1
                goto L18
            L13:
                yl0$a$a r0 = new yl0$a$a
                r0.<init>(r5, r7)
            L18:
                java.lang.Object r7 = r0.a
                ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                int r2 = r0.c
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                defpackage.jk2.r(r7)
                goto L65
            L27:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L2f:
                defpackage.jk2.r(r7)
                yl0<T> r7 = r5.a
                y31<T, java.lang.Object> r7 = r7.b
                java.lang.Object r7 = r7.invoke(r6)
                zs2<java.lang.Object> r2 = r5.b
                T r2 = r2.a
                di3 r4 = defpackage.oa0.g
                if (r2 == r4) goto L56
                yl0<T> r4 = r5.a
                m41<java.lang.Object, java.lang.Object, java.lang.Boolean> r4 = r4.c
                java.lang.Object r2 = r4.mo4invoke(r2, r7)
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 != 0) goto L53
                goto L56
            L53:
                jq3 r6 = defpackage.jq3.a
                return r6
            L56:
                zs2<java.lang.Object> r2 = r5.b
                r2.a = r7
                vz0<T> r7 = r5.c
                r0.c = r3
                java.lang.Object r6 = r7.emit(r6, r0)
                if (r6 != r1) goto L65
                return r1
            L65:
                jq3 r6 = defpackage.jq3.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: yl0.a.emit(java.lang.Object, x90):java.lang.Object");
        }
    }

    public yl0(tz0 tz0Var) {
        y31<T, Object> y31Var = (y31<T, Object>) a01.a;
        m41<Object, Object, Boolean> m41Var = a01.b;
        this.a = tz0Var;
        this.b = y31Var;
        this.c = m41Var;
    }

    @Override // defpackage.tz0
    public final Object collect(vz0<? super T> vz0Var, x90<? super jq3> x90Var) {
        zs2 zs2Var = new zs2();
        zs2Var.a = (T) oa0.g;
        Object objCollect = this.a.collect(new a(this, zs2Var, vz0Var), x90Var);
        return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
    }
}
