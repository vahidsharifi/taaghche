package defpackage;

import android.view.View;
import ir.taaghche.features.search.ui.SearchResultView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c53 extends z41 implements m41<View, Integer, jq3> {
    public c53(Object obj) {
        super(2, obj, SearchResultView.class, "configOnSuggestionClickListener", "configOnSuggestionClickListener(Landroid/view/View;I)V");
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final jq3 mo4invoke(View view, Integer num) {
        m41<? super n43, ? super Integer, jq3> m41Var;
        List<x42> currentList;
        x42 x42Var;
        List<x42> currentList2;
        int iIntValue = num.intValue();
        kb.f(view, "p0");
        SearchResultView searchResultView = (SearchResultView) this.b;
        int i = SearchResultView.j;
        searchResultView.getClass();
        if (iIntValue >= 0) {
            nh3 nh3Var = searchResultView.e;
            Object obj = null;
            if ((nh3Var != null ? nh3Var.getCurrentList() : null) != null) {
                nh3 nh3Var2 = searchResultView.e;
                Integer numValueOf = (nh3Var2 == null || (currentList2 = nh3Var2.getCurrentList()) == null) ? null : Integer.valueOf(currentList2.size());
                kb.c(numValueOf);
                if (numValueOf.intValue() > 0) {
                    nh3 nh3Var3 = searchResultView.e;
                    if (nh3Var3 != null && (currentList = nh3Var3.getCurrentList()) != null && (x42Var = currentList.get(iIntValue)) != null) {
                        obj = x42Var.a;
                    }
                    if ((obj instanceof n43) && (m41Var = searchResultView.f) != null) {
                        m41Var.mo4invoke(obj, Integer.valueOf(iIntValue));
                    }
                }
            }
        }
        return jq3.a;
    }
}
