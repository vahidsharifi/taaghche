package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class j7 extends AnimatorListenerAdapter {
    public final /* synthetic */ r6 a = null;

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        r6 r6Var = this.a;
        if (r6Var != null) {
            r6Var.a();
        }
    }
}
