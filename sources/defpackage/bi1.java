package defpackage;

import android.view.animation.AlphaAnimation;

/* JADX INFO: loaded from: classes2.dex */
public final class bi1 implements Runnable {
    public final /* synthetic */ zh1 a;

    public bi1(zh1 zh1Var) {
        this.a = zh1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.1f, 1.0f);
        alphaAnimation.setDuration(180L);
        this.a.b0.setAnimation(alphaAnimation);
        this.a.y();
        this.a.b0.setVisibility(0);
    }
}
