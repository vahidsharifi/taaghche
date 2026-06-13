package defpackage;

import android.animation.Animator;
import ir.mservices.presentation.views.ActionBarPopupWindow;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 implements Animator.AnimatorListener {
    public final /* synthetic */ ActionBarPopupWindow a;

    public n1(ActionBarPopupWindow actionBarPopupWindow) {
        this.a = actionBarPopupWindow;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        onAnimationEnd(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.a = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
