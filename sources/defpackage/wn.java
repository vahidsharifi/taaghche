package defpackage;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;

/* JADX INFO: loaded from: classes2.dex */
public final class wn implements ix {
    public Activity a;
    public ValueAnimator b;

    public wn(Activity activity) {
        this.a = activity;
    }

    @Override // defpackage.ix
    public final void a(int i) {
    }

    @Override // defpackage.ix
    public final void b(boolean z) {
        if (z) {
            c(qk3.b().f0(this.a), qk3.b().Q0(this.a));
        } else {
            c(qk3.b().Q0(this.a), qk3.b().f0(this.a));
        }
    }

    public final void c(int i, int i2) {
        ValueAnimator valueAnimator;
        ValueAnimator valueAnimator2 = this.b;
        if (valueAnimator2 != null) {
            if ((valueAnimator2 != null && valueAnimator2.isRunning()) && (valueAnimator = this.b) != null) {
                valueAnimator.cancel();
            }
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
        this.b = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.addUpdateListener(new d6(this, 3));
        }
        ValueAnimator valueAnimator3 = this.b;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }
}
