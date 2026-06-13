package ir.mservices.presentation.components.progress;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import defpackage.ad0;
import defpackage.fm1;
import defpackage.jq3;
import defpackage.kb;
import defpackage.oy1;
import defpackage.rs;
import defpackage.y31;
import ir.mservices.mybook.R;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class CircularProgressBar extends View {
    public y31<? super Float, jq3> A;
    public y31<? super Boolean, jq3> B;
    public float C;
    public b D;
    public float E;
    public final oy1 F;
    public ValueAnimator a;
    public Handler b;
    public RectF c;
    public Paint d;
    public Paint e;
    public float f;
    public float g;
    public float h;
    public float i;
    public int j;
    public Integer k;
    public Integer l;
    public a m;
    public int n;
    public Integer o;
    public Integer p;
    public a q;
    public boolean r;
    public float s;
    public b y;
    public boolean z;

    public enum a {
        LEFT_TO_RIGHT(1),
        RIGHT_TO_LEFT(2),
        TOP_TO_BOTTOM(3),
        BOTTOM_TO_END(4);

        public final int a;

        a(int i) {
            this.a = i;
        }
    }

    public enum b {
        TO_RIGHT(1),
        TO_LEFT(2);

        public final int a;

        b(int i) {
            this.a = i;
        }
    }

    public CircularProgressBar(Context context, AttributeSet attributeSet) {
        kb.f(context, "context");
        new LinkedHashMap();
        super(context, attributeSet);
        this.c = new RectF();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        this.d = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        this.e = paint2;
        this.g = 100.0f;
        this.h = getResources().getDimension(R.dimen.default_stroke_width);
        this.i = getResources().getDimension(R.dimen.default_background_stroke_width);
        this.j = ViewCompat.MEASURED_STATE_MASK;
        a aVar = a.LEFT_TO_RIGHT;
        this.m = aVar;
        this.n = -7829368;
        this.q = aVar;
        this.s = 270.0f;
        b bVar = b.TO_RIGHT;
        this.y = bVar;
        this.D = bVar;
        this.E = 270.0f;
        this.F = new oy1(this, 3);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, fm1.f, 0, 0);
        kb.e(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…ircularProgressBar, 0, 0)");
        setProgress(typedArrayObtainStyledAttributes.getFloat(6, this.f));
        setProgressMax(typedArrayObtainStyledAttributes.getFloat(8, this.g));
        setProgressBarWidth(typedArrayObtainStyledAttributes.getDimension(13, this.h) / Resources.getSystem().getDisplayMetrics().density);
        setBackgroundProgressBarWidth(typedArrayObtainStyledAttributes.getDimension(4, this.i) / Resources.getSystem().getDisplayMetrics().density);
        setProgressBarColor(typedArrayObtainStyledAttributes.getInt(9, this.j));
        int color = typedArrayObtainStyledAttributes.getColor(12, 0);
        if (color != 0) {
            setProgressBarColorStart(Integer.valueOf(color));
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(11, 0);
        if (color2 != 0) {
            setProgressBarColorEnd(Integer.valueOf(color2));
        }
        setProgressBarColorDirection(h(typedArrayObtainStyledAttributes.getInteger(10, this.m.a)));
        setBackgroundProgressBarColor(typedArrayObtainStyledAttributes.getInt(0, this.n));
        int color3 = typedArrayObtainStyledAttributes.getColor(3, 0);
        if (color3 != 0) {
            setBackgroundProgressBarColorStart(Integer.valueOf(color3));
        }
        int color4 = typedArrayObtainStyledAttributes.getColor(2, 0);
        if (color4 != 0) {
            setBackgroundProgressBarColorEnd(Integer.valueOf(color4));
        }
        setBackgroundProgressBarColorDirection(h(typedArrayObtainStyledAttributes.getInteger(1, this.q.a)));
        int integer = typedArrayObtainStyledAttributes.getInteger(7, this.y.a);
        if (integer != 1) {
            if (integer != 2) {
                throw new IllegalArgumentException(ad0.d("This value is not supported for ProgressDirection: ", integer));
            }
            bVar = b.TO_LEFT;
        }
        setProgressDirection(bVar);
        setRoundBorder(typedArrayObtainStyledAttributes.getBoolean(14, this.r));
        setStartAngle(typedArrayObtainStyledAttributes.getFloat(15, 0.0f));
        setIndeterminateMode(typedArrayObtainStyledAttributes.getBoolean(5, this.z));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void a(CircularProgressBar circularProgressBar) {
        kb.f(circularProgressBar, "this$0");
        if (circularProgressBar.z) {
            Handler handler = circularProgressBar.b;
            if (handler != null) {
                handler.postDelayed(circularProgressBar.F, 1500L);
            }
            circularProgressBar.setProgressDirectionIndeterminateMode(circularProgressBar.d(circularProgressBar.D) ? b.TO_LEFT : b.TO_RIGHT);
            if (circularProgressBar.d(circularProgressBar.D)) {
                g(circularProgressBar, 0.0f, 1500L, 12);
            } else {
                g(circularProgressBar, circularProgressBar.g, 1500L, 12);
            }
        }
    }

    public static void b(CircularProgressBar circularProgressBar, ValueAnimator valueAnimator) {
        kb.f(circularProgressBar, "this$0");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Float f = animatedValue instanceof Float ? (Float) animatedValue : null;
        if (f != null) {
            float fFloatValue = f.floatValue();
            if (circularProgressBar.z) {
                circularProgressBar.setProgressIndeterminateMode(fFloatValue);
            } else {
                circularProgressBar.setProgress(fFloatValue);
            }
            if (circularProgressBar.z) {
                float f2 = (fFloatValue * 360) / 100;
                if (!circularProgressBar.d(circularProgressBar.D)) {
                    f2 = -f2;
                }
                circularProgressBar.setStartAngleIndeterminateMode(f2 + 270.0f);
            }
        }
    }

    public static void g(CircularProgressBar circularProgressBar, float f, Long l, int i) {
        if ((i & 2) != 0) {
            l = null;
        }
        ValueAnimator valueAnimator = circularProgressBar.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float[] fArr = new float[2];
        fArr[0] = circularProgressBar.z ? circularProgressBar.C : circularProgressBar.f;
        fArr[1] = f;
        circularProgressBar.a = ValueAnimator.ofFloat(fArr);
        if (l != null) {
            long jLongValue = l.longValue();
            ValueAnimator valueAnimator2 = circularProgressBar.a;
            if (valueAnimator2 != null) {
                valueAnimator2.setDuration(jLongValue);
            }
        }
        ValueAnimator valueAnimator3 = circularProgressBar.a;
        if (valueAnimator3 != null) {
            valueAnimator3.addUpdateListener(new rs(circularProgressBar, 5));
        }
        ValueAnimator valueAnimator4 = circularProgressBar.a;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    private final void setProgressDirectionIndeterminateMode(b bVar) {
        this.D = bVar;
        invalidate();
    }

    private final void setProgressIndeterminateMode(float f) {
        this.C = f;
        invalidate();
    }

    private final void setStartAngleIndeterminateMode(float f) {
        this.E = f;
        invalidate();
    }

    public final LinearGradient c(int i, int i2, a aVar) {
        float width;
        float width2;
        float height;
        float height2;
        int iOrdinal = aVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                width2 = getWidth();
            } else {
                if (iOrdinal == 2) {
                    height2 = getHeight();
                    width2 = 0.0f;
                    height = 0.0f;
                    width = 0.0f;
                    return new LinearGradient(width2, height, width, height2, i, i2, Shader.TileMode.CLAMP);
                }
                if (iOrdinal != 3) {
                    width2 = 0.0f;
                } else {
                    height = getHeight();
                    width2 = 0.0f;
                    width = 0.0f;
                }
            }
            height = 0.0f;
            width = 0.0f;
        } else {
            width = getWidth();
            width2 = 0.0f;
            height = 0.0f;
        }
        height2 = 0.0f;
        return new LinearGradient(width2, height, width, height2, i, i2, Shader.TileMode.CLAMP);
    }

    public final boolean d(b bVar) {
        return bVar == b.TO_RIGHT;
    }

    public final void e() {
        Paint paint = this.d;
        Integer num = this.o;
        int iIntValue = num != null ? num.intValue() : this.n;
        Integer num2 = this.p;
        paint.setShader(c(iIntValue, num2 != null ? num2.intValue() : this.n, this.q));
    }

    public final void f() {
        Paint paint = this.e;
        Integer num = this.k;
        int iIntValue = num != null ? num.intValue() : this.j;
        Integer num2 = this.l;
        paint.setShader(c(iIntValue, num2 != null ? num2.intValue() : this.j, this.m));
    }

    public final int getBackgroundProgressBarColor() {
        return this.n;
    }

    public final a getBackgroundProgressBarColorDirection() {
        return this.q;
    }

    public final Integer getBackgroundProgressBarColorEnd() {
        return this.p;
    }

    public final Integer getBackgroundProgressBarColorStart() {
        return this.o;
    }

    public final float getBackgroundProgressBarWidth() {
        return this.i;
    }

    public final boolean getIndeterminateMode() {
        return this.z;
    }

    public final y31<Boolean, jq3> getOnIndeterminateModeChangeListener() {
        return this.B;
    }

    public final y31<Float, jq3> getOnProgressChangeListener() {
        return this.A;
    }

    public final float getProgress() {
        return this.f;
    }

    public final int getProgressBarColor() {
        return this.j;
    }

    public final a getProgressBarColorDirection() {
        return this.m;
    }

    public final Integer getProgressBarColorEnd() {
        return this.l;
    }

    public final Integer getProgressBarColorStart() {
        return this.k;
    }

    public final float getProgressBarWidth() {
        return this.h;
    }

    public final b getProgressDirection() {
        return this.y;
    }

    public final float getProgressMax() {
        return this.g;
    }

    public final boolean getRoundBorder() {
        return this.r;
    }

    public final float getStartAngle() {
        return this.s;
    }

    public final a h(int i) {
        if (i == 1) {
            return a.LEFT_TO_RIGHT;
        }
        if (i == 2) {
            return a.RIGHT_TO_LEFT;
        }
        if (i == 3) {
            return a.TOP_TO_BOTTOM;
        }
        if (i == 4) {
            return a.BOTTOM_TO_END;
        }
        throw new IllegalArgumentException(ad0.d("This value is not supported for GradientDirection: ", i));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.F);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        kb.f(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawOval(this.c, this.d);
        boolean z = this.z;
        canvas.drawArc(this.c, this.z ? this.E : this.s, ((((z && d(this.D)) || (!this.z && d(this.y))) ? 360 : -360) * (((z ? this.C : this.f) * 100.0f) / this.g)) / 100, false, this.e);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int iMin = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), i), View.getDefaultSize(getSuggestedMinimumHeight(), i2));
        setMeasuredDimension(iMin, iMin);
        float f = this.h;
        float f2 = this.i;
        if (f <= f2) {
            f = f2;
        }
        float f3 = f / 2;
        float f4 = 0 + f3;
        float f5 = iMin - f3;
        this.c.set(f4, f4, f5, f5);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        f();
        e();
        invalidate();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        setBackgroundProgressBarColor(i);
    }

    public final void setBackgroundProgressBarColor(int i) {
        this.n = i;
        e();
        invalidate();
    }

    public final void setBackgroundProgressBarColorDirection(a aVar) {
        kb.f(aVar, "value");
        this.q = aVar;
        e();
        invalidate();
    }

    public final void setBackgroundProgressBarColorEnd(Integer num) {
        this.p = num;
        e();
        invalidate();
    }

    public final void setBackgroundProgressBarColorStart(Integer num) {
        this.o = num;
        e();
        invalidate();
    }

    public final void setBackgroundProgressBarWidth(float f) {
        float f2 = f * Resources.getSystem().getDisplayMetrics().density;
        this.i = f2;
        this.d.setStrokeWidth(f2);
        requestLayout();
        invalidate();
    }

    public final void setIndeterminateMode(boolean z) {
        this.z = z;
        y31<? super Boolean, jq3> y31Var = this.B;
        if (y31Var != null) {
            y31Var.invoke(Boolean.valueOf(z));
        }
        setProgressIndeterminateMode(0.0f);
        setProgressDirectionIndeterminateMode(b.TO_RIGHT);
        setStartAngleIndeterminateMode(270.0f);
        Handler handler = this.b;
        if (handler != null) {
            handler.removeCallbacks(this.F);
        }
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Handler handler2 = new Handler();
        this.b = handler2;
        if (this.z) {
            handler2.post(this.F);
        }
    }

    public final void setOnIndeterminateModeChangeListener(y31<? super Boolean, jq3> y31Var) {
        this.B = y31Var;
    }

    public final void setOnProgressChangeListener(y31<? super Float, jq3> y31Var) {
        this.A = y31Var;
    }

    public final void setProgress(float f) {
        float f2 = this.f;
        float f3 = this.g;
        if (f2 > f3) {
            f = f3;
        }
        this.f = f;
        y31<? super Float, jq3> y31Var = this.A;
        if (y31Var != null) {
            y31Var.invoke(Float.valueOf(f));
        }
        invalidate();
    }

    public final void setProgressBarColor(int i) {
        this.j = i;
        f();
        invalidate();
    }

    public final void setProgressBarColorDirection(a aVar) {
        kb.f(aVar, "value");
        this.m = aVar;
        f();
        invalidate();
    }

    public final void setProgressBarColorEnd(Integer num) {
        this.l = num;
        f();
        invalidate();
    }

    public final void setProgressBarColorStart(Integer num) {
        this.k = num;
        f();
        invalidate();
    }

    public final void setProgressBarWidth(float f) {
        float f2 = f * Resources.getSystem().getDisplayMetrics().density;
        this.h = f2;
        this.e.setStrokeWidth(f2);
        requestLayout();
        invalidate();
    }

    public final void setProgressDirection(b bVar) {
        kb.f(bVar, "value");
        this.y = bVar;
        invalidate();
    }

    public final void setProgressMax(float f) {
        if (this.g < 0.0f) {
            f = 100.0f;
        }
        this.g = f;
        invalidate();
    }

    public final void setProgressWithAnimation(float f) {
        g(this, f, null, 14);
    }

    public final void setRoundBorder(boolean z) {
        this.r = z;
        this.e.setStrokeCap(z ? Paint.Cap.ROUND : Paint.Cap.BUTT);
        invalidate();
    }

    public final void setStartAngle(float f) {
        float f2 = f + 270.0f;
        while (f2 > 360.0f) {
            f2 -= 360;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 360.0f) {
            f2 = 360.0f;
        }
        this.s = f2;
        invalidate();
    }
}
