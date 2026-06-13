package defpackage;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class no2 extends ut3 {
    public static float n0;
    public static float o0;
    public static float p0;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public float V;
    public int W;
    public boolean a0;
    public int b0;
    public boolean c0;
    public String d0;
    public s53 e0;
    public d f0;
    public int g0;
    public Paint h0;
    public int i0;
    public e j0;
    public DecelerateInterpolator k0;
    public ValueAnimator l0;
    public ValueAnimator m0;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            no2.this.l0 = null;
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            no2.this.l0 = null;
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            no2.this.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            no2.this.postInvalidate();
        }
    }

    public interface d {
        void a();
    }

    public enum e {
        /* JADX INFO: Fake field, exist only in values array */
        Continuous,
        Discrete
    }

    public no2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        this.P = 0.3f;
        this.Q = 0.7f;
        this.R = 0.0f;
        this.S = 1.0f;
        this.T = 1.0f;
        this.W = 1;
        this.a0 = true;
        this.b0 = 0;
        this.g0 = -1;
        this.h0 = new Paint(3);
        this.k0 = new DecelerateInterpolator();
        k(attributeSet, R.attr.seekBarStyle);
    }

    @Override // defpackage.ut3, android.view.View
    public final void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        float f = this.P;
        float f2 = this.R;
        float f3 = this.S - f2;
        float f4 = (this.Q - f2) / f3;
        int width = (int) ((((f - f2) / f3) * ((getWidth() - getPaddingLeft()) - getPaddingRight())) + getPaddingLeft());
        int height = getHeight() / 2;
        int width2 = (int) ((f4 * ((getWidth() - getPaddingLeft()) - getPaddingRight())) + getPaddingLeft());
        this.h0.setStrokeWidth(p0);
        this.h0.setColor(this.i0);
        float paddingLeft = getPaddingLeft();
        float f5 = this.U;
        float f6 = width;
        if (paddingLeft + f5 < f6 - f5) {
            float f7 = height;
            canvas.drawLine(getPaddingLeft(), f7, f6 - this.U, f7, this.h0);
        }
        float f8 = width2;
        float f9 = this.V + f8;
        float width3 = getWidth() - getPaddingLeft();
        float f10 = this.V;
        if (f9 < width3 - f10) {
            float f11 = height;
            canvas.drawLine(f8 + f10, f11, getWidth() - getPaddingLeft(), f11, this.h0);
        }
        if (!isInEditMode()) {
            Paint paint = this.h0;
            ColorStateList colorStateList = this.p;
            paint.setColor(colorStateList != null ? colorStateList.getColorForState(getDrawableState(), this.p.getDefaultColor()) : -1);
        }
        float f12 = this.V;
        float f13 = f6 + f12;
        float f14 = this.U;
        if (f13 < f8 - f14) {
            float f15 = height;
            canvas.drawLine(f6 + f14, f15, f8 - f12, f15, this.h0);
        }
        if (this.j0 == e.Discrete && this.a0) {
            this.h0.setColor(this.b0);
            float f16 = (this.S - this.R) / this.T;
            int i = 0;
            while (true) {
                float f17 = i;
                if (f17 >= f16) {
                    break;
                }
                canvas.drawCircle(((f17 / f16) * ((getWidth() - getPaddingLeft()) - getPaddingRight())) + getPaddingLeft(), getHeight() / 2, p0 / 2.0f, this.h0);
                i += this.W;
            }
            canvas.drawCircle(getWidth() - getPaddingRight(), getHeight() / 2, p0 / 2.0f, this.h0);
        }
        if (!isInEditMode()) {
            Paint paint2 = this.h0;
            ColorStateList colorStateList2 = this.p;
            paint2.setColor(colorStateList2 != null ? colorStateList2.getColorForState(getDrawableState(), this.p.getDefaultColor()) : -1);
        }
        float f18 = height;
        canvas.drawCircle(f6, f18, this.U, this.h0);
        canvas.drawCircle(f8, f18, this.V, this.h0);
        uy2 uy2Var = this.d;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.d.draw(canvas);
    }

    public String getLabelFormat() {
        return this.d0;
    }

    public float getMax() {
        return this.S;
    }

    public float getMin() {
        return this.R;
    }

    public boolean getShowLabel() {
        return this.c0;
    }

    public float getStepSize() {
        return this.T;
    }

    public e getStyle() {
        return this.j0;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max((int) Math.ceil(o0 * 2.0f), super.getSuggestedMinimumHeight());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max((int) Math.ceil(o0 * 2.0f), super.getSuggestedMinimumWidth());
    }

    public int getTickColor() {
        return this.b0;
    }

    public int getTickStep() {
        return this.W;
    }

    public float getValue() {
        return this.j0 == e.Discrete ? l(this.P) : this.P;
    }

    public float getValue2() {
        return this.j0 == e.Discrete ? l(this.Q) : this.Q;
    }

    public final void k(AttributeSet attributeSet, int i) {
        if (isInEditMode()) {
            return;
        }
        this.i0 = hv.g(getContext(), ir.mservices.mybook.R.attr.colorControlNormal);
        float fC = hv.c(getContext()) * 8.0f;
        n0 = fC;
        this.V = fC;
        this.U = fC;
        o0 = hv.c(getContext()) * 10.0f;
        p0 = hv.c(getContext()) * 2.0f;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.R, i, ir.mservices.mybook.R.style.carbon_SeekBar);
        setStyle(e.values()[typedArrayObtainStyledAttributes.getInt(3, 0)]);
        setMin(typedArrayObtainStyledAttributes.getFloat(7, 0.0f));
        setMax(typedArrayObtainStyledAttributes.getFloat(6, 0.0f));
        setStepSize(typedArrayObtainStyledAttributes.getFloat(14, 0.0f));
        setValue(typedArrayObtainStyledAttributes.getFloat(21, 0.0f));
        setValue2(typedArrayObtainStyledAttributes.getFloat(22, 0.0f));
        setTick(typedArrayObtainStyledAttributes.getBoolean(16, true));
        setTickStep(typedArrayObtainStyledAttributes.getInt(18, 1));
        setTickColor(typedArrayObtainStyledAttributes.getColor(17, 0));
        setShowLabel(typedArrayObtainStyledAttributes.getBoolean(13, false));
        setLabelFormat(typedArrayObtainStyledAttributes.getString(5));
        typedArrayObtainStyledAttributes.recycle();
        setFocusableInTouchMode(false);
    }

    public final int l(float f) {
        float f2 = f - this.R;
        float f3 = this.T;
        double dFloor = Math.floor(((f3 / 2.0f) + f2) / f3);
        double d2 = this.T;
        Double.isNaN(d2);
        double d3 = dFloor * d2;
        double d4 = this.R;
        Double.isNaN(d4);
        return (int) (d3 + d4);
    }

    @Override // defpackage.ut3, android.view.View
    public final void onMeasure(int i, int i2) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            suggestedMinimumWidth = size;
        } else if (mode == Integer.MIN_VALUE) {
            suggestedMinimumWidth = Math.min(suggestedMinimumWidth, size);
        }
        if (mode2 == 1073741824) {
            suggestedMinimumHeight = size2;
        } else if (mode2 == Integer.MIN_VALUE) {
            suggestedMinimumHeight = Math.min(suggestedMinimumHeight, size2);
        }
        setMeasuredDimension(suggestedMinimumWidth, suggestedMinimumHeight);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d dVar;
        e eVar = e.Discrete;
        if (!isEnabled()) {
            return false;
        }
        float f = this.P;
        float f2 = this.R;
        float f3 = this.S - f2;
        float fMax = (f - f2) / f3;
        float fMax2 = (this.Q - f2) / f3;
        if (motionEvent.getAction() == 0) {
            if (Math.abs(motionEvent.getX() - ((int) ((((((getWidth() - getPaddingLeft()) - getPaddingRight()) - (this.U * 2.0f)) * fMax) + getPaddingLeft()) + this.U))) < Math.abs(motionEvent.getX() - ((int) ((((((getWidth() - getPaddingLeft()) - getPaddingRight()) - (this.V * 2.0f)) * fMax2) + getPaddingLeft()) + this.V)))) {
                this.g0 = 1;
                ValueAnimator valueAnimator = this.l0;
                if (valueAnimator != null) {
                    valueAnimator.end();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.U, o0);
                this.l0 = valueAnimatorOfFloat;
                valueAnimatorOfFloat.setDuration(200L);
                this.l0.setInterpolator(this.k0);
                this.l0.addUpdateListener(new z5(this, 3));
                this.l0.addListener(new a());
                this.l0.start();
            } else {
                this.g0 = 2;
                ValueAnimator valueAnimator2 = this.l0;
                if (valueAnimator2 != null) {
                    valueAnimator2.end();
                }
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.V, o0);
                this.l0 = valueAnimatorOfFloat2;
                valueAnimatorOfFloat2.setDuration(200L);
                this.l0.setInterpolator(this.k0);
                this.l0.addUpdateListener(new ps(this, 2));
                this.l0.addListener(new b());
                this.l0.start();
            }
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (this.c0) {
                this.e0.b(this);
            }
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            if (this.g0 == 1) {
                if (this.j0 == eVar) {
                    float f4 = this.P - this.R;
                    float f5 = this.T;
                    float fFloor = (((float) Math.floor(((f5 / 2.0f) + f4) / f5)) * this.T) + this.R;
                    ValueAnimator valueAnimator3 = this.m0;
                    if (valueAnimator3 != null) {
                        valueAnimator3.cancel();
                    }
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(this.P, fFloor);
                    this.m0 = valueAnimatorOfFloat3;
                    valueAnimatorOfFloat3.setDuration(200L);
                    this.m0.setInterpolator(this.k0);
                    this.m0.addUpdateListener(new a6(this, 3));
                    this.m0.start();
                }
                ValueAnimator valueAnimator4 = this.l0;
                if (valueAnimator4 != null) {
                    valueAnimator4.end();
                }
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(this.U, n0);
                this.l0 = valueAnimatorOfFloat4;
                valueAnimatorOfFloat4.setDuration(200L);
                this.l0.setInterpolator(this.k0);
                this.l0.addUpdateListener(new c());
                this.l0.start();
            } else {
                if (this.j0 == eVar) {
                    float f6 = this.Q - this.R;
                    float f7 = this.T;
                    float fFloor2 = (((float) Math.floor(((f7 / 2.0f) + f6) / f7)) * this.T) + this.R;
                    ValueAnimator valueAnimator5 = this.m0;
                    if (valueAnimator5 != null) {
                        valueAnimator5.cancel();
                    }
                    ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(this.Q, fFloor2);
                    this.m0 = valueAnimatorOfFloat5;
                    valueAnimatorOfFloat5.setDuration(200L);
                    this.m0.setInterpolator(this.k0);
                    this.m0.addUpdateListener(new rs(this, 2));
                    this.m0.start();
                }
                ValueAnimator valueAnimator6 = this.l0;
                if (valueAnimator6 != null) {
                    valueAnimator6.end();
                }
                ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(this.V, n0);
                this.l0 = valueAnimatorOfFloat6;
                valueAnimatorOfFloat6.setDuration(200L);
                this.l0.setInterpolator(this.k0);
                this.l0.addUpdateListener(new n6(this, 4));
                this.l0.start();
            }
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
            if (this.c0) {
                this.e0.dismiss();
            }
        }
        int i = this.g0;
        if (i == 1) {
            fMax = Math.max(0.0f, Math.min((motionEvent.getX() - getPaddingLeft()) / ((getWidth() - getPaddingLeft()) - getPaddingRight()), 1.0f));
        } else if (i == 2) {
            fMax2 = Math.max(0.0f, Math.min((motionEvent.getX() - getPaddingLeft()) / ((getWidth() - getPaddingLeft()) - getPaddingRight()), 1.0f));
        }
        if (fMax > fMax2) {
            this.g0 = 3 - this.g0;
            float f8 = this.U;
            this.U = this.V;
            this.V = f8;
            float f9 = fMax2;
            fMax2 = fMax;
            fMax = f9;
        }
        float f10 = this.S;
        float f11 = this.R;
        float f12 = f10 - f11;
        float f13 = (f12 * fMax) + f11;
        float f14 = (f12 * fMax2) + f11;
        int i2 = this.g0;
        int width = i2 == 1 ? (int) ((fMax * ((getWidth() - getPaddingLeft()) - getPaddingRight())) + getPaddingLeft()) : i2 == 2 ? (int) ((fMax2 * ((getWidth() - getPaddingLeft()) - getPaddingRight())) + getPaddingLeft()) : 0;
        int height = getHeight() / 2;
        int radius = this.d.getRadius();
        if (this.c0 && this.g0 > 0) {
            int[] iArr = new int[2];
            getLocationInWindow(iArr);
            s53 s53Var = this.e0;
            String str = this.d0;
            Object[] objArr = new Object[1];
            objArr[0] = Float.valueOf(this.g0 == 1 ? f13 : f14);
            s53Var.d.setText(String.format(str, objArr));
            s53 s53Var2 = this.e0;
            s53Var2.update((iArr[0] + width) - (s53Var2.c.getMeasuredWidth() / 2), ((height - radius) + iArr[1]) - this.e0.getHeight());
        }
        uy2 uy2Var = this.d;
        if (uy2Var != null) {
            uy2Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            this.d.setBounds(width - radius, height - radius, width + radius, height + radius);
        }
        postInvalidate();
        if ((f13 != this.P || f14 != this.Q) && (dVar = this.f0) != null) {
            if (this.j0 == eVar) {
                int iL = l(f13);
                int iL2 = l(f14);
                if (l(this.P) != iL || l(this.Q) != iL2) {
                    this.f0.a();
                }
            } else {
                dVar.a();
            }
        }
        this.P = f13;
        this.Q = f14;
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setLabelFormat(String str) {
        this.d0 = str;
    }

    public void setMax(float f) {
        float f2 = this.R;
        if (f > f2) {
            this.S = f;
        } else {
            this.S = this.T + f2;
        }
        this.P = Math.max(f2, Math.min(this.P, f));
    }

    public void setMin(float f) {
        float f2 = this.S;
        if (f < f2) {
            this.R = f;
        } else {
            float f3 = this.T;
            if (f2 > f3) {
                this.R = f2 - f3;
            } else {
                this.R = 0.0f;
            }
        }
        this.P = Math.max(f, Math.min(this.P, f2));
    }

    public void setOnValueChangedListener(d dVar) {
        this.f0 = dVar;
    }

    public void setShowLabel(boolean z) {
        this.c0 = z;
        if (z) {
            this.e0 = new s53(getContext());
        }
    }

    public void setStepSize(float f) {
        if (f > 0.0f) {
            this.T = f;
        } else {
            this.T = 1.0f;
        }
    }

    public void setStyle(e eVar) {
        this.j0 = eVar;
    }

    public void setTick(boolean z) {
        this.a0 = z;
    }

    public void setTickColor(int i) {
        this.b0 = i;
    }

    public void setTickStep(int i) {
        this.W = i;
    }

    public void setValue(float f) {
        if (this.j0 == e.Discrete) {
            this.P = l(Math.max(this.R, Math.min(f, this.S)));
        } else {
            this.P = Math.max(this.R, Math.min(f, this.S));
        }
    }

    public void setValue2(float f) {
        if (this.j0 == e.Discrete) {
            this.Q = l(Math.max(this.R, Math.min(f, this.S)));
        } else {
            this.Q = Math.max(this.R, Math.min(f, this.S));
        }
    }

    public no2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.P = 0.3f;
        this.Q = 0.7f;
        this.R = 0.0f;
        this.S = 1.0f;
        this.T = 1.0f;
        this.W = 1;
        this.a0 = true;
        this.b0 = 0;
        this.g0 = -1;
        this.h0 = new Paint(3);
        this.k0 = new DecelerateInterpolator();
        k(attributeSet, i);
    }
}
