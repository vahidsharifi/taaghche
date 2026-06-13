package defpackage;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes2.dex */
public final class jc3 implements Animation.AnimationListener {
    public final /* synthetic */ kc3 a;

    public jc3(kc3 kc3Var) {
        this.a = kc3Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.a.a();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}
