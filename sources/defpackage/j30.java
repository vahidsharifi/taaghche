package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class j30 extends AnimatorListenerAdapter {
    public final /* synthetic */ l30 a;

    public j30(l30 l30Var) {
        this.a = l30Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        l30 l30Var = this.a;
        l30Var.h = (l30Var.h + 4) % l30Var.g.c.length;
    }
}
