package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class r01 implements tz0<Object> {
    public final /* synthetic */ tz0 a;
    public final /* synthetic */ m41 b;

    public static final class a<T> implements vz0 {
        public final /* synthetic */ vz0 a;
        public final /* synthetic */ m41 b;

        /* JADX INFO: renamed from: r01$a$a, reason: collision with other inner class name */
        @ie0(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {223, 224}, m = "emit")
        public static final class C0174a extends z90 {
            public /* synthetic */ Object a;
            public int b;
            public Object d;
            public vz0 e;

            public C0174a(x90 x90Var) {
                super(x90Var);
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(vz0 vz0Var, m41 m41Var) {
            this.a = vz0Var;
            this.b = m41Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // defpackage.vz0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(T r6, defpackage.x90<? super defpackage.jq3> r7) throws java.lang.Throwable {
            /*
                r5 = this;
                boolean r0 = r7 instanceof r01.a.C0174a
                if (r0 == 0) goto L13
                r0 = r7
                r01$a$a r0 = (r01.a.C0174a) r0
                int r1 = r0.b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.b = r1
                goto L18
            L13:
                r01$a$a r0 = new r01$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.a
                ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
                int r2 = r0.b
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L3a
                if (r2 == r4) goto L32
                if (r2 != r3) goto L2a
                defpackage.jk2.r(r7)
                goto L5e
            L2a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L32:
                vz0 r6 = r0.e
                java.lang.Object r2 = r0.d
                defpackage.jk2.r(r7)
                goto L50
            L3a:
                defpackage.jk2.r(r7)
                vz0 r7 = r5.a
                m41 r2 = r5.b
                r0.d = r6
                r0.e = r7
                r0.b = r4
                java.lang.Object r2 = r2.mo4invoke(r6, r0)
                if (r2 != r1) goto L4e
                return r1
            L4e:
                r2 = r6
                r6 = r7
            L50:
                r7 = 0
                r0.d = r7
                r0.e = r7
                r0.b = r3
                java.lang.Object r6 = r6.emit(r2, r0)
                if (r6 != r1) goto L5e
                return r1
            L5e:
                jq3 r6 = defpackage.jq3.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: r01.a.emit(java.lang.Object, x90):java.lang.Object");
        }
    }

    public r01(tz0 tz0Var, m41 m41Var) {
        this.a = tz0Var;
        this.b = m41Var;
    }

    @Override // defpackage.tz0
    public final Object collect(vz0<? super Object> vz0Var, x90 x90Var) {
        Object objCollect = this.a.collect(new a(vz0Var, this.b), x90Var);
        return objCollect == ya0.COROUTINE_SUSPENDED ? objCollect : jq3.a;
    }
}
