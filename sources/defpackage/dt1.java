package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class dt1 extends AnimatorListenerAdapter {
    public final /* synthetic */ et1 a;

    public dt1(et1 et1Var) {
        this.a = et1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        et1 et1Var = this.a;
        if (et1Var.j) {
            et1Var.d.setRepeatCount(-1);
            et1 et1Var2 = this.a;
            et1Var2.k.onAnimationEnd(et1Var2.a);
            this.a.j = false;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        et1 et1Var = this.a;
        et1Var.g = (et1Var.g + 1) % et1Var.f.c.length;
        et1Var.h = true;
    }
}
