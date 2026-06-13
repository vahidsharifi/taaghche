package defpackage;

import android.view.View;
import ir.taaghche.features.search.ui.SearchQuickLinksView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r43 extends z41 implements m41<View, Integer, jq3> {
    public r43(Object obj) {
        super(2, obj, SearchQuickLinksView.class, "onItemClick", "onItemClick(Landroid/view/View;I)V");
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final jq3 mo4invoke(View view, Integer num) {
        List<x42> currentList;
        x42 x42Var;
        View view2 = view;
        int iIntValue = num.intValue();
        kb.f(view2, "p0");
        SearchQuickLinksView searchQuickLinksView = (SearchQuickLinksView) this.b;
        p43 p43Var = searchQuickLinksView.a;
        if (p43Var != null && (currentList = p43Var.getCurrentList()) != null && (x42Var = currentList.get(iIntValue)) != null) {
            Object obj = x42Var.a;
            if (obj instanceof hy) {
                kb.d(obj, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.netobject.CategoryWrapper");
                hy hyVar = (hy) obj;
                m41<? super View, ? super String, jq3> m41Var = searchQuickLinksView.h;
                if (m41Var != null) {
                    String str = hyVar.title;
                    kb.e(str, "category.title");
                    m41Var.mo4invoke(view2, str);
                }
                List<hy> list = hyVar.children;
                if (list == null || list.isEmpty()) {
                    SearchQuickLinksView.a aVar = searchQuickLinksView.g;
                    if (aVar != null) {
                        aVar.a(hyVar);
                    }
                } else {
                    searchQuickLinksView.c = hyVar;
                    searchQuickLinksView.e(iIntValue, new s43(new xs2(), searchQuickLinksView), true);
                }
            }
        }
        return jq3.a;
    }
}
