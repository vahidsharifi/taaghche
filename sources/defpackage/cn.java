package defpackage;

import androidx.annotation.NonNull;
import ir.mservices.mybook.databinding.ItemBookdetailsErrorBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class cn extends tn {
    public ItemBookdetailsErrorBinding b;

    public cn(@NonNull ItemBookdetailsErrorBinding itemBookdetailsErrorBinding) {
        super(itemBookdetailsErrorBinding.getRoot());
        this.b = itemBookdetailsErrorBinding;
        mc mcVarB = qk3.b();
        ItemBookdetailsErrorBinding itemBookdetailsErrorBinding2 = this.b;
        itemBookdetailsErrorBinding2.image.setColorFilter(mcVarB.Q1(itemBookdetailsErrorBinding2.getRoot().getContext()));
        ItemBookdetailsErrorBinding itemBookdetailsErrorBinding3 = this.b;
        itemBookdetailsErrorBinding3.text.setTextColor(mcVarB.Q1(itemBookdetailsErrorBinding3.getRoot().getContext()));
    }
}
