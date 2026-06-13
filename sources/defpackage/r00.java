package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class r00 extends AnimatorListenerAdapter {
    public final /* synthetic */ w00 a;

    public r00(w00 w00Var) {
        this.a = w00Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        w00 w00Var = this.a;
        w00Var.T.post(w00Var.W);
        w00 w00Var2 = this.a;
        w00Var2.T.post(w00Var2.X);
        w00 w00Var3 = this.a;
        w00Var3.T.postDelayed(w00Var3.V, 700L);
        w00 w00Var4 = this.a;
        w00Var4.getClass();
        try {
            if (w00Var4.R2()) {
                return;
            }
            w00Var4.Q2();
            if (w00Var4.s || !w00Var4.y || w00Var4.O.size() != 0 || w00Var4.H == null) {
                return;
            }
            w00Var4.y = false;
            w00Var4.s = true;
            w00Var4.S2();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.S.checkInBoxHolder.setVisibility(0);
    }
}
