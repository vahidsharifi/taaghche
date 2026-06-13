package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import ir.taaghche.features.search.ui.SearchResultView;

/* JADX INFO: loaded from: classes3.dex */
public final class e53 extends RecyclerView.OnScrollListener {
    public final /* synthetic */ SearchResultView a;

    public e53(SearchResultView searchResultView) {
        this.a = searchResultView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        kb.f(recyclerView, "recyclerView");
        if (recyclerView.computeVerticalScrollExtent() + recyclerView.computeVerticalScrollOffset() == recyclerView.computeVerticalScrollRange()) {
            y23 y23Var = ic.a;
            if (y23Var != null) {
                y23Var.c("sch_scroll_resultend", null);
                return;
            }
            return;
        }
        if (recyclerView.computeVerticalScrollOffset() > 0) {
            this.a.d(true);
        } else if (recyclerView.computeVerticalScrollOffset() == 0) {
            this.a.d(false);
        }
    }
}
