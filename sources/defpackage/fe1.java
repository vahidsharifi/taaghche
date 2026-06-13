package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.ViewConfiguration;
import android.widget.HorizontalScrollView;
import androidx.annotation.NonNull;
import carbon.animation.AnimatedColorStateList;

/* JADX INFO: loaded from: classes.dex */
public class fe1 extends HorizontalScrollView implements nl3 {
    public static int[] o = {5, 6, 1, 2, 0};
    public int a;
    public ep0 b;
    public ep0 c;
    public boolean d;
    public float e;
    public int f;
    public long g;
    public ColorStateList h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public PorterDuff.Mode k;
    public boolean l;
    public ValueAnimator.AnimatorUpdateListener m;
    public ValueAnimator.AnimatorUpdateListener n;

    public fe1(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.B, R.attr.horizontalScrollViewStyle, 4), attributeSet);
        this.d = true;
        this.g = 0L;
        this.m = new ev(this, 4);
        this.n = new dv(this, 5);
        a(attributeSet, R.attr.horizontalScrollViewStyle);
    }

    public final void a(AttributeSet attributeSet, int i) {
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.B, i, ir.mservices.mybook.R.style.carbon_HorizontalScrollView);
        for (int i2 = 0; i2 < typedArrayObtainStyledAttributes.getIndexCount(); i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 3) {
                setOverScrollMode(typedArrayObtainStyledAttributes.getInt(index, 0));
            }
        }
        hv.t(this, typedArrayObtainStyledAttributes, o);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
    }

    public final void b() {
        if (getBackground() == null) {
            return;
        }
        ColorStateList colorStateList = this.j;
        if (colorStateList == null || this.k == null) {
            getBackground().setColorFilter(null);
        } else {
            getBackground().setColorFilter(new PorterDuffColorFilter(colorStateList.getColorForState(getDrawableState(), this.j.getDefaultColor()), this.i));
        }
    }

    public final void c() {
        ColorStateList colorStateList = this.h;
        if (colorStateList == null) {
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), this.h.getDefaultColor());
        ep0 ep0Var = this.b;
        if (ep0Var != null) {
            ep0Var.f(colorForState);
        }
        ep0 ep0Var2 = this.c;
        if (ep0Var2 != null) {
            ep0Var2.f(colorForState);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c4  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fe1.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.b != null) {
            int scrollX = getScrollX();
            if (!this.b.b()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), Math.min(0, scrollX));
                this.b.g(height, getWidth());
                if (this.b.a(canvas)) {
                    postInvalidate();
                }
                canvas.restoreToCount(iSave);
            }
            if (this.c.b()) {
                return;
            }
            int iSave2 = canvas.save();
            int width = getWidth();
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            canvas.rotate(90.0f);
            canvas.translate(-getPaddingTop(), -(Math.max(computeHorizontalScrollRange() - getWidth(), scrollX) + width));
            this.c.g(height2, width);
            if (this.c.a(canvas)) {
                postInvalidate();
            }
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        c();
    }

    @Override // defpackage.nl3
    public ColorStateList getBackgroundTint() {
        return this.j;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.k;
    }

    public ColorStateList getTint() {
        return this.h;
    }

    public PorterDuff.Mode getTintMode() {
        return this.i;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.d || this.b == null) {
            return;
        }
        int iComputeHorizontalScrollRange = computeHorizontalScrollRange() - getWidth();
        int i5 = this.f;
        boolean z = true;
        if (i5 != 0 && (i5 != 1 || iComputeHorizontalScrollRange <= 0)) {
            z = false;
        }
        if (z) {
            int i6 = i - i3;
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i7 = (int) ((i6 * 1000.0f) / (jCurrentTimeMillis - this.g));
            if (computeHorizontalScrollOffset() == 0 && i6 < 0) {
                this.b.c(-i7);
            } else if (computeHorizontalScrollOffset() == iComputeHorizontalScrollRange && i6 > 0) {
                this.c.c(i7);
            }
            this.g = jCurrentTimeMillis;
        }
    }

    @Override // defpackage.nl3
    public void setAnimateColorChangesEnabled(boolean z) {
        this.l = z;
        ColorStateList colorStateList = this.h;
        if (colorStateList != null && !(colorStateList instanceof AnimatedColorStateList)) {
            setTintList(AnimatedColorStateList.a(colorStateList, this.m));
        }
        ColorStateList colorStateList2 = this.j;
        if (colorStateList2 == null || (colorStateList2 instanceof AnimatedColorStateList)) {
            return;
        }
        setBackgroundTintList(AnimatedColorStateList.a(colorStateList2, this.n));
    }

    public void setBackgroundTint(int i) {
        setBackgroundTintList(ColorStateList.valueOf(i));
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.l && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.n);
        }
        this.j = colorStateList;
        b();
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.k = mode;
        b();
    }

    @Override // android.view.View
    public void setOverScrollMode(int i) {
        if (i == 2) {
            this.b = null;
            this.c = null;
        } else if (this.b == null) {
            getContext();
            this.b = new ep0();
            this.c = new ep0();
            c();
        }
        super.setOverScrollMode(2);
        this.f = i;
    }

    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // defpackage.nl3
    public void setTintList(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = null;
        } else if (this.l && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.m);
        }
        this.h = colorStateList;
        c();
    }

    @Override // defpackage.nl3
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.i = mode;
        c();
    }

    public fe1(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.B, i, 4), attributeSet, i);
        this.d = true;
        this.g = 0L;
        this.m = new fv(this, 4);
        this.n = new gv(this, 3);
        a(attributeSet, i);
    }
}
