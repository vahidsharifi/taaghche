package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xu<T> implements wu<T> {
    public final tz0<T> a;

    public static final class a<T> implements vz0 {
        public final /* synthetic */ vz0<T> a;

        /* JADX INFO: renamed from: xu$a$a, reason: collision with other inner class name */
        @ie0(c = "kotlinx.coroutines.flow.CancellableFlowImpl$collect$2", f = "Context.kt", l = {275}, m = "emit")
        public static final class C0201a extends z90 {
            public /* synthetic */ Object a;
            public final /* synthetic */ a<T> b;
            public int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0201a(a<? super T> aVar, x90<? super C0201a> x90Var) {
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
        public a(vz0<? super T> vz0Var) {
            this.a = vz0Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.vz0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(T r5, defpackage.x90<? super defpackage.jq3> r6) throws java.lang.Throwable {
            /*
                r4 = this;
                boolean r0 = r6 instanceof xu.a.C0201a
                if (r0 == 0) goto L13
                r0 = r6
                xu$a$a r0 = (xu.a.C0201a) r0
                int r1 = r0.c
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.c = r1
                goto L18
            L13:
                xu$a$a r0 = new xu$a$a
                r0.<init>(r4, r6)
            L18:
                java.lang.Object r6 = r0.a
                ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                int r2 = r0.c
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                defpackage.jk2.r(r6)
                goto L44
            L27:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L2f:
                defpackage.jk2.r(r6)
                qa0 r6 = r0.getContext()
                defpackage.l.e(r6)
                vz0<T> r6 = r4.a
                r0.c = r3
                java.lang.Object r5 = r6.emit(r5, r0)
                if (r5 != r1) goto L44
                return r1
            L44:
                jq3 r5 = defpackage.jq3.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: xu.a.emit(java.lang.Object, x90):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public xu(tz0<? extends T> tz0Var) {
        this.a = tz0Var;
    }

    @Override // defpackage.tz0
    public final Object collect(vz0<? super T> vz0Var, x90<? super jq3> x90Var) {
        Object objCollect = this.a.collect(new a(vz0Var), x90Var);
        return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
    }
}
