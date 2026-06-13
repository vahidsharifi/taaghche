package defpackage;

import android.view.View;
import ir.taaghche.features.search.main.SearchViewModel;

/* JADX INFO: loaded from: classes3.dex */
public final class v33 extends fp1 implements m41<View, String, jq3> {
    public final /* synthetic */ o33 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v33(o33 o33Var) {
        super(2);
        this.a = o33Var;
    }

    @Override // defpackage.m41
    /* JADX INFO: renamed from: invoke */
    public final jq3 mo4invoke(View view, String str) {
        String str2 = str;
        kb.f(view, "<anonymous parameter 0>");
        kb.f(str2, "title");
        o33 o33Var = this.a;
        int i = o33.B;
        SearchViewModel searchViewModelU2 = o33Var.U2();
        searchViewModelU2.getClass();
        int iE = searchViewModelU2.c.e();
        if (iE == -1) {
            iE = 0;
        }
        y23 y23Var = ic.a;
        if (y23Var != null) {
            y23Var.c("sc_click_categoryItem", ze.c("user_id", iE, "title", str2));
        }
        return jq3.a;
    }
}
