package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import carbon.widget.LinearLayout;

/* JADX INFO: loaded from: classes.dex */
public final class ft1 extends AnimatorListenerAdapter {
    public final /* synthetic */ LinearLayout a;

    public ft1(LinearLayout linearLayout) {
        this.a = linearLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.removeListener(this);
        this.a.s = null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        animator.removeListener(this);
        this.a.s = null;
    }
}
