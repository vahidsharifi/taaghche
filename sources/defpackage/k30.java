package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

/* JADX INFO: loaded from: classes2.dex */
public final class k30 extends AnimatorListenerAdapter {
    public final /* synthetic */ l30 a;

    public k30(l30 l30Var) {
        this.a = l30Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.a();
        l30 l30Var = this.a;
        Animatable2Compat.AnimationCallback animationCallback = l30Var.k;
        if (animationCallback != null) {
            animationCallback.onAnimationEnd(l30Var.a);
        }
    }
}
