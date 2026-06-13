package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ui0 implements w43 {
    public final v43 a;
    public final v23 b;
    public final j43 c;

    @ie0(c = "ir.taaghche.repository.repo.search.DefaultSearchRepository", f = "DefaultSearchRepository.kt", l = {40, 41}, m = "clearAll")
    public static final class a extends z90 {
        public ui0 a;
        public /* synthetic */ Object b;
        public int d;

        public a(x90<? super a> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return ui0.this.a(this);
        }
    }

    public ui0(v43 v43Var, v23 v23Var, j43 j43Var) {
        this.a = v43Var;
        this.b = v23Var;
        this.c = j43Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.x90<? super defpackage.jq3> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof ui0.a
            if (r0 == 0) goto L13
            r0 = r7
            ui0$a r0 = (ui0.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ui0$a r0 = new ui0$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.b
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.d
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L39
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            defpackage.jk2.r(r7)
            goto L81
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L33:
            ui0 r2 = r0.a
            defpackage.jk2.r(r7)
            goto L5f
        L39:
            defpackage.jk2.r(r7)
            v23 r7 = r6.b
            r0.a = r6
            r0.d = r4
            mi0 r7 = (defpackage.mi0) r7
            pl0 r2 = r7.a
            fm1 r2 = (defpackage.fm1) r2
            r2.getClass()
            nh0 r2 = defpackage.ql0.c
            ki0 r4 = new ki0
            r4.<init>(r7, r5)
            java.lang.Object r7 = defpackage.m80.k(r2, r4, r0)
            if (r7 != r1) goto L59
            goto L5b
        L59:
            jq3 r7 = defpackage.jq3.a
        L5b:
            if (r7 != r1) goto L5e
            return r1
        L5e:
            r2 = r6
        L5f:
            j43 r7 = r2.c
            r0.a = r5
            r0.d = r3
            ri0 r7 = (defpackage.ri0) r7
            pl0 r2 = r7.a
            fm1 r2 = (defpackage.fm1) r2
            r2.getClass()
            nh0 r2 = defpackage.ql0.c
            pi0 r3 = new pi0
            r3.<init>(r7, r5)
            java.lang.Object r7 = defpackage.m80.k(r2, r3, r0)
            if (r7 != r1) goto L7c
            goto L7e
        L7c:
            jq3 r7 = defpackage.jq3.a
        L7e:
            if (r7 != r1) goto L81
            return r1
        L81:
            jq3 r7 = defpackage.jq3.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ui0.a(x90):java.lang.Object");
    }
}
