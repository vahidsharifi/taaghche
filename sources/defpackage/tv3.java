package defpackage;

import android.animation.Animator;
import android.view.View;
import com.google.android.gms.analytics.ecommerce.Promotion;

/* JADX INFO: loaded from: classes3.dex */
public final class tv3 implements Animator.AnimatorListener {
    public final View a;
    public final int b;
    public final w31<jq3> c;
    public final w31<jq3> d;

    public tv3(View view, int i) {
        kb.f(view, Promotion.ACTION_VIEW);
        this.a = view;
        this.b = i;
        this.c = null;
        this.d = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.a.setVisibility(this.b);
        w31<jq3> w31Var = this.d;
        if (w31Var != null) {
            w31Var.invoke();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.setVisibility(0);
        w31<jq3> w31Var = this.c;
        if (w31Var != null) {
            w31Var.invoke();
        }
    }
}
