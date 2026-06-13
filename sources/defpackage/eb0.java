package defpackage;

import android.animation.Animator;

/* JADX INFO: loaded from: classes2.dex */
public final class eb0 implements Animator.AnimatorListener {
    public final /* synthetic */ fb0 a;

    public eb0(fb0 fb0Var) {
        this.a = fb0Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.getClass();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        fb0 fb0Var = this.a;
        fb0Var.getClass();
        fb0Var.b.setText(tf3.a((int) 0.0f));
    }
}
