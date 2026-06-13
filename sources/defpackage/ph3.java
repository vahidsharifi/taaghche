package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import ir.taaghche.features.search.databinding.ItemSearchSuggestionBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class ph3 extends rk {
    public final Context c;
    public final ItemSearchSuggestionBinding d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph3(Context context, ItemSearchSuggestionBinding itemSearchSuggestionBinding, m41<? super View, ? super Integer, jq3> m41Var) {
        super(context, itemSearchSuggestionBinding, m41Var);
        kb.f(context, "context");
        this.c = context;
        this.d = itemSearchSuggestionBinding;
    }

    @Override // defpackage.rk
    public final void a(x42 x42Var) {
        g43 a43Var;
        Object obj = x42Var.a;
        if (obj instanceof n43) {
            kb.d(obj, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.response.search.SearchItem");
            n43 n43Var = (n43) obj;
            String str = n43Var.value;
            String str2 = n43Var.term;
            kb.e(str, "text");
            if (str.length() > 0) {
                int iD = str2 == null ? -1 : eg3.D(str, str2, 0, false, 6);
                if (iD != -1) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(qk3.b().Q1(this.c));
                    Integer numValueOf = str2 != null ? Integer.valueOf(str2.length()) : null;
                    kb.c(numValueOf);
                    spannableStringBuilder.setSpan(foregroundColorSpan, iD, numValueOf.intValue() + iD, 18);
                    this.d.txtTitle.setSpannableStringBuilder(spannableStringBuilder);
                } else {
                    this.d.txtTitle.setText(str);
                }
            }
            ItemSearchSuggestionBinding itemSearchSuggestionBinding = this.d;
            kb.f(itemSearchSuggestionBinding, "binding");
            tw1 tw1Var = n43Var.data.icon;
            if (tw1Var != null) {
                int i = tw1Var.type;
                a43Var = i != 0 ? i != 2 ? i != 3 ? new a43(n43Var, itemSearchSuggestionBinding) : new t23(n43Var, itemSearchSuggestionBinding) : new h53(n43Var, itemSearchSuggestionBinding) : new o43(n43Var, itemSearchSuggestionBinding);
            } else {
                a43Var = new a43(n43Var, itemSearchSuggestionBinding);
            }
            a43Var.a(this.c);
            mc mcVarB = qk3.b();
            kb.e(mcVarB, "getCurrentTheme()");
            this.d.parent.setBackground(mcVarB.t2(this.c));
        }
    }

    @Override // defpackage.rk
    public final void b(mc mcVar) {
        kb.f(mcVar, "appTheme");
        this.d.parent.setBackground(mcVar.t2(this.c));
    }
}
