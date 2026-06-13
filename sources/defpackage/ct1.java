package defpackage;

import android.animation.ObjectAnimator;
import android.util.Property;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class ct1 extends th1<ObjectAnimator> {
    public static final Property<ct1, Float> j = new a();
    public ObjectAnimator d;
    public FastOutSlowInInterpolator e;
    public final ht1 f;
    public int g;
    public boolean h;
    public float i;

    public static class a extends Property<ct1, Float> {
        public a() {
            super(Float.class, "animationFraction");
        }

        @Override // android.util.Property
        public final Float get(ct1 ct1Var) {
            return Float.valueOf(ct1Var.i);
        }

        @Override // android.util.Property
        public final void set(ct1 ct1Var, Float f) {
            ct1 ct1Var2 = ct1Var;
            ct1Var2.i = f.floatValue();
            float[] fArr = ct1Var2.b;
            fArr[0] = 0.0f;
            float f2 = (((int) (r8 * 333.0f)) - 0) / 667;
            float interpolation = ct1Var2.e.getInterpolation(f2);
            fArr[2] = interpolation;
            fArr[1] = interpolation;
            float[] fArr2 = ct1Var2.b;
            float interpolation2 = ct1Var2.e.getInterpolation(f2 + 0.49925038f);
            fArr2[4] = interpolation2;
            fArr2[3] = interpolation2;
            float[] fArr3 = ct1Var2.b;
            fArr3[5] = 1.0f;
            if (ct1Var2.h && fArr3[3] < 1.0f) {
                int[] iArr = ct1Var2.c;
                iArr[2] = iArr[1];
                iArr[1] = iArr[0];
                iArr[0] = et.a(ct1Var2.f.c[ct1Var2.g], ct1Var2.a.j);
                ct1Var2.h = false;
            }
            ct1Var2.a.invalidateSelf();
        }
    }

    public ct1(@NonNull ht1 ht1Var) {
        super(3);
        this.g = 1;
        this.f = ht1Var;
        this.e = new FastOutSlowInInterpolator();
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
    public final void c(@Nullable Animatable2Compat.AnimationCallback animationCallback) {
    }

    @Override // defpackage.th1
    public final void d() {
    }

    @Override // defpackage.th1
    public final void e() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, j, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new bt1(this));
        }
        g();
        this.d.start();
    }

    @Override // defpackage.th1
    public final void f() {
    }

    @VisibleForTesting
    public final void g() {
        this.h = true;
        this.g = 1;
        Arrays.fill(this.c, et.a(this.f.c[0], this.a.j));
    }
}
