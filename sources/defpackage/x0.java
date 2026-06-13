package defpackage;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes2.dex */
public final class x0 implements Animation.AnimationListener {
    public final /* synthetic */ v0 a;

    public x0(v0 v0Var) {
        this.a = v0Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.a.s.imageCapture.setVisibility(4);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
