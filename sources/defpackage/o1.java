package defpackage;

import android.animation.Animator;
import ir.mservices.presentation.views.ActionBarPopupWindow;

/* JADX INFO: loaded from: classes3.dex */
public final class o1 implements Animator.AnimatorListener {
    public final /* synthetic */ ActionBarPopupWindow a;

    public o1(ActionBarPopupWindow actionBarPopupWindow) {
        this.a = actionBarPopupWindow;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        onAnimationEnd(animator);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ActionBarPopupWindow actionBarPopupWindow = this.a;
        actionBarPopupWindow.a = null;
        actionBarPopupWindow.setFocusable(false);
        try {
            super/*android.widget.PopupWindow*/.dismiss();
        } catch (Exception unused) {
        }
        this.a.c();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
