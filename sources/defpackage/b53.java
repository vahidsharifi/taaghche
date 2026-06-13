package defpackage;

import android.view.View;
import defpackage.nh3;
import ir.taaghche.features.search.databinding.SearchResultBinding;
import ir.taaghche.features.search.ui.SearchResultView;

/* JADX INFO: loaded from: classes3.dex */
public final class b53 extends fp1 implements m41<View, Integer, jq3> {
    public final /* synthetic */ SearchResultView a;
    public final /* synthetic */ SearchResultBinding b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b53(SearchResultView searchResultView, SearchResultBinding searchResultBinding) {
        super(2);
        this.a = searchResultView;
        this.b = searchResultBinding;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final jq3 mo4invoke(View view, Integer num) {
        nh3.b bVar;
        int i;
        int iIntValue = num.intValue();
        kb.f(view, "<anonymous parameter 0>");
        SearchResultView searchResultView = this.a;
        if (searchResultView.h != iIntValue) {
            y31<Integer, jq3> onCategoryItemClick = searchResultView.getOnCategoryItemClick();
            if (onCategoryItemClick != null) {
                onCategoryItemClick.invoke(Integer.valueOf(iIntValue));
            }
            SearchResultView searchResultView2 = this.a;
            searchResultView2.i = searchResultView2.c.get(iIntValue);
            SearchResultView searchResultView3 = this.a;
            searchResultView3.h = iIntValue;
            ux uxVar = searchResultView3.d;
            if (uxVar != null && iIntValue != (i = uxVar.c)) {
                uxVar.c = iIntValue;
                uxVar.notifyItemChanged(iIntValue);
                uxVar.notifyItemChanged(i);
            }
            SearchResultView searchResultView4 = this.a;
            nh3 nh3Var = searchResultView4.e;
            if (nh3Var != null) {
                nh3Var.d = searchResultView4.h;
            }
            if (nh3Var != null && (bVar = nh3Var.f) != null) {
                bVar.filter(searchResultView4.i);
            }
            this.b.categoryRCV.scrollToPosition(iIntValue);
        }
        return jq3.a;
    }
}
