package defpackage;

import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;

/* JADX INFO: loaded from: classes2.dex */
public final class l30 extends th1<ObjectAnimator> {
    public static final int[] l = {0, 1350, 2700, 4050};
    public static final int[] m = {667, 2017, 3367, 4717};
    public static final int[] n = {1000, 2350, 3700, 5050};
    public static final Property<l30, Float> o = new a();
    public static final Property<l30, Float> p = new b();
    public ObjectAnimator d;
    public ObjectAnimator e;
    public final FastOutSlowInInterpolator f;
    public final o30 g;
    public int h;
    public float i;
    public float j;
    public Animatable2Compat.AnimationCallback k;

    public static class a extends Property<l30, Float> {
        public a() {
            super(Float.class, "animationFraction");
        }

        @Override // android.util.Property
        public final Float get(l30 l30Var) {
            return Float.valueOf(l30Var.i);
        }

        @Override // android.util.Property
        public final void set(l30 l30Var, Float f) {
            l30 l30Var2 = l30Var;
            float fFloatValue = f.floatValue();
            l30Var2.i = fFloatValue;
            int i = (int) (5400.0f * fFloatValue);
            float[] fArr = l30Var2.b;
            float f2 = fFloatValue * 1520.0f;
            fArr[0] = (-20.0f) + f2;
            fArr[1] = f2;
            for (int i2 = 0; i2 < 4; i2++) {
                float f3 = 667;
                float[] fArr2 = l30Var2.b;
                fArr2[1] = (l30Var2.f.getInterpolation((i - l30.l[i2]) / f3) * 250.0f) + fArr2[1];
                float f4 = (i - l30.m[i2]) / f3;
                float[] fArr3 = l30Var2.b;
                fArr3[0] = (l30Var2.f.getInterpolation(f4) * 250.0f) + fArr3[0];
            }
            float[] fArr4 = l30Var2.b;
            fArr4[0] = ((fArr4[1] - fArr4[0]) * l30Var2.j) + fArr4[0];
            fArr4[0] = fArr4[0] / 360.0f;
            fArr4[1] = fArr4[1] / 360.0f;
            int i3 = 0;
            while (true) {
                if (i3 >= 4) {
                    break;
                }
                float f5 = (i - l30.n[i3]) / 333;
                if (f5 >= 0.0f && f5 <= 1.0f) {
                    int i4 = i3 + l30Var2.h;
                    int[] iArr = l30Var2.g.c;
                    int length = i4 % iArr.length;
                    int length2 = (length + 1) % iArr.length;
                    l30Var2.c[0] = cd.a.evaluate(l30Var2.f.getInterpolation(f5), Integer.valueOf(et.a(iArr[length], l30Var2.a.j)), Integer.valueOf(et.a(l30Var2.g.c[length2], l30Var2.a.j))).intValue();
                    break;
                }
                i3++;
            }
            l30Var2.a.invalidateSelf();
        }
    }

    public static class b extends Property<l30, Float> {
        public b() {
            super(Float.class, "completeEndFraction");
        }

        @Override // android.util.Property
        public final Float get(l30 l30Var) {
            return Float.valueOf(l30Var.j);
        }

        @Override // android.util.Property
        public final void set(l30 l30Var, Float f) {
            l30Var.j = f.floatValue();
        }
    }

    public l30(@NonNull o30 o30Var) {
        super(1);
        this.h = 0;
        this.k = null;
        this.g = o30Var;
        this.f = new FastOutSlowInInterpolator();
    }

    @Override // defpackage.th1
    public final void a() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // defpackage.th1
    public final void b() {
        g();
    }

    @Override // defpackage.th1
    public final void c(@NonNull Animatable2Compat.AnimationCallback animationCallback) {
        this.k = animationCallback;
    }

    @Override // defpackage.th1
    public final void d() {
        if (this.e.isRunning()) {
            return;
        }
        if (this.a.isVisible()) {
            this.e.start();
        } else {
            a();
        }
    }

    @Override // defpackage.th1
    public final void e() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, o, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new j30(this));
        }
        if (this.e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, p, 0.0f, 1.0f);
            this.e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.e.setInterpolator(this.f);
            this.e.addListener(new k30(this));
        }
        g();
        this.d.start();
    }

    @Override // defpackage.th1
    public final void f() {
        this.k = null;
    }

    @VisibleForTesting
    public final void g() {
        this.h = 0;
        this.c[0] = et.a(this.g.c[0], this.a.j);
        this.j = 0.0f;
    }
}
