package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public final class d53 extends RecyclerView.OnScrollListener {
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        y23 y23Var;
        kb.f(recyclerView, "recyclerView");
        if (recyclerView.computeHorizontalScrollOffset() != 0 || (y23Var = ic.a) == null) {
            return;
        }
        y23Var.c("sch_scroll_filtertagend", null);
    }
}
