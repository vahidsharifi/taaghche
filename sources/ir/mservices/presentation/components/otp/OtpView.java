package ir.mservices.presentation.components.otp;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import defpackage.fm1;
import defpackage.md2;
import defpackage.yh0;
import defpackage.zb2;

/* JADX INFO: loaded from: classes3.dex */
public class OtpView extends AppCompatEditText {
    public static final InputFilter[] K = new InputFilter[0];
    public static final int[] L = {R.attr.state_selected};
    public static final int[] M = {ir.mservices.mybook.R.attr.OtpState_filled};
    public float A;
    public int B;
    public int C;
    public int D;
    public Drawable E;
    public boolean F;
    public boolean G;
    public String H;
    public boolean I;
    public zb2 J;
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final Paint g;
    public final TextPaint h;
    public ColorStateList i;
    public int j;
    public int k;
    public final Rect l;
    public final RectF m;
    public final RectF n;
    public final Path o;
    public final PointF p;
    public ValueAnimator q;
    public boolean r;
    public a s;
    public boolean y;
    public boolean z;

    public class a implements Runnable {
        public boolean a;

        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a) {
                return;
            }
            OtpView.this.removeCallbacks(this);
            OtpView otpView = OtpView.this;
            InputFilter[] inputFilterArr = OtpView.K;
            if (otpView.isCursorVisible() && otpView.isFocused()) {
                OtpView.this.g(!r0.z);
                OtpView.this.postDelayed(this, 500L);
            }
        }
    }

    public OtpView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, ir.mservices.mybook.R.attr.otpViewStyle);
    }

    private void setMaxLength(int i) {
        setFilters(i >= 0 ? new InputFilter[]{new InputFilter.LengthFilter(i)} : K);
    }

    public final void a() {
        int i = this.a;
        if (i == 1) {
            if (this.e > this.k / 2.0f) {
                throw new IllegalArgumentException("The itemRadius can not be greater than lineWidth when viewType is line");
            }
        } else if (i == 0) {
            if (this.e > this.c / 2.0f) {
                throw new IllegalArgumentException("The itemRadius can not be greater than itemWidth");
            }
        }
    }

    public final void b(Canvas canvas, int i) {
        Paint paintF = f(i);
        paintF.setColor(getCurrentHintTextColor());
        if (!this.G) {
            e(canvas, paintF, getHint(), i);
            return;
        }
        int length = (this.b - i) - getHint().length();
        if (length <= 0) {
            e(canvas, paintF, getHint(), Math.abs(length));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        if ((r0 == 129 || r0 == 225 || r0 == 18) != false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(android.graphics.Canvas r8, int r9) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.presentation.components.otp.OtpView.c(android.graphics.Canvas, int):void");
    }

    public final void d(Canvas canvas, int i) {
        if (getText() == null || !this.F || i >= getText().length()) {
            canvas.drawPath(this.o, this.g);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ColorStateList colorStateList = this.i;
        if (colorStateList == null || colorStateList.isStateful()) {
            l();
        }
    }

    public final void e(Canvas canvas, Paint paint, CharSequence charSequence, int i) {
        int i2 = i + 1;
        paint.getTextBounds(charSequence.toString(), i, i2, this.l);
        PointF pointF = this.p;
        float f = pointF.x;
        float f2 = pointF.y;
        float fAbs = f - (Math.abs(this.l.width()) / 2.0f);
        Rect rect = this.l;
        float f3 = fAbs - rect.left;
        float fAbs2 = ((Math.abs(rect.height()) / 2.0f) + f2) - this.l.bottom;
        if (this.I) {
            canvas.drawText(charSequence.toString().toUpperCase(), i, i2, f3, fAbs2, paint);
        } else {
            canvas.drawText(charSequence, i, i2, f3, fAbs2, paint);
        }
    }

    public final Paint f(int i) {
        if (getText() == null || !this.r || i != getText().length() - 1) {
            return getPaint();
        }
        this.h.setColor(getPaint().getColor());
        return this.h;
    }

    public final void g(boolean z) {
        if (this.z != z) {
            this.z = z;
            invalidate();
        }
    }

    @ColorInt
    public int getCurrentLineColor() {
        return this.j;
    }

    public int getCursorColor() {
        return this.C;
    }

    public int getCursorWidth() {
        return this.B;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public MovementMethod getDefaultMovementMethod() {
        if (yh0.a == null) {
            yh0.a = new yh0();
        }
        return yh0.a;
    }

    public int getItemCount() {
        return this.b;
    }

    public int getItemHeight() {
        return this.d;
    }

    public int getItemRadius() {
        return this.e;
    }

    @Px
    public int getItemSpacing() {
        return this.f;
    }

    public int getItemWidth() {
        return this.c;
    }

    public ColorStateList getLineColors() {
        return this.i;
    }

    public int getLineWidth() {
        return this.k;
    }

    public String getMaskingChar() {
        return this.H;
    }

    public final void h() {
        if (!(isCursorVisible() && isFocused())) {
            a aVar = this.s;
            if (aVar != null) {
                removeCallbacks(aVar);
                return;
            }
            return;
        }
        if (this.s == null) {
            this.s = new a();
        }
        removeCallbacks(this.s);
        this.z = false;
        postDelayed(this.s, 500L);
    }

    public final void i() {
        if (getText() != null) {
            setSelection(getText().length());
        }
    }

    @Override // android.widget.TextView
    public final boolean isCursorVisible() {
        return this.y;
    }

    public final void j() {
        a aVar = this.s;
        if (aVar != null) {
            if (!aVar.a) {
                OtpView.this.removeCallbacks(aVar);
                aVar.a = true;
            }
            g(false);
        }
    }

    public final void k() {
        RectF rectF = this.m;
        float fAbs = (Math.abs(rectF.width()) / 2.0f) + rectF.left;
        RectF rectF2 = this.m;
        this.p.set(fAbs, (Math.abs(rectF2.height()) / 2.0f) + rectF2.top);
    }

    public final void l() {
        ColorStateList colorStateList = this.i;
        boolean z = false;
        int colorForState = colorStateList != null ? colorStateList.getColorForState(getDrawableState(), 0) : getCurrentTextColor();
        if (colorForState != this.j) {
            this.j = colorForState;
            z = true;
        }
        if (z) {
            invalidate();
        }
    }

    public final void m() {
        float f = ((int) ((getResources().getDisplayMetrics().density * 2.0f) + 0.5f)) * 2;
        this.A = ((float) this.d) - getTextSize() > f ? getTextSize() + f : getTextSize();
    }

    public final void n(int i) {
        float f = this.k / 2.0f;
        int paddingStart = ViewCompat.getPaddingStart(this) + getScrollX();
        int i2 = this.f;
        int i3 = this.c;
        float f2 = ((i2 + i3) * i) + paddingStart + f;
        if (i2 == 0 && i > 0) {
            f2 -= this.k * i;
        }
        float paddingTop = getPaddingTop() + getScrollY() + f;
        this.m.set(f2, paddingTop, (i3 + f2) - this.k, (this.d + paddingTop) - this.k);
    }

    public final void o(int i) {
        boolean z;
        boolean z2;
        if (this.f != 0) {
            z = true;
        } else {
            boolean z3 = i == 0 && i != this.b - 1;
            if (i != this.b - 1 || i == 0) {
                z = z3;
                z2 = false;
                RectF rectF = this.m;
                int i2 = this.e;
                p(rectF, i2, i2, z, z2);
            }
            z = z3;
        }
        z2 = true;
        RectF rectF2 = this.m;
        int i22 = this.e;
        p(rectF2, i22, i22, z, z2);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.s;
        if (aVar != null) {
            aVar.a = false;
            h();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        ColorStateList colorStateList;
        canvas.save();
        this.g.setColor(this.j);
        this.g.setStyle(Paint.Style.STROKE);
        this.g.setStrokeWidth(this.k);
        getPaint().setColor(getCurrentTextColor());
        int length = this.G ? this.b - 1 : getText() != null ? getText().length() : 0;
        int i2 = 0;
        while (i2 < this.b) {
            boolean z5 = isFocused() && length == i2;
            int[] drawableState = null;
            if (i2 < length) {
                drawableState = M;
            } else if (z5) {
                drawableState = L;
            }
            Paint paint = this.g;
            int colorForState = (drawableState == null || (colorStateList = this.i) == null) ? this.j : colorStateList.getColorForState(drawableState, this.j);
            paint.setColor(colorForState);
            n(i2);
            k();
            canvas.save();
            if (this.a == 0) {
                o(i2);
                canvas.clipPath(this.o);
            }
            if (this.E != null) {
                float f = this.k / 2.0f;
                this.E.setBounds(Math.round(this.m.left - f), Math.round(this.m.top - f), Math.round(this.m.right + f), Math.round(this.m.bottom + f));
                if (this.a != 2) {
                    Drawable drawable = this.E;
                    if (drawableState == null) {
                        drawableState = getDrawableState();
                    }
                    drawable.setState(drawableState);
                }
                this.E.draw(canvas);
            }
            canvas.restore();
            if (z5 && this.z) {
                PointF pointF = this.p;
                float f2 = pointF.x;
                float f3 = pointF.y - (this.A / 2.0f);
                int color = this.g.getColor();
                float strokeWidth = this.g.getStrokeWidth();
                this.g.setColor(this.C);
                this.g.setStrokeWidth(this.B);
                canvas.drawLine(f2, f3, f2, f3 + this.A, this.g);
                this.g.setColor(color);
                this.g.setStrokeWidth(strokeWidth);
            }
            int i3 = this.a;
            if (i3 == 0) {
                d(canvas, i2);
            } else if (i3 == 1 && (getText() == null || !this.F || i2 >= getText().length())) {
                if (this.f != 0 || (i = this.b) <= 1) {
                    z = true;
                } else {
                    if (i2 == 0) {
                        z4 = true;
                    } else if (i2 == i - 1) {
                        z = false;
                    } else {
                        z4 = false;
                    }
                    z2 = z4;
                    z3 = false;
                    this.g.setStyle(Paint.Style.FILL);
                    this.g.setStrokeWidth(this.k / 10.0f);
                    float f4 = this.k / 2.0f;
                    RectF rectF = this.n;
                    RectF rectF2 = this.m;
                    float f5 = rectF2.left - f4;
                    float f6 = rectF2.bottom;
                    rectF.set(f5, f6 - f4, rectF2.right + f4, f6 + f4);
                    RectF rectF3 = this.n;
                    float f7 = this.e;
                    p(rectF3, f7, f7, z2, z3);
                    canvas.drawPath(this.o, this.g);
                }
                z2 = z;
                z3 = true;
                this.g.setStyle(Paint.Style.FILL);
                this.g.setStrokeWidth(this.k / 10.0f);
                float f42 = this.k / 2.0f;
                RectF rectF4 = this.n;
                RectF rectF22 = this.m;
                float f52 = rectF22.left - f42;
                float f62 = rectF22.bottom;
                rectF4.set(f52, f62 - f42, rectF22.right + f42, f62 + f42);
                RectF rectF32 = this.n;
                float f72 = this.e;
                p(rectF32, f72, f72, z2, z3);
                canvas.drawPath(this.o, this.g);
            }
            if (this.G) {
                if (getText().length() >= this.b - i2) {
                    c(canvas, i2);
                } else if (!TextUtils.isEmpty(getHint()) && getHint().length() == this.b) {
                    b(canvas, i2);
                }
            } else if (getText().length() > i2) {
                c(canvas, i2);
            } else if (!TextUtils.isEmpty(getHint()) && getHint().length() == this.b) {
                b(canvas, i2);
            }
            i2++;
        }
        if (isFocused() && getText() != null && getText().length() != this.b && this.a == 0) {
            int length2 = getText().length();
            n(length2);
            k();
            o(length2);
            Paint paint2 = this.g;
            int[] iArr = L;
            ColorStateList colorStateList2 = this.i;
            paint2.setColor(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.j) : this.j);
            d(canvas, length2);
        }
        canvas.restore();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z) {
            i();
            h();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.d;
        if (mode != 1073741824) {
            int i4 = this.b;
            size = ViewCompat.getPaddingStart(this) + ViewCompat.getPaddingEnd(this) + (i4 * this.c) + ((i4 - 1) * this.f);
            if (this.f == 0) {
                size -= (this.b - 1) * this.k;
            }
        }
        if (mode2 != 1073741824) {
            size2 = getPaddingTop() + i3 + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onScreenStateChanged(int i) {
        super.onScreenStateChanged(i);
        if (i != 1) {
            if (i == 0) {
                j();
            }
        } else {
            a aVar = this.s;
            if (aVar != null) {
                aVar.a = false;
                h();
            }
        }
    }

    @Override // android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (getText() == null || i2 == getText().length()) {
            return;
        }
        i();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ValueAnimator valueAnimator;
        zb2 zb2Var;
        if (i != charSequence.length()) {
            i();
        }
        if (charSequence.length() == this.b && (zb2Var = this.J) != null) {
            charSequence.toString();
            zb2Var.a();
        }
        h();
        if (this.r) {
            if (!(i3 - i2 > 0) || (valueAnimator = this.q) == null) {
                return;
            }
            valueAnimator.end();
            this.q.start();
        }
    }

    public final void p(RectF rectF, float f, float f2, boolean z, boolean z2) {
        this.o.reset();
        float f3 = rectF.left;
        float f4 = rectF.top;
        float f5 = (rectF.right - f3) - (f * 2.0f);
        float f6 = (rectF.bottom - f4) - (2.0f * f2);
        this.o.moveTo(f3, f4 + f2);
        if (z) {
            float f7 = -f2;
            this.o.rQuadTo(0.0f, f7, f, f7);
        } else {
            this.o.rLineTo(0.0f, -f2);
            this.o.rLineTo(f, 0.0f);
        }
        this.o.rLineTo(f5, 0.0f);
        if (z2) {
            this.o.rQuadTo(f, 0.0f, f, f2);
        } else {
            this.o.rLineTo(f, 0.0f);
            this.o.rLineTo(0.0f, f2);
        }
        this.o.rLineTo(0.0f, f6);
        if (z2) {
            this.o.rQuadTo(0.0f, f2, -f, f2);
        } else {
            this.o.rLineTo(0.0f, f2);
            this.o.rLineTo(-f, 0.0f);
        }
        this.o.rLineTo(-f5, 0.0f);
        if (z) {
            float f8 = -f;
            this.o.rQuadTo(f8, 0.0f, f8, -f2);
        } else {
            this.o.rLineTo(-f, 0.0f);
            this.o.rLineTo(0.0f, -f2);
        }
        this.o.rLineTo(0.0f, -f6);
        this.o.close();
    }

    public void setAnimationEnable(boolean z) {
        this.r = z;
    }

    public void setCursorColor(@ColorInt int i) {
        this.C = i;
        if (isCursorVisible()) {
            g(true);
        }
    }

    @Override // android.widget.TextView
    public void setCursorVisible(boolean z) {
        if (this.y != z) {
            this.y = z;
            g(z);
            h();
        }
    }

    public void setCursorWidth(@Px int i) {
        this.B = i;
        if (isCursorVisible()) {
            g(true);
        }
    }

    public void setHideLineWhenFilled(boolean z) {
        this.F = z;
    }

    public void setItemBackground(Drawable drawable) {
        this.D = 0;
        this.E = drawable;
        invalidate();
    }

    public void setItemBackgroundColor(@ColorInt int i) {
        Drawable drawable = this.E;
        if (!(drawable instanceof ColorDrawable)) {
            setItemBackground(new ColorDrawable(i));
        } else {
            ((ColorDrawable) drawable.mutate()).setColor(i);
            this.D = 0;
        }
    }

    public void setItemBackgroundResources(@DrawableRes int i) {
        if (i == 0 || this.D == i) {
            Drawable drawable = ResourcesCompat.getDrawable(getResources(), i, getContext().getTheme());
            this.E = drawable;
            setItemBackground(drawable);
            this.D = i;
        }
    }

    public void setItemCount(int i) {
        this.b = i;
        setMaxLength(i);
        requestLayout();
    }

    public void setItemHeight(@Px int i) {
        this.d = i;
        m();
        requestLayout();
    }

    public void setItemRadius(@Px int i) {
        this.e = i;
        a();
        requestLayout();
    }

    public void setItemSpacing(@Px int i) {
        this.f = i;
        requestLayout();
    }

    public void setItemWidth(@Px int i) {
        this.c = i;
        a();
        requestLayout();
    }

    public void setLineColor(@ColorInt int i) {
        this.i = ColorStateList.valueOf(i);
        l();
    }

    public void setLineWidth(@Px int i) {
        this.k = i;
        a();
        requestLayout();
    }

    public void setMaskingChar(String str) {
        this.H = str;
        requestLayout();
    }

    public void setOtpCompletionListener(zb2 zb2Var) {
        this.J = zb2Var;
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        m();
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        super.setTypeface(typeface, i);
    }

    public OtpView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        TextPaint textPaint = new TextPaint();
        this.h = textPaint;
        this.j = ViewCompat.MEASURED_STATE_MASK;
        this.l = new Rect();
        this.m = new RectF();
        this.n = new RectF();
        this.o = new Path();
        this.p = new PointF();
        this.r = false;
        this.I = false;
        Resources resources = getResources();
        Paint paint = new Paint(1);
        this.g = paint;
        paint.setStyle(Paint.Style.STROKE);
        textPaint.set(getPaint());
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, fm1.l, i, 0);
        this.a = typedArrayObtainStyledAttributes.getInt(16, 2);
        this.b = typedArrayObtainStyledAttributes.getInt(6, 4);
        this.d = (int) typedArrayObtainStyledAttributes.getDimension(7, resources.getDimensionPixelSize(ir.mservices.mybook.R.dimen.otp_view_item_size));
        this.c = (int) typedArrayObtainStyledAttributes.getDimension(10, resources.getDimensionPixelSize(ir.mservices.mybook.R.dimen.otp_view_item_size));
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, resources.getDimensionPixelSize(ir.mservices.mybook.R.dimen.otp_view_item_spacing));
        this.e = (int) typedArrayObtainStyledAttributes.getDimension(8, 0.0f);
        this.k = (int) typedArrayObtainStyledAttributes.getDimension(12, resources.getDimensionPixelSize(ir.mservices.mybook.R.dimen.otp_view_item_line_width));
        this.i = typedArrayObtainStyledAttributes.getColorStateList(11);
        this.y = typedArrayObtainStyledAttributes.getBoolean(1, true);
        this.C = typedArrayObtainStyledAttributes.getColor(3, getCurrentTextColor());
        this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, resources.getDimensionPixelSize(ir.mservices.mybook.R.dimen.otp_view_cursor_width));
        this.E = typedArrayObtainStyledAttributes.getDrawable(0);
        this.F = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.G = typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.H = typedArrayObtainStyledAttributes.getString(13);
        this.I = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        ColorStateList colorStateList = this.i;
        if (colorStateList != null) {
            this.j = colorStateList.getDefaultColor();
        }
        m();
        a();
        setMaxLength(this.b);
        paint.setStrokeWidth(this.k);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.5f, 1.0f);
        this.q = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(150L);
        this.q.setInterpolator(new DecelerateInterpolator());
        this.q.addUpdateListener(new md2(this));
        setTextIsSelectable(false);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        super.setTypeface(typeface);
        TextPaint textPaint = this.h;
        if (textPaint != null) {
            textPaint.set(getPaint());
        }
    }

    public void setLineColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.i = colorStateList;
            l();
            return;
        }
        throw new IllegalArgumentException("Color cannot be null");
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        m();
    }
}
