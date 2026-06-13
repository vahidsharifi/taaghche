package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class rg3<T> implements ga3<T> {
    public final ga3<T> a;
    public final m41<vz0<? super T>, x90<? super jq3>, Object> b;

    @ie0(c = "kotlinx.coroutines.flow.SubscribedSharedFlow", f = "Share.kt", l = {409}, m = "collect")
    public static final class a extends z90 {
        public /* synthetic */ Object a;
        public final /* synthetic */ rg3<T> b;
        public int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(rg3<T> rg3Var, x90<? super a> x90Var) {
            super(x90Var);
            this.b = rg3Var;
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            this.b.collect(null, this);
            return ya0.COROUTINE_SUSPENDED;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public rg3(ga3<? extends T> ga3Var, m41<? super vz0<? super T>, ? super x90<? super jq3>, ? extends Object> m41Var) {
        this.a = ga3Var;
        this.b = m41Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ga3, defpackage.tz0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(defpackage.vz0<? super T> r6, defpackage.x90<?> r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof rg3.a
            if (r0 == 0) goto L13
            r0 = r7
            rg3$a r0 = (rg3.a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            rg3$a r0 = new rg3$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2b:
            defpackage.jk2.r(r7)
            goto L44
        L2f:
            defpackage.jk2.r(r7)
            ga3<T> r7 = r5.a
            qg3 r2 = new qg3
            m41<vz0<? super T>, x90<? super jq3>, java.lang.Object> r4 = r5.b
            r2.<init>(r6, r4)
            r0.c = r3
            java.lang.Object r6 = r7.collect(r2, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg3.collect(vz0, x90):java.lang.Object");
    }
}
