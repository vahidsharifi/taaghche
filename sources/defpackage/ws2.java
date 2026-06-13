package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import carbon.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class ws2 extends AnimatorListenerAdapter {
    public final /* synthetic */ int a = 4;
    public final /* synthetic */ RecyclerView b;

    public ws2(RecyclerView recyclerView) {
        this.b = recyclerView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        animator.removeListener(this);
        this.b.H = null;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (((ValueAnimator) animator).getAnimatedFraction() == 1.0f) {
            this.b.setVisibility(this.a);
        }
        animator.removeListener(this);
        this.b.H = null;
    }
}
