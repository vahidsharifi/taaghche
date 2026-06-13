package ir.mservices.presentation;

import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import defpackage.ad0;
import defpackage.fm1;
import defpackage.mc;
import defpackage.py1;
import defpackage.qk3;
import defpackage.qz0;

/* JADX INFO: loaded from: classes2.dex */
public class SwitchButton extends View implements Checkable {
    public static final int g0 = (int) c(58.0f);
    public static final int h0 = (int) c(36.0f);
    public float A;
    public float B;
    public int C;
    public int D;
    public int E;
    public int F;
    public float G;
    public float H;
    public Paint I;
    public Paint J;
    public d K;
    public d L;
    public d M;
    public final RectF N;
    public int O;
    public ValueAnimator P;
    public final ArgbEvaluator Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public int a;
    public boolean a0;
    public int b;
    public c b0;
    public int c;
    public long c0;
    public float d;
    public final Runnable d0;
    public float e;
    public final a e0;
    public float f;
    public b f0;
    public float g;
    public float h;
    public float i;
    public float j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public float q;
    public int r;
    public int s;
    public float y;
    public float z;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            SwitchButton switchButton = SwitchButton.this;
            int i = switchButton.O;
            if (i == 1 || i == 3) {
                switchButton.K.c = ((Integer) switchButton.Q.evaluate(fFloatValue, Integer.valueOf(switchButton.L.c), Integer.valueOf(SwitchButton.this.M.c))).intValue();
                SwitchButton switchButton2 = SwitchButton.this;
                d dVar = switchButton2.K;
                d dVar2 = switchButton2.L;
                float f = dVar2.d;
                d dVar3 = switchButton2.M;
                dVar.d = ad0.b(dVar3.d, f, fFloatValue, f);
                if (switchButton2.O != 1) {
                    float f2 = dVar2.a;
                    dVar.a = ad0.b(dVar3.a, f2, fFloatValue, f2);
                }
                dVar.b = ((Integer) switchButton2.Q.evaluate(fFloatValue, Integer.valueOf(dVar2.b), Integer.valueOf(SwitchButton.this.M.b))).intValue();
            } else if (i == 5) {
                d dVar4 = switchButton.K;
                float f3 = switchButton.L.a;
                float fB = ad0.b(switchButton.M.a, f3, fFloatValue, f3);
                dVar4.a = fB;
                float f4 = switchButton.G;
                float f5 = (fB - f4) / (switchButton.H - f4);
                dVar4.b = ((Integer) switchButton.Q.evaluate(f5, Integer.valueOf(switchButton.l), Integer.valueOf(SwitchButton.this.m))).intValue();
                SwitchButton switchButton3 = SwitchButton.this;
                d dVar5 = switchButton3.K;
                dVar5.d = switchButton3.d * f5;
                dVar5.c = ((Integer) switchButton3.Q.evaluate(f5, 0, Integer.valueOf(SwitchButton.this.o))).intValue();
            }
            SwitchButton.this.postInvalidate();
        }
    }

    public class b implements Animator.AnimatorListener {
        public b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            SwitchButton switchButton = SwitchButton.this;
            int i = switchButton.O;
            if (i == 1) {
                switchButton.O = 2;
                d dVar = switchButton.K;
                dVar.c = 0;
                dVar.d = switchButton.d;
                switchButton.postInvalidate();
                return;
            }
            if (i == 3) {
                switchButton.O = 0;
                switchButton.postInvalidate();
                return;
            }
            if (i == 4) {
                switchButton.O = 0;
                switchButton.postInvalidate();
                SwitchButton.this.b();
            } else {
                if (i != 5) {
                    return;
                }
                switchButton.R = !switchButton.R;
                switchButton.O = 0;
                switchButton.postInvalidate();
                SwitchButton.this.b();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public interface c {
        void a(boolean z);
    }

    public static class d {
        public float a;
        public int b;
        public int c;
        public float d;

        public static void a(d dVar, d dVar2) {
            dVar.getClass();
            dVar.a = dVar2.a;
            dVar.b = dVar2.b;
            dVar.c = dVar2.c;
            dVar.d = dVar2.d;
        }
    }

    public SwitchButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.N = new RectF();
        this.O = 0;
        this.Q = new ArgbEvaluator();
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.d0 = new qz0(this, 6);
        this.e0 = new a();
        this.f0 = new b();
        e(context, attributeSet);
    }

    public static void a(SwitchButton switchButton) {
        int i = switchButton.O;
        if (i != 0) {
            return;
        }
        if (!(i != 0) && switchButton.V) {
            if (switchButton.P.isRunning()) {
                switchButton.P.cancel();
            }
            switchButton.O = 1;
            d.a(switchButton.L, switchButton.K);
            d.a(switchButton.M, switchButton.K);
            if (switchButton.isChecked()) {
                d dVar = switchButton.M;
                int i2 = switchButton.m;
                dVar.b = i2;
                dVar.a = switchButton.H;
                dVar.c = i2;
            } else {
                d dVar2 = switchButton.M;
                dVar2.b = switchButton.l;
                dVar2.a = switchButton.G;
                dVar2.d = switchButton.d;
            }
            switchButton.P.start();
        }
    }

    public static float c(float f) {
        return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    public static boolean h(TypedArray typedArray, int i, boolean z) {
        return typedArray == null ? z : typedArray.getBoolean(i, z);
    }

    public static int i(TypedArray typedArray, int i, int i2) {
        return typedArray == null ? i2 : typedArray.getColor(i, i2);
    }

    public static int j(TypedArray typedArray, int i, int i2) {
        return typedArray == null ? i2 : typedArray.getDimensionPixelOffset(i, i2);
    }

    private void setCheckedViewState(d dVar) {
        dVar.d = this.d;
        dVar.b = this.m;
        dVar.c = this.o;
        dVar.a = this.H;
        this.I.setColor(this.D);
    }

    private void setUncheckViewState(d dVar) {
        dVar.d = 0.0f;
        dVar.b = this.l;
        dVar.c = 0;
        dVar.a = this.G;
        this.I.setColor(this.C);
    }

    public final void b() {
        c cVar = this.b0;
        if (cVar != null) {
            this.a0 = true;
            cVar.a(isChecked());
        }
        this.a0 = false;
    }

    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5, Paint paint) {
        if (Build.VERSION.SDK_INT >= 21) {
            canvas.drawRoundRect(f, f2, f3, f4, f5, f5, paint);
        } else {
            this.N.set(f, f2, f3, f4);
            canvas.drawRoundRect(this.N, f5, f5, paint);
        }
    }

    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = attributeSet != null ? context.obtainStyledAttributes(attributeSet, fm1.y) : null;
        this.T = h(typedArrayObtainStyledAttributes, 12, true);
        this.r = i(typedArrayObtainStyledAttributes, 19, -5592406);
        this.s = j(typedArrayObtainStyledAttributes, 21, (int) c(1.5f));
        this.y = c(10.0f);
        float fC = c(4.0f);
        if (typedArrayObtainStyledAttributes != null) {
            fC = typedArrayObtainStyledAttributes.getDimension(20, fC);
        }
        this.z = fC;
        this.A = c(4.0f);
        this.B = c(4.0f);
        this.a = j(typedArrayObtainStyledAttributes, 14, (int) c(2.5f));
        this.b = j(typedArrayObtainStyledAttributes, 13, (int) c(1.5f));
        this.c = i(typedArrayObtainStyledAttributes, 11, 855638016);
        this.l = i(typedArrayObtainStyledAttributes, 17, -2236963);
        this.m = i(typedArrayObtainStyledAttributes, 5, -11414681);
        this.E = i(typedArrayObtainStyledAttributes, 1, -2236963);
        this.F = i(typedArrayObtainStyledAttributes, 2, -2236963);
        this.n = j(typedArrayObtainStyledAttributes, 0, (int) c(1.0f));
        this.o = i(typedArrayObtainStyledAttributes, 7, -1);
        this.p = j(typedArrayObtainStyledAttributes, 8, (int) c(1.0f));
        this.q = c(6.0f);
        int i = i(typedArrayObtainStyledAttributes, 3, -1);
        this.C = i(typedArrayObtainStyledAttributes, 18, i);
        this.D = i(typedArrayObtainStyledAttributes, 6, i);
        int i2 = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getInt(9, 300) : 300;
        this.R = h(typedArrayObtainStyledAttributes, 4, false);
        this.U = h(typedArrayObtainStyledAttributes, 15, true);
        this.k = i(typedArrayObtainStyledAttributes, 16, -1);
        this.S = h(typedArrayObtainStyledAttributes, 10, true);
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
        this.J = new Paint(1);
        Paint paint = new Paint(1);
        this.I = paint;
        paint.setColor(i);
        if (this.T) {
            this.I.setShadowLayer(this.a, 0.0f, this.b, this.c);
        }
        this.K = new d();
        this.L = new d();
        this.M = new d();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.P = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(i2);
        this.P.setRepeatCount(0);
        this.P.addUpdateListener(this.e0);
        this.P.addListener(this.f0);
        super.setClickable(true);
        setPadding(0, 0, 0, 0);
        setLayerType(1, null);
    }

    public final boolean f() {
        return this.O == 2;
    }

    public final boolean g() {
        int i = this.O;
        return i == 1 || i == 3;
    }

    public int getBorderWidth() {
        return this.n;
    }

    public int getButtonBorderCheckedColor() {
        return this.E;
    }

    public int getButtonBorderUncheckedColor() {
        return this.F;
    }

    public float getButtonRadius() {
        return this.e;
    }

    public int getCheckLineColor() {
        return this.o;
    }

    public float getCheckLineLength() {
        return this.q;
    }

    public int getCheckLineWidth() {
        return this.p;
    }

    public int getCheckedButtonColor() {
        return this.D;
    }

    public int getCheckedColor() {
        return this.m;
    }

    public float getCheckedLineOffsetX() {
        return this.A;
    }

    public float getCheckedLineOffsetY() {
        return this.B;
    }

    public int getShadowColor() {
        return this.c;
    }

    public int getShadowOffset() {
        return this.b;
    }

    public int getShadowRadius() {
        return this.a;
    }

    public int getSwitchBackground() {
        return this.k;
    }

    public int getUncheckButtonColor() {
        return this.C;
    }

    public int getUncheckCircleColor() {
        return this.r;
    }

    public float getUncheckCircleOffsetX() {
        return this.y;
    }

    public float getUncheckCircleRadius() {
        return this.z;
    }

    public int getUncheckCircleWidth() {
        return this.s;
    }

    public int getUncheckColor() {
        return this.l;
    }

    public float getViewRadius() {
        return this.d;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.R;
    }

    public final void k() {
        if (f() || g()) {
            if (this.P.isRunning()) {
                this.P.cancel();
            }
            this.O = 3;
            d.a(this.L, this.K);
            if (isChecked()) {
                setCheckedViewState(this.M);
            } else {
                setUncheckViewState(this.M);
            }
            this.P.start();
        }
    }

    public final void l(boolean z, boolean z2) {
        if (isEnabled()) {
            if (this.a0) {
                throw new RuntimeException("should NOT switch the state in method: [onCheckedChanged]!");
            }
            if (!this.W) {
                this.R = !this.R;
                if (z2) {
                    b();
                    return;
                }
                return;
            }
            if (this.P.isRunning()) {
                this.P.cancel();
            }
            if (this.S && z) {
                this.O = 5;
                d.a(this.L, this.K);
                if (isChecked()) {
                    setUncheckViewState(this.M);
                } else {
                    setCheckedViewState(this.M);
                }
                this.P.start();
                return;
            }
            this.R = !this.R;
            if (isChecked()) {
                setCheckedViewState(this.K);
            } else {
                setUncheckViewState(this.K);
            }
            postInvalidate();
            if (z2) {
                b();
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        mc mcVarB = qk3.b();
        this.k = mcVarB.l0(getContext());
        this.m = mcVarB.Y(getContext());
        this.l = mcVarB.l0(getContext());
        this.C = mcVarB.w1(getContext());
        this.F = mcVarB.w1(getContext());
        if (this.R) {
            this.I.setColor(this.D);
            return;
        }
        this.I.setColor(this.C);
        this.K.b = this.l;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        this.J.setStrokeWidth(this.n);
        this.J.setStyle(Paint.Style.FILL);
        this.J.setColor(this.k);
        d(canvas, this.f, this.g, this.h, this.i, this.d, this.J);
        this.J.setStyle(Paint.Style.STROKE);
        this.J.setColor(this.l);
        d(canvas, this.f, this.g, this.h, this.i, this.d, this.J);
        if (this.U) {
            int i = this.r;
            float f = this.s;
            float f2 = this.h - this.y;
            float f3 = this.j;
            float f4 = this.z;
            Paint paint = this.J;
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(i);
            paint.setStrokeWidth(f);
            canvas.drawCircle(f2, f3, f4, paint);
        }
        float f5 = this.K.d * 0.5f;
        this.J.setStyle(Paint.Style.STROKE);
        this.J.setColor(this.K.b);
        this.J.setStrokeWidth((f5 * 2.0f) + this.n);
        d(canvas, this.f + f5, this.g + f5, this.h - f5, this.i - f5, this.d, this.J);
        this.J.setStyle(Paint.Style.FILL);
        this.J.setStrokeWidth(1.0f);
        float f6 = this.f;
        float f7 = this.g;
        float f8 = this.d;
        float f9 = (f8 * 2.0f) + f6;
        float f10 = (f8 * 2.0f) + f7;
        Paint paint2 = this.J;
        if (Build.VERSION.SDK_INT >= 21) {
            canvas2 = canvas;
            canvas.drawArc(f6, f7, f9, f10, 90.0f, 180.0f, true, paint2);
        } else {
            canvas2 = canvas;
            this.N.set(f6, f7, f9, f10);
            canvas.drawArc(this.N, 90.0f, 180.0f, true, paint2);
        }
        float f11 = this.f;
        float f12 = this.d;
        float f13 = this.g;
        canvas.drawRect(f11 + f12, f13, this.K.a, (f12 * 2.0f) + f13, this.J);
        if (this.U) {
            int i2 = this.K.c;
            float f14 = this.p;
            float f15 = this.f + this.d;
            float f16 = f15 - this.A;
            float f17 = this.j;
            float f18 = this.q;
            float f19 = f17 - f18;
            float f20 = f15 - this.B;
            float f21 = f17 + f18;
            Paint paint3 = this.J;
            paint3.setStyle(Paint.Style.STROKE);
            paint3.setColor(i2);
            paint3.setStrokeWidth(f14);
            canvas.drawLine(f16, f19, f20, f21, paint3);
        }
        canvas2.drawCircle(this.K.a, this.j, this.e, this.I);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode == 0 || mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(g0, 1073741824);
        }
        if (mode2 == 0 || mode2 == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(h0, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float fMax = Math.max(this.a + this.b, this.n);
        float f = i2 - fMax;
        float f2 = i - fMax;
        float f3 = (f - fMax) * 0.5f;
        this.d = f3;
        this.e = f3 - this.n;
        this.f = fMax;
        this.g = fMax;
        this.h = f2;
        this.i = f;
        this.j = (f + fMax) * 0.5f;
        this.G = fMax + f3;
        this.H = f2 - f3;
        if (isChecked()) {
            setCheckedViewState(this.K);
        } else {
            setUncheckViewState(this.K);
        }
        this.W = true;
        postInvalidate();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.V = true;
            this.c0 = System.currentTimeMillis();
            removeCallbacks(this.d0);
            postDelayed(this.d0, 100L);
        } else if (actionMasked == 1) {
            this.V = false;
            removeCallbacks(this.d0);
            if (System.currentTimeMillis() - this.c0 <= 300) {
                toggle();
            } else if (f()) {
                boolean z = Math.max(0.0f, Math.min(1.0f, motionEvent.getX() / ((float) getWidth()))) > 0.5f;
                if (z == isChecked()) {
                    k();
                } else {
                    this.R = z;
                    if (this.P.isRunning()) {
                        this.P.cancel();
                    }
                    this.O = 4;
                    d.a(this.L, this.K);
                    if (isChecked()) {
                        setCheckedViewState(this.M);
                    } else {
                        setUncheckViewState(this.M);
                    }
                    this.P.start();
                }
            } else if (g()) {
                k();
            }
        } else if (actionMasked == 2) {
            float x = motionEvent.getX();
            if (g()) {
                float fMax = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
                d dVar = this.K;
                float f = this.G;
                dVar.a = ad0.b(this.H, f, fMax, f);
            } else if (f()) {
                float fMax2 = Math.max(0.0f, Math.min(1.0f, x / getWidth()));
                d dVar2 = this.K;
                float f2 = this.G;
                dVar2.a = ad0.b(this.H, f2, fMax2, f2);
                dVar2.b = ((Integer) this.Q.evaluate(fMax2, Integer.valueOf(this.l), Integer.valueOf(this.m))).intValue();
                postInvalidate();
            }
        } else if (actionMasked == 3) {
            this.V = false;
            removeCallbacks(this.d0);
            if (g() || f()) {
                k();
            }
        }
        return true;
    }

    public void setBorderWidth(int i) {
        this.n = i;
    }

    public void setButtonBorderCheckedColor(int i) {
        this.E = i;
    }

    public void setButtonBorderUncheckedColor(int i) {
        this.F = i;
    }

    public void setButtonRadius(float f) {
        this.e = f;
    }

    public void setCheckLineColor(int i) {
        this.o = i;
    }

    public void setCheckLineLength(float f) {
        this.q = f;
    }

    public void setCheckLineWidth(int i) {
        this.p = i;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (z == isChecked()) {
            postInvalidate();
        } else {
            l(this.S, false);
        }
    }

    public void setCheckedButtonColor(int i) {
        this.D = i;
    }

    public void setCheckedColor(int i) {
        this.m = i;
    }

    public void setCheckedLineOffsetX(float f) {
        this.A = f;
    }

    public void setCheckedLineOffsetY(float f) {
        this.B = f;
    }

    public void setEnableEffect(boolean z) {
        this.S = z;
    }

    public void setOnCheckedChangeListener(c cVar) {
        this.b0 = cVar;
    }

    @Override // android.view.View
    public final void setOnClickListener(View.OnClickListener onClickListener) {
    }

    @Override // android.view.View
    public final void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(0, 0, 0, 0);
    }

    public void setShadowColor(int i) {
        this.c = i;
    }

    public void setShadowEffect(boolean z) {
        if (this.T == z) {
            return;
        }
        this.T = z;
        if (z) {
            this.I.setShadowLayer(this.a, 0.0f, this.b, this.c);
        } else {
            this.I.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        }
    }

    public void setShadowOffset(int i) {
        this.b = i;
    }

    public void setShadowRadius(int i) {
        this.a = i;
    }

    public void setShowIndicator(boolean z) {
        this.U = z;
    }

    public void setSwitchBackground(int i) {
        this.k = i;
    }

    public void setUncheckButtonColor(int i) {
        this.C = i;
    }

    public void setUncheckCircleColor(int i) {
        this.r = i;
    }

    public void setUncheckCircleOffsetX(float f) {
        this.y = f;
    }

    public void setUncheckCircleRadius(float f) {
        this.z = f;
    }

    public void setUncheckCircleWidth(int i) {
        this.s = i;
    }

    public void setUncheckColor(int i) {
        this.l = i;
    }

    public void setViewRadius(float f) {
        this.d = f;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        l(true, true);
    }

    public SwitchButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.N = new RectF();
        this.O = 0;
        this.Q = new ArgbEvaluator();
        this.V = false;
        this.W = false;
        this.a0 = false;
        this.d0 = new py1(this, 3);
        this.e0 = new a();
        this.f0 = new b();
        e(context, attributeSet);
    }
}
