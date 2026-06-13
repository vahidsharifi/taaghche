package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class s00 extends AnimatorListenerAdapter {
    public final /* synthetic */ w00 a;

    public s00(w00 w00Var) {
        this.a = w00Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        this.a.S.myLocation.setVisibility(0);
    }
}
