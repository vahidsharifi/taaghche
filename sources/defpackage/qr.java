package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.constraintlayout.motion.widget.Key;

/* JADX INFO: loaded from: classes2.dex */
public final class qr {
    public float a;
    public ObjectAnimator b;
    public ObjectAnimator c;
    public ValueAnimator d;

    public interface a {
    }

    public qr(View view, ha0 ha0Var, ha0 ha0Var2, a aVar) {
        this.a = 0.0f;
        if (ha0Var == null || ha0Var2 == null) {
            return;
        }
        int i = ha0Var2.c;
        int i2 = ha0Var.c;
        float f = i / i2;
        this.a = 1.04f * f;
        int i3 = ((i2 / 2) + ha0Var.a) - ((i / 2) + ha0Var2.a);
        int i4 = ((ha0Var.d / 2) + ha0Var.b) - ((ha0Var2.d / 2) + ha0Var2.b);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, Key.TRANSLATION_X, -i3);
        this.b = objectAnimatorOfFloat;
        long j = 200;
        objectAnimatorOfFloat.setDuration(j);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, Key.TRANSLATION_Y, -i4);
        this.c = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setDuration(j);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, this.a);
        this.d = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new or(view));
        this.d.addListener(new pr(this, aVar, f, view, 200));
        this.d.setDuration(j);
    }
}
