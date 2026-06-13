package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class wa3 extends Drawable {
    public final a a = new a();
    public final Paint b;
    public final Rect c;
    public final Matrix d;

    @Nullable
    public ValueAnimator e;
    public float f;

    @Nullable
    public ir.mservices.presentation.shimmer.a g;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            wa3.this.invalidateSelf();
        }
    }

    public wa3() {
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Rect();
        this.d = new Matrix();
        this.f = -1.0f;
        paint.setAntiAlias(true);
    }

    public final boolean a() {
        ValueAnimator valueAnimator = this.e;
        return valueAnimator != null && valueAnimator.isStarted();
    }

    public final void b() {
        ir.mservices.presentation.shimmer.a aVar;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator == null || valueAnimator.isStarted() || (aVar = this.g) == null || !aVar.o || getCallback() == null) {
            return;
        }
        this.e.start();
    }

    public final void c() {
        ir.mservices.presentation.shimmer.a aVar;
        Shader radialGradient;
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth == 0 || iHeight == 0 || (aVar = this.g) == null) {
            return;
        }
        int iRound = aVar.g;
        if (iRound <= 0) {
            iRound = Math.round(aVar.i * iWidth);
        }
        ir.mservices.presentation.shimmer.a aVar2 = this.g;
        int iRound2 = aVar2.h;
        if (iRound2 <= 0) {
            iRound2 = Math.round(aVar2.j * iHeight);
        }
        ir.mservices.presentation.shimmer.a aVar3 = this.g;
        boolean z = true;
        if (aVar3.f != 1) {
            int i = aVar3.c;
            if (i != 1 && i != 3) {
                z = false;
            }
            if (z) {
                iRound = 0;
            }
            if (!z) {
                iRound2 = 0;
            }
            ir.mservices.presentation.shimmer.a aVar4 = this.g;
            radialGradient = new LinearGradient(0.0f, 0.0f, iRound, iRound2, aVar4.b, aVar4.a, Shader.TileMode.CLAMP);
        } else {
            float f = iRound / 2.0f;
            float f2 = iRound2 / 2.0f;
            double dMax = Math.max(iRound, iRound2);
            double dSqrt = Math.sqrt(2.0d);
            Double.isNaN(dMax);
            ir.mservices.presentation.shimmer.a aVar5 = this.g;
            radialGradient = new RadialGradient(f, f2, (float) (dMax / dSqrt), aVar5.b, aVar5.a, Shader.TileMode.CLAMP);
        }
        this.b.setShader(radialGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        float fB;
        float fB2;
        if (this.g == null || this.b.getShader() == null) {
            return;
        }
        float fTan = (float) Math.tan(Math.toRadians(this.g.m));
        float fWidth = (this.c.width() * fTan) + this.c.height();
        float fHeight = (fTan * this.c.height()) + this.c.width();
        float fFloatValue = this.f;
        float f = 0.0f;
        if (fFloatValue < 0.0f) {
            ValueAnimator valueAnimator = this.e;
            fFloatValue = valueAnimator != null ? ((Float) valueAnimator.getAnimatedValue()).floatValue() : 0.0f;
        }
        int i = this.g.c;
        if (i != 1) {
            if (i == 2) {
                fB2 = ad0.b(-fHeight, fHeight, fFloatValue, fHeight);
            } else if (i != 3) {
                float f2 = -fHeight;
                fB2 = ad0.b(fHeight, f2, fFloatValue, f2);
            } else {
                fB = ad0.b(-fWidth, fWidth, fFloatValue, fWidth);
            }
            f = fB2;
            fB = 0.0f;
        } else {
            float f3 = -fWidth;
            fB = ad0.b(fWidth, f3, fFloatValue, f3);
        }
        this.d.reset();
        this.d.setRotate(this.g.m, this.c.width() / 2.0f, this.c.height() / 2.0f);
        this.d.preTranslate(f, fB);
        this.b.getShader().setLocalMatrix(this.d);
        canvas.drawRect(this.c, this.b);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        ir.mservices.presentation.shimmer.a aVar = this.g;
        return (aVar == null || !(aVar.n || aVar.p)) ? -1 : -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.c.set(rect);
        c();
        b();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
    }
}
