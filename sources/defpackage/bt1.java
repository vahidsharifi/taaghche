package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class bt1 extends AnimatorListenerAdapter {
    public final /* synthetic */ ct1 a;

    public bt1(ct1 ct1Var) {
        this.a = ct1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        ct1 ct1Var = this.a;
        ct1Var.g = (ct1Var.g + 1) % ct1Var.f.c.length;
        ct1Var.h = true;
    }
}
