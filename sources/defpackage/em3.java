package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.animation.AccelerateDecelerateInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public final class em3 extends Drawable {
    public float c;
    public AnimatorSet e;
    public AnimatorSet f;
    public ObjectAnimator g;
    public ObjectAnimator h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public long n;
    public Paint a = new Paint(1);
    public Paint b = new Paint(1);
    public float d = 0.0f;

    public class a extends AnimatorListenerAdapter {
        public boolean a;

        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.a || !em3.this.isVisible()) {
                return;
            }
            em3 em3Var = em3.this;
            int i = em3Var.i + 1;
            em3Var.i = i;
            if (i < em3Var.m) {
                em3Var.e.start();
            }
        }
    }

    public class b extends AnimatorListenerAdapter {
        public boolean a;

        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.a || !em3.this.isVisible()) {
                return;
            }
            em3 em3Var = em3.this;
            if (em3Var.i < em3Var.m) {
                em3Var.f.setStartDelay(0L);
                em3.this.f.start();
            }
        }
    }

    @TargetApi(11)
    public em3(Context context, int i) {
        this.m = 1;
        this.n = 400L;
        this.a.setStyle(Paint.Style.FILL);
        this.b.setStyle(Paint.Style.FILL);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i, g61.e);
        for (int i2 = 0; i2 < typedArrayObtainStyledAttributes.getIndexCount(); i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 1) {
                int color = typedArrayObtainStyledAttributes.getColor(index, 0);
                this.a.setColor(color);
                this.b.setColor(color);
            } else if (index == 4) {
                this.m = typedArrayObtainStyledAttributes.getInt(index, 1);
            } else if (index == 2) {
                int i3 = (int) (typedArrayObtainStyledAttributes.getFloat(index, this.b.getAlpha() / 255.0f) * 255.0f);
                this.b.setAlpha(i3);
                this.a.setAlpha(i3);
            } else if (index == 3) {
                this.n = typedArrayObtainStyledAttributes.getInt(index, 400);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        this.k = this.a.getAlpha();
        this.l = this.b.getAlpha();
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "outerAlpha", 0, this.k);
        double d = this.n;
        Double.isNaN(d);
        Double.isNaN(d);
        objectAnimatorOfInt.setDuration((long) (d * 0.3d));
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(this, "outerAlpha", this.k, 0, 0);
        double d2 = this.n;
        Double.isNaN(d2);
        Double.isNaN(d2);
        objectAnimatorOfInt2.setStartDelay((long) (d2 * 0.55d));
        double d3 = this.n;
        Double.isNaN(d3);
        Double.isNaN(d3);
        objectAnimatorOfInt2.setDuration((long) (d3 * 0.44999999999999996d));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "outerRadius", 0.0f, 1.0f);
        this.g = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(this.n);
        AnimatorSet animatorSet = new AnimatorSet();
        this.e = animatorSet;
        animatorSet.playTogether(objectAnimatorOfInt, this.g, objectAnimatorOfInt2);
        this.e.setInterpolator(new AccelerateDecelerateInterpolator());
        this.e.setDuration(this.n);
        ObjectAnimator objectAnimatorOfInt3 = ObjectAnimator.ofInt(this, "innerAlpha", 0, this.l);
        double d4 = this.n;
        Double.isNaN(d4);
        Double.isNaN(d4);
        objectAnimatorOfInt3.setDuration((long) (d4 * 0.3d));
        ObjectAnimator objectAnimatorOfInt4 = ObjectAnimator.ofInt(this, "innerAlpha", this.l, 0, 0);
        double d5 = this.n;
        Double.isNaN(d5);
        Double.isNaN(d5);
        objectAnimatorOfInt4.setStartDelay((long) (d5 * 0.55d));
        double d6 = this.n;
        Double.isNaN(d6);
        Double.isNaN(d6);
        objectAnimatorOfInt4.setDuration((long) (d6 * 0.44999999999999996d));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "innerRadius", 0.0f, 1.0f);
        this.h = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setDuration(this.n);
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.f = animatorSet2;
        animatorSet2.playTogether(objectAnimatorOfInt3, this.h, objectAnimatorOfInt4);
        this.f.setInterpolator(new AccelerateDecelerateInterpolator());
        AnimatorSet animatorSet3 = this.f;
        double d7 = this.n;
        Double.isNaN(d7);
        Double.isNaN(d7);
        animatorSet3.setStartDelay((long) (d7 * 0.25d));
        this.f.setDuration(this.n);
        this.e.addListener(new a());
        this.f.addListener(new b());
    }

    @TargetApi(11)
    public final void a() {
        this.e.cancel();
        this.f.cancel();
        this.i = 0;
        this.j = false;
        this.d = 0.0f;
        invalidateSelf();
        this.c = 0.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float fWidth = bounds.width() / 2;
        float fHeight = bounds.height() / 2;
        canvas.drawCircle(fWidth, fHeight, this.c, this.a);
        canvas.drawCircle(fWidth, fHeight, this.d, this.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return 96;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return 96;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @TargetApi(11)
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float fMin = Math.min(rect.width(), rect.height()) / 2;
        this.c = fMin;
        this.g.setFloatValues(0.0f, fMin);
        this.h.setFloatValues(0.0f, this.c);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean z3 = isVisible() != z;
        if (!z) {
            a();
        } else if (z2 || !this.j) {
            a();
            this.i = 0;
            this.j = true;
            this.e.start();
            AnimatorSet animatorSet = this.f;
            double d = this.n;
            Double.isNaN(d);
            Double.isNaN(d);
            Double.isNaN(d);
            animatorSet.setStartDelay((long) (d * 0.25d));
            this.f.start();
        }
        return z3;
    }
}
