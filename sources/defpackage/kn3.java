package defpackage;

import androidx.core.widget.NestedScrollView;
import androidx.paging.CombinedLoadStates;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.appbar.AppBarLayout;
import ir.mservices.mybook.databinding.FragmentTransactionsBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class kn3 extends fp1 implements y31<CombinedLoadStates, jq3> {
    public final /* synthetic */ ln3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn3(ln3 ln3Var) {
        super(1);
        this.a = ln3Var;
    }

    @Override // defpackage.y31
    public final jq3 invoke(CombinedLoadStates combinedLoadStates) {
        CombinedLoadStates combinedLoadStates2 = combinedLoadStates;
        kb.f(combinedLoadStates2, "loadState");
        if (combinedLoadStates2.getAppend().getEndOfPaginationReached()) {
            FragmentTransactionsBinding fragmentTransactionsBinding = this.a.q;
            kb.c(fragmentTransactionsBinding);
            SwipeRefreshLayout swipeRefreshLayout = fragmentTransactionsBinding.srlEmptyList;
            kb.e(swipeRefreshLayout, "binding.srlEmptyList");
            swipeRefreshLayout.setVisibility(this.a.r.getItemCount() < 1 ? 0 : 8);
            FragmentTransactionsBinding fragmentTransactionsBinding2 = this.a.q;
            kb.c(fragmentTransactionsBinding2);
            AppBarLayout appBarLayout = fragmentTransactionsBinding2.appbar;
            kb.e(appBarLayout, "binding.appbar");
            appBarLayout.setVisibility(this.a.r.getItemCount() > 0 ? 0 : 8);
            FragmentTransactionsBinding fragmentTransactionsBinding3 = this.a.q;
            kb.c(fragmentTransactionsBinding3);
            NestedScrollView nestedScrollView = fragmentTransactionsBinding3.nsvTransaction;
            kb.e(nestedScrollView, "binding.nsvTransaction");
            nestedScrollView.setVisibility(this.a.r.getItemCount() > 0 ? 0 : 8);
        }
        return jq3.a;
    }
}
