package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.ViewPager;
import carbon.animation.AnimatedColorStateList;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class yu3 extends ViewPager implements nl3 {
    public static int[] p = {5, 6, 1, 2, 0};
    public int a;
    public ep0 b;
    public ep0 c;
    public boolean d;
    public float e;
    public int f;
    public final a g;
    public List<ViewPager.OnPageChangeListener> h;
    public ColorStateList i;
    public PorterDuff.Mode j;
    public ColorStateList k;
    public PorterDuff.Mode l;
    public boolean m;
    public ValueAnimator.AnimatorUpdateListener n;
    public ValueAnimator.AnimatorUpdateListener o;

    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener>] */
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
            Iterator it = yu3.this.h.iterator();
            while (it.hasNext()) {
                ((ViewPager.OnPageChangeListener) it.next()).onPageScrollStateChanged(i);
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener>] */
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
            Iterator it = yu3.this.h.iterator();
            while (it.hasNext()) {
                ((ViewPager.OnPageChangeListener) it.next()).onPageScrolled(i, f, i2);
            }
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener>] */
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            Iterator it = yu3.this.h.iterator();
            while (it.hasNext()) {
                ((ViewPager.OnPageChangeListener) it.next()).onPageSelected(i);
            }
        }
    }

    public yu3(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.X, R.attr.carbon_viewPagerStyle, 4), attributeSet);
        this.d = true;
        this.g = new a();
        this.h = new ArrayList();
        this.n = new xu3(this, 0);
        this.o = new y5(this, 1);
        a(attributeSet, R.attr.carbon_viewPagerStyle);
    }

    private int getScrollRange() {
        if (getChildCount() == 0) {
            return getWidth();
        }
        if (getChildCount() <= 0 || getAdapter() == null) {
            return 0;
        }
        if (getCurrentItem() == getAdapter().getCount() - 1) {
            return Math.max(0, getChildAt(getChildCount() - 1).getRight() - ((getWidth() - getPaddingRight()) - getPaddingLeft()));
        }
        return Integer.MAX_VALUE;
    }

    public final void a(AttributeSet attributeSet, int i) {
        super.setOnPageChangeListener(this.g);
        this.a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.X, i, R.style.carbon_ViewPager);
        for (int i2 = 0; i2 < typedArrayObtainStyledAttributes.getIndexCount(); i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 3) {
                setOverScrollMode(typedArrayObtainStyledAttributes.getInt(index, 0));
            }
        }
        hv.t(this, typedArrayObtainStyledAttributes, p);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener>] */
    @Override // androidx.viewpager.widget.ViewPager
    public final void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.h.add(onPageChangeListener);
    }

    public final void b() {
        if (getBackground() == null) {
            return;
        }
        ColorStateList colorStateList = this.k;
        if (colorStateList == null || this.l == null) {
            getBackground().setColorFilter(null);
        } else {
            getBackground().setColorFilter(new PorterDuffColorFilter(colorStateList.getColorForState(getDrawableState(), this.k.getDefaultColor()), this.j));
        }
    }

    public final void c() {
        ColorStateList colorStateList = this.i;
        if (colorStateList == null) {
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), this.i.getDefaultColor());
        ep0 ep0Var = this.b;
        if (ep0Var != null) {
            ep0Var.f(colorForState);
        }
        ep0 ep0Var2 = this.c;
        if (ep0Var2 != null) {
            ep0Var2.f(colorForState);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00bf  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu3.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final void draw(Canvas canvas) {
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
            canvas.translate(-getPaddingTop(), -(Math.max(getScrollRange(), scrollX) + width));
            this.c.g(height2, width);
            if (this.c.a(canvas)) {
                postInvalidate();
            }
            canvas.restoreToCount(iSave2);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        c();
    }

    @Override // defpackage.nl3
    public ColorStateList getBackgroundTint() {
        return this.k;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.l;
    }

    public ColorStateList getTint() {
        return this.i;
    }

    public PorterDuff.Mode getTintMode() {
        return this.j;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<androidx.viewpager.widget.ViewPager$OnPageChangeListener>] */
    @Override // androidx.viewpager.widget.ViewPager
    public final void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.h.remove(onPageChangeListener);
    }

    @Override // defpackage.nl3
    public void setAnimateColorChangesEnabled(boolean z) {
        this.m = z;
        ColorStateList colorStateList = this.i;
        if (colorStateList != null && !(colorStateList instanceof AnimatedColorStateList)) {
            setTintList(AnimatedColorStateList.a(colorStateList, this.n));
        }
        ColorStateList colorStateList2 = this.k;
        if (colorStateList2 == null || (colorStateList2 instanceof AnimatedColorStateList)) {
            return;
        }
        setBackgroundTintList(AnimatedColorStateList.a(colorStateList2, this.o));
    }

    public void setBackgroundTint(int i) {
        setBackgroundTintList(ColorStateList.valueOf(i));
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.m && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.o);
        }
        this.k = colorStateList;
        b();
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.l = mode;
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
        } else if (this.m && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.n);
        }
        this.i = colorStateList;
        c();
    }

    @Override // defpackage.nl3
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.j = mode;
        c();
    }

    public yu3(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.X, i, 4), attributeSet);
        this.d = true;
        this.g = new a();
        this.h = new ArrayList();
        this.n = new tt3(this, 2);
        this.o = new l6(this, 2);
        a(attributeSet, i);
    }
}
