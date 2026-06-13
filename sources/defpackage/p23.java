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
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.core.view.NestedScrollingParent;
import carbon.animation.AnimatedColorStateList;

/* JADX INFO: loaded from: classes.dex */
public class p23 extends ScrollView implements nl3, NestedScrollingParent {
    public static int[] o = {8, 9, 1, 2, 0};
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

    public p23(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.Q, R.attr.scrollViewStyle, 7), attributeSet);
        this.d = true;
        this.g = 0L;
        this.m = new m6(this, 2);
        this.n = new cv(this, 4);
        a(attributeSet, R.attr.scrollViewStyle);
    }

    public final void a(AttributeSet attributeSet, int i) {
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.Q, i, ir.mservices.mybook.R.style.carbon_ScrollView);
        for (int i2 = 0; i2 < typedArrayObtainStyledAttributes.getIndexCount(); i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 6) {
                setOverScrollMode(typedArrayObtainStyledAttributes.getInt(index, 0));
            }
        }
        hv.t(this, typedArrayObtainStyledAttributes, o);
        typedArrayObtainStyledAttributes.recycle();
        setClipToPadding(false);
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

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(@NonNull Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.b != null) {
            int scrollY = getScrollY();
            if (!this.b.b()) {
                int iSave = canvas.save();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), Math.min(0, scrollY));
                this.b.g(width, getHeight());
                if (this.b.a(canvas)) {
                    invalidate();
                }
                canvas.restoreToCount(iSave);
            }
            if (this.c.b()) {
                return;
            }
            int iSave2 = canvas.save();
            int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int height = getHeight();
            canvas.translate(getPaddingLeft() + (-width2), Math.max(computeVerticalScrollRange() - getHeight(), scrollY) + height);
            canvas.rotate(180.0f, width2, 0.0f);
            this.c.g(width2, height);
            if (this.c.a(canvas)) {
                invalidate();
            }
            canvas.restoreToCount(iSave2);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p23.dispatchTouchEvent(android.view.MotionEvent):boolean");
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
        int iComputeVerticalScrollRange = computeVerticalScrollRange() - getHeight();
        int i5 = this.f;
        boolean z = true;
        if (i5 != 0 && (i5 != 1 || iComputeVerticalScrollRange <= 0)) {
            z = false;
        }
        if (z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i6 = i2 - i4;
            int i7 = (int) ((i6 * 1000.0f) / (jCurrentTimeMillis - this.g));
            if (computeVerticalScrollOffset() == 0 && i6 < 0) {
                this.b.c(-i7);
            } else if (computeVerticalScrollOffset() == iComputeVerticalScrollRange && i6 > 0) {
                this.c.c(i7);
            }
            this.g = jCurrentTimeMillis;
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused) {
            return true;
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

    public p23(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.Q, i, 7), attributeSet, i);
        this.d = true;
        this.g = 0L;
        this.m = new o23(this, 0);
        this.n = new fe2(this, 1);
        a(attributeSet, i);
    }
}
