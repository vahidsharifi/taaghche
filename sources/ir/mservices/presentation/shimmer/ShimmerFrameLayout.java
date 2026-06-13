package ir.mservices.presentation.shimmer;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.fm1;
import defpackage.wa3;
import ir.mservices.presentation.shimmer.a;

/* JADX INFO: loaded from: classes3.dex */
public class ShimmerFrameLayout extends FrameLayout {
    public final Paint a;
    public final wa3 b;
    public boolean c;
    public boolean d;

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Paint();
        this.b = new wa3();
        this.c = true;
        this.d = false;
        b(context, attributeSet);
    }

    public final void a() {
        e();
        this.c = false;
        invalidate();
    }

    public final void b(Context context, @Nullable AttributeSet attributeSet) {
        setWillNotDraw(false);
        this.b.setCallback(this);
        if (attributeSet == null) {
            c(new a.C0151a().a());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fm1.o, 0, 0);
        try {
            c(((typedArrayObtainStyledAttributes.hasValue(4) && typedArrayObtainStyledAttributes.getBoolean(4, false)) ? new a.c() : new a.C0151a()).b(typedArrayObtainStyledAttributes).a());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final ShimmerFrameLayout c(@Nullable a aVar) {
        boolean zIsStarted;
        wa3 wa3Var = this.b;
        wa3Var.g = aVar;
        if (aVar != null) {
            wa3Var.b.setXfermode(new PorterDuffXfermode(wa3Var.g.p ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        }
        wa3Var.c();
        if (wa3Var.g != null) {
            ValueAnimator valueAnimator = wa3Var.e;
            if (valueAnimator != null) {
                zIsStarted = valueAnimator.isStarted();
                wa3Var.e.cancel();
                wa3Var.e.removeAllUpdateListeners();
            } else {
                zIsStarted = false;
            }
            a aVar2 = wa3Var.g;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (aVar2.t / aVar2.s) + 1.0f);
            wa3Var.e = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            wa3Var.e.setRepeatMode(wa3Var.g.r);
            wa3Var.e.setStartDelay(wa3Var.g.u);
            wa3Var.e.setRepeatCount(wa3Var.g.q);
            ValueAnimator valueAnimator2 = wa3Var.e;
            a aVar3 = wa3Var.g;
            valueAnimator2.setDuration(aVar3.s + aVar3.t);
            wa3Var.e.addUpdateListener(wa3Var.a);
            if (zIsStarted) {
                wa3Var.e.start();
            }
        }
        wa3Var.invalidateSelf();
        if (aVar == null || !aVar.n) {
            setLayerType(0, null);
        } else {
            setLayerType(2, this.a);
        }
        return this;
    }

    public final void d() {
        this.c = true;
        wa3 wa3Var = this.b;
        if (wa3Var.e != null && !wa3Var.a() && wa3Var.getCallback() != null) {
            wa3Var.e.start();
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.c) {
            this.b.draw(canvas);
        }
    }

    public final void e() {
        this.d = false;
        wa3 wa3Var = this.b;
        if (wa3Var.e == null || !wa3Var.a()) {
            return;
        }
        wa3Var.e.cancel();
    }

    @Nullable
    public a getShimmer() {
        return this.b.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.b.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        wa3 wa3Var = this.b;
        if (wa3Var == null) {
            return;
        }
        if (i != 0) {
            if (wa3Var.a()) {
                e();
                this.d = true;
                return;
            }
            return;
        }
        if (this.d) {
            wa3Var.b();
            this.d = false;
        }
    }

    public void setStaticAnimationProgress(float f) {
        wa3 wa3Var = this.b;
        if (Float.compare(f, wa3Var.f) != 0) {
            if (f >= 0.0f || wa3Var.f >= 0.0f) {
                wa3Var.f = Math.min(f, 1.0f);
                wa3Var.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.b;
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new Paint();
        this.b = new wa3();
        this.c = true;
        this.d = false;
        b(context, attributeSet);
    }
}
