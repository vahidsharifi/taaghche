package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import defpackage.dk;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qk<T> extends RecyclerView.ViewHolder implements View.OnClickListener {
    public final dk.a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk(ViewBinding viewBinding, dk.a aVar) {
        super(viewBinding.getRoot());
        kb.f(viewBinding, "viewBinding");
        this.a = aVar;
        viewBinding.getRoot().setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        kb.f(view, "v");
        dk.a aVar = this.a;
        if (aVar != null) {
            aVar.i1(getAdapterPosition(), view);
        }
    }
}
