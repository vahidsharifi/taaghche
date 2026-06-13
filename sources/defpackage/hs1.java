package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import ir.mservices.mybook.R;
import ir.taaghche.features.search.databinding.ItemSearchSuggestionShimmerBinding;
import ir.taaghche.features.search.databinding.ItemTextBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class hs1 implements y42 {
    public final Context a;
    public final bp b;
    public final oi3 c;
    public final m41<View, Integer, jq3> d;

    /* JADX WARN: Multi-variable type inference failed */
    public hs1(Context context, bp bpVar, oi3 oi3Var, m41<? super View, ? super Integer, jq3> m41Var) {
        this.a = context;
        this.b = bpVar;
        this.c = oi3Var;
        this.d = m41Var;
    }

    @Override // defpackage.y42
    public final rk a(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        if (i != 0) {
            if (i == 1) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a);
                kb.e(layoutInflaterFrom, "from(context)");
                ItemSearchSuggestionShimmerBinding itemSearchSuggestionShimmerBindingInflate = ItemSearchSuggestionShimmerBinding.inflate(layoutInflaterFrom, viewGroup, false);
                kb.e(itemSearchSuggestionShimmerBindingInflate, "inflate(inflater, parent, false)");
                return new xa3(this.a, itemSearchSuggestionShimmerBindingInflate);
            }
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(this.a);
            kb.e(layoutInflaterFrom2, "from(context)");
            ItemTextBinding itemTextBindingInflate = ItemTextBinding.inflate(layoutInflaterFrom2, viewGroup, false);
            kb.e(itemTextBindingInflate, "inflate(inflater, parent, false)");
            itemTextBindingInflate.getRoot().setBackgroundColor(qk3.b().S1(this.a));
            itemTextBindingInflate.title.setTextColor(qk3.b().Q1(this.a));
            itemTextBindingInflate.getRoot().setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            return new o92(this.a, itemTextBindingInflate, this.d);
        }
        Context context = this.a;
        bp bpVar = this.b;
        oi3 oi3Var = this.c;
        z82 z82Var = new z82(context, bpVar, oi3Var.g, oi3Var.h, oi3Var.f);
        z82Var.getRoot().setLayoutParams(new LinearLayout.LayoutParams((this.a.getResources().getDimensionPixelSize(R.dimen.new_small_padding) * 2) + this.b.c(), -2));
        int iC = this.b.c();
        int iA = this.b.a();
        int dimensionPixelSize = z82Var.c.getResources().getDimensionPixelSize(R.dimen.new_half_large_padding);
        z82Var.a.getLayoutParams().width = iC;
        z82Var.a.getLayoutParams().height = iC;
        ((ViewGroup.MarginLayoutParams) z82Var.a.getLayoutParams()).setMargins(dimensionPixelSize, (dimensionPixelSize + iA) - iC, dimensionPixelSize, dimensionPixelSize);
        z82Var.b.getLayoutParams().width = iC;
        z82Var.b.getLayoutParams().height = iA;
        ((ViewGroup.MarginLayoutParams) z82Var.b.getLayoutParams()).setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        return new ts1(this.a, z82Var, this.d);
    }
}
