package defpackage;

import android.content.Context;
import ir.taaghche.features.search.databinding.ItemSearchSuggestionShimmerBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class ya3 extends xi<ItemSearchSuggestionShimmerBinding> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya3(Context context, ItemSearchSuggestionShimmerBinding itemSearchSuggestionShimmerBinding) {
        super(context, itemSearchSuggestionShimmerBinding, null);
        kb.f(context, "context");
    }

    @Override // defpackage.rk
    public final void b(mc mcVar) {
        ItemSearchSuggestionShimmerBinding itemSearchSuggestionShimmerBinding = (ItemSearchSuggestionShimmerBinding) this.d;
        itemSearchSuggestionShimmerBinding.getRoot().setBackgroundColor(mcVar.w1(this.c));
        itemSearchSuggestionShimmerBinding.shmrImgBook.setBackgroundColor(mcVar.r1(this.c));
        itemSearchSuggestionShimmerBinding.shmrTxtTitle.setBackgroundColor(mcVar.r1(this.c));
    }
}
