package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import ir.mservices.mybook.core.MainActivity;
import ir.mservices.mybook.databinding.FragmentBookDetailsLastCardItemBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class jn extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final MainActivity a;
    public final pk0 b;

    public jn(MainActivity mainActivity, pk0 pk0Var) {
        kb.f(mainActivity, "activity");
        this.a = mainActivity;
        this.b = pk0Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        kb.f(viewHolder, "holder");
        mc mcVarB = qk3.b();
        FragmentBookDetailsLastCardItemBinding fragmentBookDetailsLastCardItemBinding = ((kn) viewHolder).b;
        fragmentBookDetailsLastCardItemBinding.image.setImageDrawable(mcVarB != null ? mcVarB.g1(fragmentBookDetailsLastCardItemBinding.getRoot().getContext()) : null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        kb.f(viewGroup, "parent");
        FragmentBookDetailsLastCardItemBinding fragmentBookDetailsLastCardItemBindingInflate = FragmentBookDetailsLastCardItemBinding.inflate(LayoutInflater.from(this.a), viewGroup, false);
        kb.e(fragmentBookDetailsLastCardItemBindingInflate, "inflate(LayoutInflater.f…activity), parent, false)");
        fragmentBookDetailsLastCardItemBindingInflate.button.setOnClickListener(new yy(this, 5));
        fragmentBookDetailsLastCardItemBindingInflate.getRoot().getLayoutParams().height = qk2.i(this.a);
        return new kn(fragmentBookDetailsLastCardItemBindingInflate);
    }
}
