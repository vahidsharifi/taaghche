package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class ml1 extends FragmentStateAdapter {
    public ArrayList<t42> a;

    public ml1(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.a = new ArrayList<>();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment createFragment(int i) {
        t42 t42Var = this.a.get(i);
        kb.e(t42Var, "fragments[position]");
        return t42Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }
}
