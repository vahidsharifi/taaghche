package defpackage;

import android.R;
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
public class r53 extends ut3 {
    public static float k0;
    public static float l0;
    public static float m0;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public int U;
    public boolean V;
    public int W;
    public boolean a0;
    public String b0;
    public s53 c0;
    public a d0;
    public Paint e0;
    public int f0;
    public b g0;
    public DecelerateInterpolator h0;
    public ValueAnimator i0;
    public ValueAnimator j0;

    public interface a {
        void a();
    }

    public enum b {
        /* JADX INFO: Fake field, exist only in values array */
        Continuous,
        Discrete
    }

    public r53(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        this.P = 0.5f;
        this.Q = 0.0f;
        this.R = 1.0f;
        this.S = 1.0f;
        this.U = 1;
        this.V = true;
        this.W = 0;
        this.e0 = new Paint(3);
        this.h0 = new DecelerateInterpolator();
        k(attributeSet, R.attr.seekBarStyle);
    }

    @Override // defpackage.ut3, android.view.View
    public final void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        float f = this.P;
        float f2 = this.Q;
        int width = (int) ((((f - f2) / (this.R - f2)) * ((getWidth() - getPaddingLeft()) - getPaddingRight())) + getPaddingLeft());
        int height = getHeight() / 2;
        this.e0.setStrokeWidth(m0);
        if (!isInEditMode()) {
            Paint paint = this.e0;
            ColorStateList colorStateList = this.p;
            paint.setColor(colorStateList != null ? colorStateList.getColorForState(getDrawableState(), this.p.getDefaultColor()) : -1);
        }
        float f3 = width;
        if (getPaddingLeft() < f3 - this.T) {
            float f4 = height;
            canvas.drawLine(getPaddingLeft(), f4, f3 - this.T, f4, this.e0);
        }
        this.e0.setColor(this.f0);
        if (this.T + f3 < getWidth() - getPaddingLeft()) {
            float f5 = height;
            canvas.drawLine(f3 + this.T, f5, getWidth() - getPaddingLeft(), f5, this.e0);
        }
        if (this.g0 == b.Discrete && this.V) {
            this.e0.setColor(this.W);
            float f6 = (this.R - this.Q) / this.S;
            int i = 0;
            while (true) {
                float f7 = i;
                if (f7 >= f6) {
                    break;
                }
                canvas.drawCircle(((f7 / f6) * ((getWidth() - getPaddingLeft()) - getPaddingRight())) + getPaddingLeft(), getHeight() / 2, m0 / 2.0f, this.e0);
                i += this.U;
            }
            canvas.drawCircle(getWidth() - getPaddingRight(), getHeight() / 2, m0 / 2.0f, this.e0);
        }
        if (!isInEditMode()) {
            Paint paint2 = this.e0;
            ColorStateList colorStateList2 = this.p;
            paint2.setColor(colorStateList2 != null ? colorStateList2.getColorForState(getDrawableState(), this.p.getDefaultColor()) : -1);
        }
        canvas.drawCircle(f3, height, this.T, this.e0);
        uy2 uy2Var = this.d;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.d.draw(canvas);
    }

    public String getLabelFormat() {
        return this.b0;
    }

    public float getMax() {
        return this.R;
    }

    public float getMin() {
        return this.Q;
    }

    public boolean getShowLabel() {
        return this.a0;
    }

    public float getStepSize() {
        return this.S;
    }

    public b getStyle() {
        return this.g0;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max((int) Math.ceil(l0 * 2.0f), super.getSuggestedMinimumHeight());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max((int) Math.ceil(l0 * 2.0f), super.getSuggestedMinimumWidth());
    }

    public int getTickColor() {
        return this.W;
    }

    public int getTickStep() {
        return this.U;
    }

    public float getValue() {
        return this.g0 == b.Discrete ? l(this.P) : this.P;
    }

    public final void k(AttributeSet attributeSet, int i) {
        if (isInEditMode()) {
            return;
        }
        this.f0 = hv.g(getContext(), ir.mservices.mybook.R.attr.colorControlNormal);
        float fC = hv.c(getContext()) * 8.0f;
        k0 = fC;
        this.T = fC;
        l0 = hv.c(getContext()) * 10.0f;
        m0 = hv.c(getContext()) * 2.0f;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.R, i, ir.mservices.mybook.R.style.carbon_SeekBar);
        setStyle(b.values()[typedArrayObtainStyledAttributes.getInt(3, 0)]);
        setMin(typedArrayObtainStyledAttributes.getFloat(7, 0.0f));
        setMax(typedArrayObtainStyledAttributes.getFloat(6, 0.0f));
        setStepSize(typedArrayObtainStyledAttributes.getFloat(14, 0.0f));
        setValue(typedArrayObtainStyledAttributes.getFloat(21, 0.0f));
        setTick(typedArrayObtainStyledAttributes.getBoolean(16, true));
        setTickStep(typedArrayObtainStyledAttributes.getInt(18, 1));
        setTickColor(typedArrayObtainStyledAttributes.getColor(17, 0));
        setShowLabel(typedArrayObtainStyledAttributes.getBoolean(13, false));
        setLabelFormat(typedArrayObtainStyledAttributes.getString(5));
        typedArrayObtainStyledAttributes.recycle();
        setFocusableInTouchMode(false);
    }

    public final int l(float f) {
        float f2 = f - this.Q;
        float f3 = this.S;
        double dFloor = Math.floor(((f3 / 2.0f) + f2) / f3);
        double d = this.S;
        Double.isNaN(d);
        double d2 = dFloor * d;
        double d3 = this.Q;
        Double.isNaN(d3);
        return (int) (d2 + d3);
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
        a aVar;
        b bVar = b.Discrete;
        if (!isEnabled()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            ValueAnimator valueAnimator = this.i0;
            if (valueAnimator != null) {
                valueAnimator.end();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.T, l0);
            this.i0 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(200L);
            this.i0.setInterpolator(this.h0);
            this.i0.addUpdateListener(new ev(this, 5));
            this.i0.start();
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (this.a0) {
                this.c0.b(this);
            }
        } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            if (this.g0 == bVar) {
                float f = this.P - this.Q;
                float f2 = this.S;
                float fFloor = (((float) Math.floor(((f2 / 2.0f) + f) / f2)) * this.S) + this.Q;
                ValueAnimator valueAnimator2 = this.j0;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(this.P, fFloor);
                this.j0 = valueAnimatorOfFloat2;
                valueAnimatorOfFloat2.setDuration(200L);
                this.j0.setInterpolator(this.h0);
                this.j0.addUpdateListener(new dv(this, 7));
                this.j0.start();
            }
            ValueAnimator valueAnimator3 = this.i0;
            if (valueAnimator3 != null) {
                valueAnimator3.end();
            }
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(this.T, k0);
            this.i0 = valueAnimatorOfFloat3;
            valueAnimatorOfFloat3.setDuration(200L);
            this.i0.setInterpolator(this.h0);
            this.i0.addUpdateListener(new fv(this, 6));
            this.i0.start();
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
            if (this.a0) {
                this.c0.dismiss();
            }
        }
        float fMax = Math.max(0.0f, Math.min((motionEvent.getX() - getPaddingLeft()) / ((getWidth() - getPaddingLeft()) - getPaddingRight()), 1.0f));
        float f3 = this.R;
        float f4 = this.Q;
        float fB = ad0.b(f3, f4, fMax, f4);
        int width = (int) ((fMax * ((getWidth() - getPaddingLeft()) - getPaddingRight())) + getPaddingLeft());
        int height = getHeight() / 2;
        int radius = this.d.getRadius();
        if (this.a0) {
            int[] iArr = new int[2];
            getLocationInWindow(iArr);
            this.c0.d.setText(String.format(this.b0, Float.valueOf(fB)));
            s53 s53Var = this.c0;
            s53Var.update((iArr[0] + width) - (s53Var.c.getMeasuredWidth() / 2), ((height - radius) + iArr[1]) - this.c0.getHeight());
        }
        uy2 uy2Var = this.d;
        if (uy2Var != null) {
            uy2Var.setHotspot(motionEvent.getX(), motionEvent.getY());
            this.d.setBounds(width - radius, height - radius, width + radius, height + radius);
        }
        postInvalidate();
        if (fB != this.P && (aVar = this.d0) != null) {
            if (this.g0 != bVar) {
                aVar.a();
            } else if (l(this.P) != l(fB)) {
                this.d0.a();
            }
        }
        this.P = fB;
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setLabelFormat(String str) {
        this.b0 = str;
    }

    public void setMax(float f) {
        float f2 = this.Q;
        if (f > f2) {
            this.R = f;
        } else {
            this.R = this.S + f2;
        }
        this.P = g12.a(this.P, f2, f);
    }

    public void setMin(float f) {
        float f2 = this.R;
        if (f < f2) {
            this.Q = f;
        } else {
            float f3 = this.S;
            if (f2 > f3) {
                this.Q = f2 - f3;
            } else {
                this.Q = 0.0f;
            }
        }
        this.P = g12.a(this.P, f, f2);
    }

    public void setOnValueChangedListener(a aVar) {
        this.d0 = aVar;
    }

    public void setShowLabel(boolean z) {
        this.a0 = z;
        if (z) {
            this.c0 = new s53(getContext());
        }
    }

    public void setStepSize(float f) {
        if (f > 0.0f) {
            this.S = f;
        } else {
            this.S = 1.0f;
        }
    }

    public void setStyle(b bVar) {
        this.g0 = bVar;
    }

    public void setTick(boolean z) {
        this.V = z;
    }

    public void setTickColor(int i) {
        this.W = i;
    }

    public void setTickStep(int i) {
        this.U = i;
    }

    public void setValue(float f) {
        if (this.g0 == b.Discrete) {
            this.P = l(g12.a(f, this.Q, this.R));
        } else {
            this.P = g12.a(f, this.Q, this.R);
        }
    }

    public r53(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.P = 0.5f;
        this.Q = 0.0f;
        this.R = 1.0f;
        this.S = 1.0f;
        this.U = 1;
        this.V = true;
        this.W = 0;
        this.e0 = new Paint(3);
        this.h0 = new DecelerateInterpolator();
        k(attributeSet, i);
    }
}
