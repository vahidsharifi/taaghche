package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import ir.mservices.mybook.databinding.LoadStateFooterViewItemBinding;
import ir.mservices.presentation.LProgressWheel;
import ir.mservices.presentation.TextView;
import ir.mservices.presentation.views.ButtonWithLoading;

/* JADX INFO: loaded from: classes2.dex */
public final class je2 extends AnimatorListenerAdapter {
    public final /* synthetic */ ie2 a;

    public je2(ie2 ie2Var) {
        this.a = ie2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        LoadStateFooterViewItemBinding loadStateFooterViewItemBinding = this.a.a;
        LProgressWheel lProgressWheel = loadStateFooterViewItemBinding.progressBar;
        kb.e(lProgressWheel, "progressBar");
        lProgressWheel.setVisibility(8);
        TextView textView = loadStateFooterViewItemBinding.title;
        kb.e(textView, "title");
        textView.setVisibility(0);
        ButtonWithLoading buttonWithLoading = loadStateFooterViewItemBinding.retryButton;
        kb.e(buttonWithLoading, "retryButton");
        buttonWithLoading.setVisibility(0);
    }
}
