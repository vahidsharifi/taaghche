package androidx.viewpager2.adapter;

import androidx.viewpager2.adapter.FragmentStateAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class b extends FragmentStateAdapter.d {
    public final /* synthetic */ FragmentStateAdapter.e a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FragmentStateAdapter.e eVar) {
        super(null);
        this.a = eVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter.d, androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onChanged() {
        this.a.b(true);
    }
}
