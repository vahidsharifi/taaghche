package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import ir.taaghche.features.search.databinding.ItemQuickLinksBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class en2 extends rk {
    public final Context c;
    public final ItemQuickLinksBinding d;
    public final m41<View, Integer, jq3> e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public en2(Context context, ItemQuickLinksBinding itemQuickLinksBinding, m41<? super View, ? super Integer, jq3> m41Var) {
        super(context, itemQuickLinksBinding, m41Var);
        kb.f(context, "context");
        kb.f(itemQuickLinksBinding, "binding");
        this.c = context;
        this.d = itemQuickLinksBinding;
        this.e = m41Var;
    }

    @Override // defpackage.rk
    public final void a(x42 x42Var) {
        Object obj = x42Var.a;
        if (obj instanceof hy) {
            kb.d(obj, "null cannot be cast to non-null type ir.taaghche.dataprovider.data.netobject.CategoryWrapper");
            hy hyVar = (hy) obj;
            this.d.categoriesItemTitle.setText(hyVar.title);
            String str = hyVar.color;
            if (str != null) {
                this.d.categoriesItemTitle.setTextColor(ma0.o(str));
            } else {
                this.d.categoriesItemTitle.setTextColor(qk3.b().Q1(this.c));
            }
            if (hyVar.children != null) {
                this.d.categoriesItemArrow.setVisibility(0);
                String str2 = hyVar.color;
                if (str2 != null) {
                    this.d.categoriesItemArrow.setColorFilter(ma0.o(str2));
                } else {
                    this.d.categoriesItemArrow.setColorFilter(qk3.b().Q1(this.c));
                }
            } else {
                this.d.categoriesItemArrow.setVisibility(8);
            }
            this.d.categoryItemIcon.setVisibility(0);
            String str3 = hyVar.color;
            if (str3 != null) {
                this.d.categoryItemIcon.setColorFilter(ma0.o(str3));
            } else {
                this.d.categoryItemIcon.setColorFilter(qk3.b().Q1(this.c));
            }
            if (ma0.m(hyVar.iconUrl)) {
                this.d.categoryItemIcon.setVisibility(8);
            } else {
                String str4 = hyVar.iconUrl;
                kb.e(str4, "iconUrl");
                ew2<Drawable> ew2VarN = qk2.f(this.c).n(ma0.e(str4, 0, qk2.c(25.0f, this.c)));
                ma0.e(str4, 0, qk2.c(25.0f, this.c));
                ew2VarN.q(ic.g()).B(this.d.categoryItemIcon);
            }
            mc mcVarB = qk3.b();
            kb.e(mcVarB, "getCurrentTheme()");
            b(mcVarB);
        }
    }

    @Override // defpackage.rk
    public final void b(mc mcVar) {
        ItemQuickLinksBinding itemQuickLinksBinding = this.d;
        itemQuickLinksBinding.categoriesItemTitle.setTextColor(mcVar.Q1(this.c));
        itemQuickLinksBinding.categoryItemIcon.setColorFilter(mcVar.Q1(this.c));
        itemQuickLinksBinding.categoriesItemArrow.setColorFilter(mcVar.Q1(this.c));
        itemQuickLinksBinding.catDivider.setBackgroundColor(mcVar.u0(this.c));
        itemQuickLinksBinding.categoriesItemRoot.setBackgroundColor(mcVar.S1(this.c));
    }
}
