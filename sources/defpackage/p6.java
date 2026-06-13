package defpackage;

import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class p6 implements ValueAnimator.AnimatorUpdateListener {
    public ColorMatrix a = new ColorMatrix();
    public ColorMatrix b = new ColorMatrix();
    public final /* synthetic */ vt3 c;
    public final /* synthetic */ AccelerateDecelerateInterpolator d;

    public p6(vt3 vt3Var, AccelerateDecelerateInterpolator accelerateDecelerateInterpolator) {
        this.c = vt3Var;
        this.d = accelerateDecelerateInterpolator;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        vt3 vt3Var = this.c;
        ImageView imageView = (ImageView) vt3Var.a;
        float animatedFraction = vt3Var.getAnimatedFraction();
        this.a.setSaturation(((Float) this.c.getAnimatedValue()).floatValue());
        float f = 1.0f - animatedFraction;
        float interpolation = 2.0f - this.d.getInterpolation(Math.min((4.0f * f) / 3.0f, 1.0f));
        this.b.setScale(interpolation, interpolation, interpolation, 1.0f);
        this.a.preConcat(this.b);
        imageView.setColorFilter(new ColorMatrixColorFilter(this.a));
        imageView.setAlpha(this.d.getInterpolation(Math.min(f * 2.0f, 1.0f)));
    }
}
