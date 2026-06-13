package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import ir.taaghche.features.search.databinding.ItemSearchCategoryBinding;
import ir.taaghche.features.search.databinding.ItemSearchCategoryShimmerBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class fy implements y42 {
    public final Context a;
    public final m41<View, Integer, jq3> b;

    /* JADX WARN: Multi-variable type inference failed */
    public fy(Context context, m41<? super View, ? super Integer, jq3> m41Var) {
        this.a = context;
        this.b = m41Var;
    }

    @Override // defpackage.y42
    public final rk a(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        if (i == 0) {
            ItemSearchCategoryBinding itemSearchCategoryBindingInflate = ItemSearchCategoryBinding.inflate(b(), viewGroup, false);
            kb.e(itemSearchCategoryBindingInflate, "inflate(inflater, parent, false)");
            return new gy(this.a, itemSearchCategoryBindingInflate, this.b);
        }
        if (i != 1) {
            ItemSearchCategoryBinding itemSearchCategoryBindingInflate2 = ItemSearchCategoryBinding.inflate(b(), viewGroup, false);
            kb.e(itemSearchCategoryBindingInflate2, "inflate(inflater, parent, false)");
            return new gy(this.a, itemSearchCategoryBindingInflate2, this.b);
        }
        ItemSearchCategoryShimmerBinding itemSearchCategoryShimmerBindingInflate = ItemSearchCategoryShimmerBinding.inflate(b(), viewGroup, false);
        kb.e(itemSearchCategoryShimmerBindingInflate, "inflate(inflater, parent, false)");
        return new va3(this.a, itemSearchCategoryShimmerBindingInflate);
    }

    public final LayoutInflater b() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a);
        kb.e(layoutInflaterFrom, "from(context)");
        return layoutInflaterFrom;
    }
}
