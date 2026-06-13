package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class sy2 extends ty2 {
    public static final LinearInterpolator h = new LinearInterpolator();
    public static final a i = new a();
    public float g;

    public static class a extends b {
        @Override // defpackage.iz0
        public final void b(Object obj, float f) {
            sy2 sy2Var = (sy2) obj;
            sy2Var.g = f;
            sy2Var.e();
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Float.valueOf(((sy2) obj).g);
        }
    }

    public static abstract class b extends iz0 {
        public b() {
            super("opacity", 0);
        }
    }

    public sy2(wy2 wy2Var, Rect rect) {
        super(wy2Var, rect);
        this.g = 0.0f;
    }

    @Override // defpackage.ty2
    public final Animator a(boolean z) {
        int i2 = (int) ((1.0f - this.g) * (z ? 120 : 600));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, i, 1.0f);
        o8.a(objectAnimatorOfFloat);
        objectAnimatorOfFloat.setDuration(i2);
        objectAnimatorOfFloat.setInterpolator(h);
        return objectAnimatorOfFloat;
    }

    public final Animator i() {
        AnimatorSet animatorSet = new AnimatorSet();
        a aVar = i;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, aVar, 0.0f);
        LinearInterpolator linearInterpolator = h;
        objectAnimatorOfFloat.setInterpolator(linearInterpolator);
        objectAnimatorOfFloat.setDuration(480L);
        o8.a(objectAnimatorOfFloat);
        AnimatorSet.Builder builderPlay = animatorSet.play(objectAnimatorOfFloat);
        int i2 = (int) ((1.0f - this.g) * 120.0f);
        if (i2 > 0) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, aVar, 1.0f);
            objectAnimatorOfFloat2.setInterpolator(linearInterpolator);
            objectAnimatorOfFloat2.setDuration(i2);
            o8.a(objectAnimatorOfFloat2);
            builderPlay.after(objectAnimatorOfFloat2);
        }
        return animatorSet;
    }

    public final boolean j(Canvas canvas, Paint paint) {
        int alpha = paint.getAlpha();
        int i2 = (int) ((alpha * this.g) + 0.5f);
        if (i2 <= 0) {
            return false;
        }
        paint.setAlpha(i2);
        canvas.drawCircle(0.0f, 0.0f, this.e, paint);
        paint.setAlpha(alpha);
        return true;
    }

    public final boolean k() {
        return this.g > 0.0f;
    }
}
