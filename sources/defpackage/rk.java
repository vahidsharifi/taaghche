package defpackage;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rk extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final m41<View, Integer, jq3> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public rk(Context context, ViewBinding viewBinding, m41<? super View, ? super Integer, jq3> m41Var) {
        super(viewBinding.getRoot());
        kb.f(context, "context");
        kb.f(viewBinding, "binding");
        this.a = m41Var;
        viewBinding.getRoot().setOnClickListener(new sq1(this, 5));
    }

    public abstract void a(x42 x42Var);

    public abstract void b(mc mcVar);
}
