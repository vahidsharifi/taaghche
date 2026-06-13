package defpackage;

import android.animation.Animator;

/* JADX INFO: loaded from: classes2.dex */
public final class ip2 implements Animator.AnimatorListener {
    public final /* synthetic */ w31<jq3> a;

    public ip2(w31<jq3> w31Var) {
        this.a = w31Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
