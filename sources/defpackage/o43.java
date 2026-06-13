package defpackage;

import android.content.Context;
import android.widget.ImageView;
import ir.taaghche.features.search.databinding.ItemSearchSuggestionBinding;

/* JADX INFO: loaded from: classes3.dex */
public final class o43 implements g43 {
    public final n43 a;
    public final ItemSearchSuggestionBinding b;

    public o43(n43 n43Var, ItemSearchSuggestionBinding itemSearchSuggestionBinding) {
        this.a = n43Var;
        this.b = itemSearchSuggestionBinding;
    }

    @Override // defpackage.g43
    public final void a(Context context) {
        kb.f(context, "context");
        tw1 tw1Var = this.a.data.icon;
        this.b.imgBook.setVisibility(8);
        ImageView imageView = this.b.imgSrc;
        imageView.setVisibility(0);
        qk2.f(context).n(ma0.f(tw1Var.imageUrl, 0, qk2.c(25.0f, context))).B(imageView);
        this.b.imgSrc.setColorFilter(qk3.b().F1(context));
    }
}
