package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class uj extends RecyclerView.OnScrollListener {
    public final /* synthetic */ sj<Object> a;

    public uj(sj<Object> sjVar) {
        this.a = sjVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        kb.f(recyclerView, "recyclerView");
        sj<Object> sjVar = this.a;
        int i3 = sj.z;
        sjVar.getClass();
        if (recyclerView.getLayoutManager() instanceof LinearLayoutManager) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kb.d(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            sjVar.U2().swipeRefresh.setEnabled(((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition() == 0);
        }
    }
}
