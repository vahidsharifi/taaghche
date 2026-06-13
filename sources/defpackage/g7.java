package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class g7 extends AnimatorListenerAdapter {
    public final /* synthetic */ View a;
    public final /* synthetic */ r6 b;

    public g7(View view, r6 r6Var) {
        this.a = view;
        this.b = r6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.setVisibility(0);
        this.b.a();
    }
}
