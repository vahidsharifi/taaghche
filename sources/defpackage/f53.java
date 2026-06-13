package defpackage;

import ir.mservices.mybook.R;
import ir.mservices.presentation.TextView;
import ir.taaghche.features.search.databinding.SearchResultBinding;
import ir.taaghche.features.search.ui.SearchResultView;

/* JADX INFO: loaded from: classes3.dex */
@ie0(c = "ir.taaghche.features.search.ui.SearchResultView$showNoItemView$1", f = "SearchResultView.kt", l = {250}, m = "invokeSuspend")
public final class f53 extends xh3 implements m41<xa0, x90<? super jq3>, Object> {
    public int a;
    public final /* synthetic */ SearchResultView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f53(SearchResultView searchResultView, x90<? super f53> x90Var) {
        super(2, x90Var);
        this.b = searchResultView;
    }

    @Override // defpackage.zi
    public final x90<jq3> create(Object obj, x90<?> x90Var) {
        return new f53(this.b, x90Var);
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final Object mo4invoke(xa0 xa0Var, x90<? super jq3> x90Var) {
        return ((f53) create(xa0Var, x90Var)).invokeSuspend(jq3.a);
    }

    @Override // defpackage.zi
    public final Object invokeSuspend(Object obj) throws Throwable {
        TextView textView;
        TextView textView2;
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            jk2.r(obj);
            SearchResultView searchResultView = this.b;
            int i2 = SearchResultView.j;
            searchResultView.b(false);
            this.b.c(true);
            this.a = 1;
            if (fp0.p(200L, this) == ya0Var) {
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
        searchResultView2.c(false);
        this.b.b(true);
        SearchResultView searchResultView3 = this.b;
        String string = searchResultView3.getContext().getResources().getString(R.string.empty_result);
        kb.e(string, "context.resources.getString(R.string.empty_result)");
        SearchResultBinding searchResultBinding = searchResultView3.b;
        TextView textView3 = searchResultBinding != null ? searchResultBinding.txtMessage : null;
        if (textView3 != null) {
            textView3.setText(string);
        }
        SearchResultBinding searchResultBinding2 = searchResultView3.b;
        if (searchResultBinding2 != null && (textView2 = searchResultBinding2.txtMessage) != null) {
            textView2.setTextSize(0, searchResultView3.getContext().getResources().getDimension(R.dimen.text_size_medium));
        }
        SearchResultBinding searchResultBinding3 = searchResultView3.b;
        if (searchResultBinding3 != null && (textView = searchResultBinding3.txtMessage) != null) {
            textView.setTextColor(qk3.b().Q1(searchResultView3.getContext()));
        }
        return jq3.a;
    }
}
