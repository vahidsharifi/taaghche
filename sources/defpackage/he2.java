package defpackage;

import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.paging.LoadState;
import androidx.paging.LoadStateAdapter;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ie2;
import ir.mservices.mybook.R;
import ir.mservices.mybook.databinding.LoadStateFooterViewItemBinding;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public final class he2 extends LoadStateAdapter<ie2> {
    public final w31<jq3> a;

    public he2(w31<jq3> w31Var) {
        this.a = w31Var;
    }

    @Override // androidx.paging.LoadStateAdapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, LoadState loadState) {
        ie2 ie2Var = (ie2) viewHolder;
        kb.f(ie2Var, "holder");
        kb.f(loadState, "loadState");
        if (loadState instanceof LoadState.Error) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addListener(new je2(ie2Var));
            valueAnimatorOfFloat.addUpdateListener(new y5(ie2Var, 2));
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.start();
        }
        if (loadState instanceof LoadState.Loading) {
            LoadStateFooterViewItemBinding loadStateFooterViewItemBinding = ie2Var.a;
            TextView textView = loadStateFooterViewItemBinding.title;
            kb.e(textView, "title");
            textView.setVisibility(8);
            ButtonWithLoading buttonWithLoading = loadStateFooterViewItemBinding.retryButton;
            kb.e(buttonWithLoading, "retryButton");
            buttonWithLoading.setVisibility(8);
            LProgressWheel lProgressWheel = loadStateFooterViewItemBinding.progressBar;
            kb.e(lProgressWheel, "progressBar");
            lProgressWheel.setVisibility(0);
        }
        mc mcVarB = qk3.b();
        kb.e(mcVarB, "getCurrentTheme()");
        LoadStateFooterViewItemBinding loadStateFooterViewItemBinding2 = ie2Var.a;
        loadStateFooterViewItemBinding2.progressBar.setBarColor(mcVarB.l2(loadStateFooterViewItemBinding2.getRoot().getContext()));
        loadStateFooterViewItemBinding2.title.setTextColor(mcVarB.Q1(ie2Var.a.getRoot().getContext()));
        loadStateFooterViewItemBinding2.retryButton.setBackground(mcVarB.X1(ie2Var.a.getRoot().getContext()));
    }

    @Override // androidx.paging.LoadStateAdapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, LoadState loadState) {
        kb.f(viewGroup, "parent");
        kb.f(loadState, "loadState");
        ie2.a aVar = ie2.c;
        w31<jq3> w31Var = this.a;
        kb.f(w31Var, "retry");
        LoadStateFooterViewItemBinding loadStateFooterViewItemBindingBind = LoadStateFooterViewItemBinding.bind(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.load_state_footer_view_item, viewGroup, false));
        kb.e(loadStateFooterViewItemBindingBind, "bind(view)");
        return new ie2(loadStateFooterViewItemBindingBind, w31Var);
    }
}
