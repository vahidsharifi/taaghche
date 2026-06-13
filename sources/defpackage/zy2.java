package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class zy2 extends ty2 {
    public static final LinearInterpolator u = new LinearInterpolator();
    public static final e v = new e();
    public static final iz0 w = new b();
    public static final iz0 x = new c();
    public static final iz0 y = new d();
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public boolean r;
    public boolean s;
    public final a t;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            zy2.this.s = true;
        }
    }

    public static class b extends iz0 {
        public b() {
            super("tweenRadius", 0);
        }

        @Override // defpackage.iz0
        public final void b(Object obj, float f) {
            zy2 zy2Var = (zy2) obj;
            zy2Var.o = f;
            zy2Var.e();
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Float.valueOf(((zy2) obj).o);
        }
    }

    public static class c extends iz0 {
        public c() {
            super("tweenOrigin", 0);
        }

        @Override // defpackage.iz0
        public final void b(Object obj, float f) {
            zy2 zy2Var = (zy2) obj;
            zy2Var.p = f;
            zy2Var.q = f;
            zy2Var.e();
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Float.valueOf(((zy2) obj).p);
        }
    }

    public static class d extends iz0 {
        public d() {
            super("opacity", 0);
        }

        @Override // defpackage.iz0
        public final void b(Object obj, float f) {
            zy2 zy2Var = (zy2) obj;
            zy2Var.n = f;
            zy2Var.e();
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Float.valueOf(((zy2) obj).n);
        }
    }

    public static final class e implements Interpolator {
        public final float a = 0.71428573f;
        public final float b = 1.0f / a(1.0f);

        public final float a(float f) {
            return (0.0f * f) + (1.0f - ((float) Math.pow(400.0f, (-f) * this.a)));
        }

        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            return a(f) * this.b;
        }
    }

    public zy2(wy2 wy2Var, Rect rect, float f, float f2, boolean z) {
        super(wy2Var, rect);
        this.k = 0.0f;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 1.0f;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0.0f;
        this.t = new a();
        this.r = z;
        this.g = f;
        this.h = f2;
        if (z) {
            this.m = ((float) (Math.random() * 350.0d * 0.1d)) + 315.0f;
        } else {
            this.m = 0.0f;
        }
    }

    @Override // defpackage.ty2
    public final Animator a(boolean z) {
        if (this.r) {
            return null;
        }
        int iSqrt = (int) ((Math.sqrt((this.e / 1024.0f) * this.f) * 1000.0d) + 0.5d);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, w, 1.0f);
        o8.a(objectAnimatorOfFloat);
        long j = iSqrt;
        objectAnimatorOfFloat.setDuration(j);
        LinearInterpolator linearInterpolator = u;
        objectAnimatorOfFloat.setInterpolator(linearInterpolator);
        objectAnimatorOfFloat.setStartDelay(80L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, x, 1.0f);
        o8.a(objectAnimatorOfFloat2);
        objectAnimatorOfFloat2.setDuration(j);
        objectAnimatorOfFloat2.setInterpolator(linearInterpolator);
        objectAnimatorOfFloat2.setStartDelay(80L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, y, 1.0f);
        o8.a(objectAnimatorOfFloat3);
        objectAnimatorOfFloat3.setDuration(120L);
        objectAnimatorOfFloat3.setInterpolator(linearInterpolator);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat).with(objectAnimatorOfFloat3);
        return animatorSet;
    }

    @Override // defpackage.ty2
    public final void g() {
        i();
    }

    public final void i() {
        float fExactCenterX = this.b.exactCenterX();
        float fExactCenterY = this.b.exactCenterY();
        float f = this.g;
        float f2 = f - fExactCenterX;
        float f3 = this.h;
        float f4 = f3 - fExactCenterY;
        float f5 = this.e;
        if ((f4 * f4) + (f2 * f2) <= f5 * f5) {
            this.i = f;
            this.j = f3;
            return;
        }
        double dAtan2 = Math.atan2(f4, f2);
        double dCos = Math.cos(dAtan2);
        double d2 = f5;
        Double.isNaN(d2);
        this.i = fExactCenterX + ((float) (dCos * d2));
        double dSin = Math.sin(dAtan2);
        Double.isNaN(d2);
        this.j = fExactCenterY + ((float) (dSin * d2));
    }

    public final Animator j() {
        int iSqrt;
        int i;
        int i2;
        if (this.r) {
            this.k = (this.i - this.b.exactCenterX()) * 0.7f;
            this.l = (this.j - this.b.exactCenterY()) * 0.7f;
            this.e = this.m;
            iSqrt = 800;
            i2 = 300;
            i = 400;
        } else {
            float f = this.e;
            float f2 = this.o;
            int i3 = g12.a;
            iSqrt = (int) ((Math.sqrt(((f - (((f - 0.0f) * f2) + 0.0f)) / 4424.0f) * this.f) * 1000.0d) + 0.5d);
            i = (int) (((this.n * 1000.0f) / 3.0f) + 0.5f);
            i2 = iSqrt;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, w, 1.0f);
        o8.a(objectAnimatorOfFloat);
        objectAnimatorOfFloat.setDuration(iSqrt);
        e eVar = v;
        objectAnimatorOfFloat.setInterpolator(eVar);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, x, 1.0f);
        o8.a(objectAnimatorOfFloat2);
        objectAnimatorOfFloat2.setDuration(i2);
        objectAnimatorOfFloat2.setInterpolator(eVar);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, y, 0.0f);
        o8.a(objectAnimatorOfFloat3);
        objectAnimatorOfFloat3.setDuration(i);
        objectAnimatorOfFloat3.setInterpolator(u);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat).with(objectAnimatorOfFloat3);
        animatorSet.addListener(this.t);
        return animatorSet;
    }

    public final boolean k(Canvas canvas, Paint paint) {
        int alpha = paint.getAlpha();
        int i = (int) ((alpha * this.n) + 0.5f);
        float f = this.e;
        float f2 = this.o;
        int i2 = g12.a;
        float fB = ad0.b(f, 0.0f, f2, 0.0f);
        if (i <= 0 || fB <= 0.0f) {
            return false;
        }
        float fExactCenterX = this.i - this.b.exactCenterX();
        float fB2 = ad0.b(this.k, fExactCenterX, this.p, fExactCenterX);
        float fExactCenterY = this.j - this.b.exactCenterY();
        float f3 = ((this.l - fExactCenterY) * this.q) + fExactCenterY;
        paint.setAlpha(i);
        canvas.drawCircle(fB2, f3, fB, paint);
        paint.setAlpha(alpha);
        return true;
    }

    public final void l(Rect rect) {
        int i = (int) this.k;
        int i2 = (int) this.l;
        int i3 = ((int) this.e) + 1;
        rect.set(i - i3, i2 - i3, i + i3, i2 + i3);
    }
}
