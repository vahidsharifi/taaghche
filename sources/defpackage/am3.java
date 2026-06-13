package defpackage;

import android.animation.Animator;
import defpackage.yl3;

/* JADX INFO: loaded from: classes2.dex */
public final class am3 implements Animator.AnimatorListener {
    public boolean a;
    public final /* synthetic */ yl3.d b;

    public am3(yl3.d dVar) {
        this.b = dVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a) {
            return;
        }
        this.b.getClass();
        yl3.d dVar = this.b;
        dVar.getClass();
        dVar.H = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.b.setVisibility(0);
        this.a = false;
    }
}
