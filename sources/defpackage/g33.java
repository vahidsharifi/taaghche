package defpackage;

import ir.mservices.mybook.core.MainActivity;
import ir.taaghche.features.search.main.SearchViewModel;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.main.SearchFragment$clearAll$1", f = "SearchFragment.kt", l = {501, 505, 510, 512, 516}, m = "invokeSuspend")
public final class g33 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ o33 c;

    @ie0(c = "ir.taaghche.features.search.main.SearchFragment$clearAll$1$1", f = "SearchFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public final /* synthetic */ o33 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(o33 o33Var, x90<? super a> x90Var) {
            super(2, x90Var);
            this.a = o33Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new a(this.a, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            b33 b33Var = this.a.s;
            if (b33Var == null) {
                return null;
            }
            ((MainActivity) b33Var).X(false, null, null);
            return jq3.a;
        }
    }

    @ie0(c = "ir.taaghche.features.search.main.SearchFragment$clearAll$1$2", f = "SearchFragment.kt", l = {}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public final /* synthetic */ o33 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(o33 o33Var, x90<? super b> x90Var) {
            super(2, x90Var);
            this.a = o33Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new b(this.a, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((b) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            b33 b33Var = this.a.s;
            if (b33Var == null) {
                return null;
            }
            ((MainActivity) b33Var).Y();
            return jq3.a;
        }
    }

    @ie0(c = "ir.taaghche.features.search.main.SearchFragment$clearAll$1$job$1", f = "SearchFragment.kt", l = {508}, m = "invokeSuspend")
    public static final class c extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
        public int a;
        public final /* synthetic */ o33 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(o33 o33Var, x90<? super c> x90Var) {
            super(2, x90Var);
            this.b = o33Var;
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            return new c(this.b, x90Var);
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
            return ((c) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
            int i = this.a;
            if (i == 0) {
                jk2.r(obj);
                o33 o33Var = this.b;
                int i2 = o33.B;
                SearchViewModel searchViewModelU2 = o33Var.U2();
                this.a = 1;
                Object objA = ((ui0) searchViewModelU2.a).a(this);
                if (objA != ya0Var) {
                    objA = jq3.a;
                }
                if (objA == ya0Var) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g33(o33 o33Var, x90<? super g33> x90Var) {
        super(2, x90Var);
        this.c = o33Var;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        g33 g33Var = new g33(this.c, x90Var);
        g33Var.b = obj;
        return g33Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((g33) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b A[RETURN] */
    @Override // defpackage.zi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            r13 = this;
            ya0 r0 = defpackage.ya0.COROUTINE_SUSPENDED
            int r1 = r13.a
            r2 = 0
            r3 = 2
            r4 = 0
            r5 = 3
            r6 = 100
            r8 = 5
            r9 = 4
            r10 = 1
            if (r1 == 0) goto L3e
            if (r1 == r10) goto L36
            if (r1 == r3) goto L2e
            if (r1 == r5) goto L2a
            if (r1 == r9) goto L26
            if (r1 != r8) goto L1e
            defpackage.jk2.r(r14)
            goto L9c
        L1e:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L26:
            defpackage.jk2.r(r14)
            goto L93
        L2a:
            defpackage.jk2.r(r14)
            goto L7f
        L2e:
            java.lang.Object r1 = r13.b
            xa0 r1 = (defpackage.xa0) r1
            defpackage.jk2.r(r14)
            goto L67
        L36:
            java.lang.Object r1 = r13.b
            xa0 r1 = (defpackage.xa0) r1
            defpackage.jk2.r(r14)
            goto L5c
        L3e:
            defpackage.jk2.r(r14)
            java.lang.Object r14 = r13.b
            xa0 r14 = (defpackage.xa0) r14
            fi0 r1 = defpackage.ql0.a
            jz1 r1 = defpackage.lz1.a
            g33$a r11 = new g33$a
            o33 r12 = r13.c
            r11.<init>(r12, r4)
            r13.b = r14
            r13.a = r10
            java.lang.Object r1 = defpackage.m80.k(r1, r11, r13)
            if (r1 != r0) goto L5b
            return r0
        L5b:
            r1 = r14
        L5c:
            r13.b = r1
            r13.a = r3
            java.lang.Object r14 = defpackage.fp0.p(r6, r13)
            if (r14 != r0) goto L67
            return r0
        L67:
            g33$c r14 = new g33$c
            o33 r10 = r13.c
            r14.<init>(r10, r4)
            um1 r14 = defpackage.m80.f(r1, r4, r2, r14, r5)
            r13.b = r4
            r13.a = r5
            an1 r14 = (defpackage.an1) r14
            java.lang.Object r14 = r14.q0(r13)
            if (r14 != r0) goto L7f
            return r0
        L7f:
            fi0 r14 = defpackage.ql0.a
            jz1 r14 = defpackage.lz1.a
            g33$b r1 = new g33$b
            o33 r10 = r13.c
            r1.<init>(r10, r4)
            r13.a = r9
            java.lang.Object r14 = defpackage.m80.k(r14, r1, r13)
            if (r14 != r0) goto L93
            return r0
        L93:
            r13.a = r8
            java.lang.Object r14 = defpackage.fp0.p(r6, r13)
            if (r14 != r0) goto L9c
            return r0
        L9c:
            o33 r14 = r13.c
            int r0 = defpackage.o33.B
            r14.getClass()
            nh0 r0 = defpackage.ql0.c
            xa0 r0 = defpackage.ic.b(r0)
            n33 r1 = new n33
            r1.<init>(r14, r4)
            defpackage.m80.f(r0, r4, r2, r1, r5)
            o33 r14 = r13.c
            r14.S2(r3)
            jq3 r14 = defpackage.jq3.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g33.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
