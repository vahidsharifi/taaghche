package defpackage;

import android.animation.Animator;
import ir.mservices.mybook.databinding.DialogFragmentSelectInterestBinding;

/* JADX INFO: loaded from: classes2.dex */
public final class l63 implements Animator.AnimatorListener {
    public final /* synthetic */ DialogFragmentSelectInterestBinding a;

    public l63(DialogFragmentSelectInterestBinding dialogFragmentSelectInterestBinding) {
        this.a = dialogFragmentSelectInterestBinding;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.registerInterestRoot.setVisibility(0);
        this.a.progressbar.setVisibility(8);
        this.a.empty.setVisibility(8);
        this.a.recyclerView.setVisibility(0);
    }
}
