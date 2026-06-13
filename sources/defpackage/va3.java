package defpackage;

import android.content.Context;
import ir.taaghche.features.search.databinding.ItemSearchCategoryShimmerBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class va3 extends xi<ItemSearchCategoryShimmerBinding> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va3(Context context, ItemSearchCategoryShimmerBinding itemSearchCategoryShimmerBinding) {
        super(context, itemSearchCategoryShimmerBinding, null);
        kb.f(context, "context");
    }

    @Override // defpackage.rk
    public final void b(mc mcVar) {
        ((ItemSearchCategoryShimmerBinding) this.d).shmrSearchCategoryRoot.setBackground(qk3.b().H(this.c));
    }
}
