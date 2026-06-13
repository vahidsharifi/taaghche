package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class b10 extends AnimatorListenerAdapter {
    public final /* synthetic */ w00 a;

    public b10(w00 w00Var) {
        this.a = w00Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.S.checkInTimer.setVisibility(8);
    }
}
