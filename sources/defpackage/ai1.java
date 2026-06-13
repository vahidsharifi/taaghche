package defpackage;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public final class ai1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ int b;
    public final /* synthetic */ zh1 c;

    public ai1(zh1 zh1Var, float f, int i) {
        this.c = zh1Var;
        this.a = f;
        this.b = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        zh1 zh1Var = this.c;
        zh1Var.g = zh1Var.z;
        float f = this.a;
        if (f - zh1Var.F[this.b] > 0.0f) {
            zh1Var.z = f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
        } else {
            zh1Var.z = ((Float) valueAnimator.getAnimatedValue()).floatValue() + f;
        }
        zh1 zh1Var2 = this.c;
        zh1Var2.w(zh1Var2.z);
        this.c.setSeekListener(false);
        zh1 zh1Var3 = this.c;
        yh1 yh1Var = zh1Var3.T;
        if (yh1Var != null && zh1Var3.W) {
            yh1Var.c();
            this.c.y();
        }
        this.c.invalidate();
    }
}
