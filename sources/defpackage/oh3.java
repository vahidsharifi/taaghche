package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import ir.taaghche.features.search.databinding.ItemSearchSuggestionBinding;
import ir.taaghche.features.search.databinding.ItemSearchSuggestionShimmerBinding;
import ir.taaghche.features.search.databinding.ItemTextBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class oh3 implements y42 {
    public final Context a;
    public final m41<View, Integer, jq3> b;

    /* JADX WARN: Multi-variable type inference failed */
    public oh3(Context context, m41<? super View, ? super Integer, jq3> m41Var) {
        this.a = context;
        this.b = m41Var;
    }

    @Override // defpackage.y42
    public final rk a(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        if (i == 0) {
            ItemSearchSuggestionBinding itemSearchSuggestionBindingInflate = ItemSearchSuggestionBinding.inflate(b(), viewGroup, false);
            kb.e(itemSearchSuggestionBindingInflate, "inflate(inflater, parent, false)");
            return new ph3(this.a, itemSearchSuggestionBindingInflate, this.b);
        }
        if (i == 1) {
            ItemSearchSuggestionShimmerBinding itemSearchSuggestionShimmerBindingInflate = ItemSearchSuggestionShimmerBinding.inflate(b(), viewGroup, false);
            kb.e(itemSearchSuggestionShimmerBindingInflate, "inflate(inflater, parent, false)");
            return new ya3(this.a, itemSearchSuggestionShimmerBindingInflate);
        }
        if (i == 3) {
            ItemSearchSuggestionBinding itemSearchSuggestionBindingInflate2 = ItemSearchSuggestionBinding.inflate(b(), viewGroup, false);
            kb.e(itemSearchSuggestionBindingInflate2, "inflate(inflater, parent, false)");
            return new ph3(this.a, itemSearchSuggestionBindingInflate2, this.b);
        }
        ItemTextBinding itemTextBindingInflate = ItemTextBinding.inflate(b(), viewGroup, false);
        kb.e(itemTextBindingInflate, "inflate(inflater, parent, false)");
        itemTextBindingInflate.getRoot().setBackgroundColor(qk3.b().S1(this.a));
        itemTextBindingInflate.title.setTextColor(qk3.b().Q1(this.a));
        itemTextBindingInflate.getRoot().setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        return new o92(this.a, itemTextBindingInflate, this.b);
    }

    public final LayoutInflater b() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a);
        kb.e(layoutInflaterFrom, "from(context)");
        return layoutInflaterFrom;
    }
}
