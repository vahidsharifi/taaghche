package ir.taaghche.features.search.main;

import android.app.Application;
import android.util.SparseArray;
import androidx.lifecycle.AndroidViewModel;
import defpackage.dj0;
import defpackage.fm1;
import defpackage.g60;
import defpackage.h43;
import defpackage.hy;
import defpackage.ic;
import defpackage.ie0;
import defpackage.ji0;
import defpackage.jk2;
import defpackage.jp;
import defpackage.jq3;
import defpackage.kb;
import defpackage.li0;
import defpackage.m41;
import defpackage.m80;
import defpackage.mi0;
import defpackage.o7;
import defpackage.om;
import defpackage.qi0;
import defpackage.ql0;
import defpackage.ri0;
import defpackage.u23;
import defpackage.ui0;
import defpackage.w43;
import defpackage.x43;
import defpackage.x90;
import defpackage.xa0;
import defpackage.xh3;
import defpackage.y23;
import defpackage.ya0;
import defpackage.z90;
import defpackage.ze;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class SearchViewModel extends AndroidViewModel {
    public final w43 a;
    public final o7 b;
    public final g60 c;
    public final om d;
    public SparseArray<hy> e;
    public String f;
    public x43 g;

    @ie0(c = "ir.taaghche.features.search.main.SearchViewModel", f = "SearchViewModel.kt", l = {110, 114}, m = "getSearchBookHistoryItems")
    public static final class a extends z90 {
        public /* synthetic */ Object a;
        public int c;

        public a(x90<? super a> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return SearchViewModel.this.b(this);
        }
    }

    @ie0(c = "ir.taaghche.features.search.main.SearchViewModel$getSearchBookHistoryItems$2", f = "SearchViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class b extends xh3 implements m41<xa0, x90<? super dj0<? extends List<? extends u23>>>, Object> {
        public /* synthetic */ Object a;

        @ie0(c = "ir.taaghche.features.search.main.SearchViewModel$getSearchBookHistoryItems$2$1", f = "SearchViewModel.kt", l = {112}, m = "invokeSuspend")
        public static final class a extends xh3 implements m41<xa0, x90<? super List<? extends u23>>, Object> {
            public int a;
            public final /* synthetic */ SearchViewModel b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SearchViewModel searchViewModel, x90<? super a> x90Var) {
                super(2, x90Var);
                this.b = searchViewModel;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new a(this.b, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super List<? extends u23>> x90Var) {
                return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
                int i = this.a;
                if (i == 0) {
                    jk2.r(obj);
                    w43 w43Var = this.b.a;
                    this.a = 1;
                    mi0 mi0Var = (mi0) ((ui0) w43Var).b;
                    ((fm1) mi0Var.a).getClass();
                    obj = m80.k(ql0.c, new li0(mi0Var, null), this);
                    if (obj == ya0Var) {
                        return ya0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jk2.r(obj);
                }
                return obj;
            }
        }

        public b(x90<? super b> x90Var) {
            super(2, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            b bVar = SearchViewModel.this.new b(x90Var);
            bVar.a = obj;
            return bVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super dj0<? extends List<? extends u23>>> x90Var) {
            return ((b) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            return m80.a((xa0) this.a, null, new a(SearchViewModel.this, null), 3);
        }
    }

    @ie0(c = "ir.taaghche.features.search.main.SearchViewModel", f = "SearchViewModel.kt", l = {116, 120}, m = "getSearchInputHistoryItems")
    public static final class c extends z90 {
        public /* synthetic */ Object a;
        public int c;

        public c(x90<? super c> x90Var) {
            super(x90Var);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return SearchViewModel.this.c(this);
        }
    }

    @ie0(c = "ir.taaghche.features.search.main.SearchViewModel$getSearchInputHistoryItems$2", f = "SearchViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class d extends xh3 implements m41<xa0, x90<? super dj0<? extends List<? extends h43>>>, Object> {
        public /* synthetic */ Object a;

        @ie0(c = "ir.taaghche.features.search.main.SearchViewModel$getSearchInputHistoryItems$2$1", f = "SearchViewModel.kt", l = {118}, m = "invokeSuspend")
        public static final class a extends xh3 implements m41<xa0, x90<? super List<? extends h43>>, Object> {
            public int a;
            public final /* synthetic */ SearchViewModel b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SearchViewModel searchViewModel, x90<? super a> x90Var) {
                super(2, x90Var);
                this.b = searchViewModel;
            }

            @Override // defpackage.zi
            public final x90<jq3> create(Object obj, x90<?> x90Var) {
                return new a(this.b, x90Var);
            }

            @Override // defpackage.m41
            /* JADX INFO: renamed from: invoke */
            public final Object mo4invoke(xa0 xa0Var, x90<? super List<? extends h43>> x90Var) {
                return ((a) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
            }

            @Override // defpackage.zi
            public final Object invokeSuspend(Object obj) throws Throwable {
                ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
                int i = this.a;
                if (i == 0) {
                    jk2.r(obj);
                    w43 w43Var = this.b.a;
                    this.a = 1;
                    ri0 ri0Var = (ri0) ((ui0) w43Var).c;
                    ((fm1) ri0Var.a).getClass();
                    obj = m80.k(ql0.c, new qi0(ri0Var, null), this);
                    if (obj == ya0Var) {
                        return ya0Var;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jk2.r(obj);
                }
                return obj;
            }
        }

        public d(x90<? super d> x90Var) {
            super(2, x90Var);
        }

        @Override // defpackage.zi
        public final x90<jq3> create(Object obj, x90<?> x90Var) {
            d dVar = SearchViewModel.this.new d(x90Var);
            dVar.a = obj;
            return dVar;
        }

        @Override // defpackage.m41
        /* JADX INFO: renamed from: invoke */
        public final Object mo4invoke(xa0 xa0Var, x90<? super dj0<? extends List<? extends h43>>> x90Var) {
            return ((d) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
        }

        @Override // defpackage.zi
        public final Object invokeSuspend(Object obj) throws Throwable {
            jk2.r(obj);
            return m80.a((xa0) this.a, null, new a(SearchViewModel.this, null), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchViewModel(Application application, w43 w43Var, o7 o7Var, g60 g60Var, om omVar) {
        super(application);
        kb.f(g60Var, "commonServiceProxy");
        kb.f(omVar, "bookCoverRepository");
        this.a = w43Var;
        this.b = o7Var;
        this.c = g60Var;
        this.d = omVar;
        this.e = new SparseArray<>();
        this.f = "";
    }

    public final Object a(jp jpVar, x90<? super jq3> x90Var) {
        mi0 mi0Var = (mi0) ((ui0) this.a).b;
        ((fm1) mi0Var.a).getClass();
        Object objK = m80.k(ql0.c, new ji0(mi0Var, jpVar, null), x90Var);
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        if (objK != ya0Var) {
            objK = jq3.a;
        }
        if (objK != ya0Var) {
            objK = jq3.a;
        }
        return objK == ya0Var ? objK : jq3.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(defpackage.x90<? super java.util.List<? extends defpackage.u23>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ir.taaghche.features.search.main.SearchViewModel.a
            if (r0 == 0) goto L13
            r0 = r6
            ir.taaghche.features.search.main.SearchViewModel$a r0 = (ir.taaghche.features.search.main.SearchViewModel.a) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ir.taaghche.features.search.main.SearchViewModel$a r0 = new ir.taaghche.features.search.main.SearchViewModel$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.jk2.r(r6)
            goto L53
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L32:
            defpackage.jk2.r(r6)
            goto L48
        L36:
            defpackage.jk2.r(r6)
            ir.taaghche.features.search.main.SearchViewModel$b r6 = new ir.taaghche.features.search.main.SearchViewModel$b
            r2 = 0
            r6.<init>(r2)
            r0.c = r4
            java.lang.Object r6 = defpackage.ic.f(r6, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            dj0 r6 = (defpackage.dj0) r6
            r0.c = r3
            java.lang.Object r6 = r6.I(r0)
            if (r6 != r1) goto L53
            return r1
        L53:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.features.search.main.SearchViewModel.b(x90):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(defpackage.x90<? super java.util.List<? extends defpackage.h43>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ir.taaghche.features.search.main.SearchViewModel.c
            if (r0 == 0) goto L13
            r0 = r6
            ir.taaghche.features.search.main.SearchViewModel$c r0 = (ir.taaghche.features.search.main.SearchViewModel.c) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ir.taaghche.features.search.main.SearchViewModel$c r0 = new ir.taaghche.features.search.main.SearchViewModel$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.a
            ya0 r1 = defpackage.ya0.COROUTINE_SUSPENDED
            int r2 = r0.c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            defpackage.jk2.r(r6)
            goto L53
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L32:
            defpackage.jk2.r(r6)
            goto L48
        L36:
            defpackage.jk2.r(r6)
            ir.taaghche.features.search.main.SearchViewModel$d r6 = new ir.taaghche.features.search.main.SearchViewModel$d
            r2 = 0
            r6.<init>(r2)
            r0.c = r4
            java.lang.Object r6 = defpackage.ic.f(r6, r0)
            if (r6 != r1) goto L48
            return r1
        L48:
            dj0 r6 = (defpackage.dj0) r6
            r0.c = r3
            java.lang.Object r6 = r6.I(r0)
            if (r6 != r1) goto L53
            return r1
        L53:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.taaghche.features.search.main.SearchViewModel.c(x90):java.lang.Object");
    }

    public final boolean d() {
        x43 x43Var = this.g;
        if (x43Var == null) {
            return false;
        }
        if (x43Var != null) {
            return !x43Var.getLabels().isEmpty();
        }
        kb.m("suggestionResponse");
        throw null;
    }

    public final void e(String str) {
        int iE = this.c.e();
        if (iE == -1) {
            iE = 0;
        }
        y23 y23Var = ic.a;
        if (y23Var != null) {
            y23Var.c("sch_click_previousBook", ze.c("user_id", iE, "book_type", str));
        }
    }
}
