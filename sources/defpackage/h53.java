package defpackage;

import android.content.Context;
import ir.taaghche.features.search.databinding.ItemSearchSuggestionBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class h53 implements g43 {
    public final n43 a;
    public final ItemSearchSuggestionBinding b;

    public h53(n43 n43Var, ItemSearchSuggestionBinding itemSearchSuggestionBinding) {
        this.a = n43Var;
        this.b = itemSearchSuggestionBinding;
    }

    @Override // defpackage.g43
    public final void a(Context context) {
        kb.f(context, "context");
        tw1 tw1Var = this.a.data.icon;
        ItemSearchSuggestionBinding itemSearchSuggestionBinding = this.b;
        itemSearchSuggestionBinding.imgSrc.setVisibility(8);
        itemSearchSuggestionBinding.imgBook.setVisibility(0);
        itemSearchSuggestionBinding.imgBook.setAudioBookCover(false);
        itemSearchSuggestionBinding.imgBook.getLayoutParams().width = qk2.c(45.0f, context);
        itemSearchSuggestionBinding.imgBook.z(tw1Var.imageUrl, true);
        itemSearchSuggestionBinding.imgBook.w();
        itemSearchSuggestionBinding.imgSrc.setColorFilter(qk3.b().F1(context));
    }
}
