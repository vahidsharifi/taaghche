package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import androidx.vectordrawable.graphics.drawable.AnimationUtilsCompat;
import ir.mservices.mybook.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class et1 extends th1<ObjectAnimator> {
    public static final int[] l = {533, 567, 850, 750};
    public static final int[] m = {1267, 1000, 333, 0};
    public static final Property<et1, Float> n = new a();
    public ObjectAnimator d;
    public final Interpolator[] e;
    public final ht1 f;
    public int g;
    public boolean h;
    public float i;
    public boolean j;
    public Animatable2Compat.AnimationCallback k;

    public static class a extends Property<et1, Float> {
        public a() {
            super(Float.class, "animationFraction");
        }

        @Override // android.util.Property
        public final Float get(et1 et1Var) {
            return Float.valueOf(et1Var.i);
        }

        @Override // android.util.Property
        public final void set(et1 et1Var, Float f) {
            et1 et1Var2 = et1Var;
            float fFloatValue = f.floatValue();
            et1Var2.i = fFloatValue;
            int i = (int) (fFloatValue * 1800.0f);
            for (int i2 = 0; i2 < 4; i2++) {
                et1Var2.b[i2] = Math.max(0.0f, Math.min(1.0f, et1Var2.e[i2].getInterpolation((i - et1.m[i2]) / et1.l[i2])));
            }
            if (et1Var2.h) {
                Arrays.fill(et1Var2.c, et.a(et1Var2.f.c[et1Var2.g], et1Var2.a.j));
                et1Var2.h = false;
            }
            et1Var2.a.invalidateSelf();
        }
    }

    public et1(@NonNull Context context, @NonNull ht1 ht1Var) {
        super(2);
        this.g = 0;
        this.k = null;
        this.f = ht1Var;
        this.e = new Interpolator[]{AnimationUtilsCompat.loadInterpolator(context, R.animator.linear_indeterminate_line1_head_interpolator), AnimationUtilsCompat.loadInterpolator(context, R.animator.linear_indeterminate_line1_tail_interpolator), AnimationUtilsCompat.loadInterpolator(context, R.animator.linear_indeterminate_line2_head_interpolator), AnimationUtilsCompat.loadInterpolator(context, R.animator.linear_indeterminate_line2_tail_interpolator)};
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
        if (!this.a.isVisible()) {
            ObjectAnimator objectAnimator = this.d;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                return;
            }
            return;
        }
        this.j = true;
        ObjectAnimator objectAnimator2 = this.d;
        if (objectAnimator2 != null) {
            objectAnimator2.setRepeatCount(0);
        }
    }

    @Override // defpackage.th1
    public final void e() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, n, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new dt1(this));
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
        this.g = 0;
        int iA = et.a(this.f.c[0], this.a.j);
        int[] iArr = this.c;
        iArr[0] = iA;
        iArr[1] = iA;
    }
}
