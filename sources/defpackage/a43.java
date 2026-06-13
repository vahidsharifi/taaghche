package defpackage;

import android.content.Context;
import ir.taaghche.features.search.databinding.ItemSearchSuggestionBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class a43 implements g43 {
    public final ItemSearchSuggestionBinding a;

    public a43(n43 n43Var, ItemSearchSuggestionBinding itemSearchSuggestionBinding) {
        this.a = itemSearchSuggestionBinding;
    }

    @Override // defpackage.g43
    public final void a(Context context) {
        kb.f(context, "context");
        ItemSearchSuggestionBinding itemSearchSuggestionBinding = this.a;
        itemSearchSuggestionBinding.imgSrc.setVisibility(8);
        itemSearchSuggestionBinding.imgBook.setVisibility(8);
        itemSearchSuggestionBinding.imgSrc.setColorFilter(qk3.b().F1(context));
    }
}
