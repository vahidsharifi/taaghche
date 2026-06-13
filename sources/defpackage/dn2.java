package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import ir.taaghche.features.search.databinding.ItemQuickLinksBinding;
import ir.taaghche.features.search.databinding.ItemQuickLinksShimmerBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class dn2 implements y42 {
    public final Context a;
    public final m41<View, Integer, jq3> b;

    /* JADX WARN: Multi-variable type inference failed */
    public dn2(Context context, m41<? super View, ? super Integer, jq3> m41Var) {
        this.a = context;
        this.b = m41Var;
    }

    @Override // defpackage.y42
    public final rk a(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        if (i == 0) {
            return new en2(this.a, ItemQuickLinksBinding.inflate(b(), viewGroup, false), this.b);
        }
        if (i == 1) {
            return new m43(this.a, ItemQuickLinksShimmerBinding.inflate(b(), viewGroup, false), this.b);
        }
        if (i != 2) {
            return new en2(this.a, ItemQuickLinksBinding.inflate(b(), viewGroup, false), this.b);
        }
        return new en2(this.a, ItemQuickLinksBinding.inflate(b(), viewGroup, false), this.b);
    }

    public final LayoutInflater b() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a);
        kb.e(layoutInflaterFrom, "from(context)");
        return layoutInflaterFrom;
    }
}
