package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes.dex */
public final class a20 extends AnimatorListenerAdapter {
    public final /* synthetic */ b20 a;

    public a20(b20 b20Var) {
        this.a = b20Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.d().reverse();
    }
}
