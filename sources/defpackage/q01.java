package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class q01 implements tz0<Object> {
    public final /* synthetic */ tz0 a;

    public static final class a<T> implements vz0 {
        public final /* synthetic */ vz0 a;

        /* JADX INFO: renamed from: q01$a$a, reason: collision with other inner class name */
        @ie0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {223}, m = "emit")
        public static final class C0170a extends z90 {
            public /* synthetic */ Object a;
            public int b;

            public C0170a(x90 x90Var) {
                super(x90Var);
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(vz0 vz0Var) {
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
                boolean r0 = r6 instanceof q01.a.C0170a
                if (r0 == 0) goto L13
                r0 = r6
                q01$a$a r0 = (q01.a.C0170a) r0
                int r1 = r0.b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.b = r1
                goto L18
            L13:
                q01$a$a r0 = new q01$a$a
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.a
                ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                int r2 = r0.b
                r3 = 1
                if (r2 == 0) goto L2f
                if (r2 != r3) goto L27
                defpackage.jk2.r(r6)
                goto L3f
            L27:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L2f:
                defpackage.jk2.r(r6)
                vz0 r6 = r4.a
                if (r5 == 0) goto L3f
                r0.b = r3
                java.lang.Object r5 = r6.emit(r5, r0)
                if (r5 != r1) goto L3f
                return r1
            L3f:
                jq3 r5 = defpackage.jq3.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: q01.a.emit(java.lang.Object, x90):java.lang.Object");
        }
    }

    public q01(tz0 tz0Var) {
        this.a = tz0Var;
    }

    @Override // defpackage.tz0
    public final Object collect(vz0<? super Object> vz0Var, x90 x90Var) {
        Object objCollect = this.a.collect(new a(vz0Var), x90Var);
        return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
    }
}
