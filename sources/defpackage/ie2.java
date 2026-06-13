package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.databinding.LoadStateFooterViewItemBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class ie2 extends RecyclerView.ViewHolder {
    public static final a c = new a();
    public final LoadStateFooterViewItemBinding a;
    public final w31<jq3> b;

    public static final class a {
    }

    public ie2(LoadStateFooterViewItemBinding loadStateFooterViewItemBinding, w31<jq3> w31Var) {
        super(loadStateFooterViewItemBinding.getRoot());
        this.a = loadStateFooterViewItemBinding;
        this.b = w31Var;
        loadStateFooterViewItemBinding.retryButton.setOnClickListener(new kg3(this, 6));
    }
}
