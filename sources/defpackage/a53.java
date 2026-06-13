package defpackage;

import ir.taaghche.features.search.ui.SearchResultView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.ui.SearchResultView$clearList$1", f = "SearchResultView.kt", l = {241}, m = "invokeSuspend")
public final class a53 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ SearchResultView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a53(SearchResultView searchResultView, x90<? super a53> x90Var) {
        super(2, x90Var);
        this.b = searchResultView;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new a53(this.b, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((a53) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            SearchResultView searchResultView = this.b;
            int i2 = SearchResultView.j;
            searchResultView.c(false);
            this.b.b(false);
            ux uxVar = this.b.d;
            if (uxVar != null) {
                uxVar.submitList(new ArrayList());
            }
            nh3 nh3Var = this.b.e;
            if (nh3Var != null) {
                nh3Var.submitList(new ArrayList());
            }
            this.a = 1;
            if (fp0.p(400L, this) == ya0Var) {
                return ya0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jk2.r(obj);
        }
        SearchResultView searchResultView2 = this.b;
        int i3 = SearchResultView.j;
        searchResultView2.c(true);
        return jq3.a;
    }
}
