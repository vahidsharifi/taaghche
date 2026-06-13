package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import carbon.animation.AnimatedColorStateList;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class bv3 extends View implements nl3 {
    public static int[] o = {4, 5, 1, 2, 0};
    public yu3 a;
    public Paint b;
    public float c;
    public int d;
    public DecelerateInterpolator e;
    public ValueAnimator f;
    public a g;
    public ColorStateList h;
    public PorterDuff.Mode i;
    public ColorStateList j;
    public PorterDuff.Mode k;
    public boolean l;
    public ValueAnimator.AnimatorUpdateListener m;
    public ValueAnimator.AnimatorUpdateListener n;

    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
            int iRound = Math.round(i + f);
            bv3 bv3Var = bv3.this;
            if (iRound != bv3Var.d) {
                ValueAnimator valueAnimator = bv3Var.f;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                bv3 bv3Var2 = bv3.this;
                bv3Var2.f = ValueAnimator.ofFloat(bv3Var2.c, iRound);
                bv3.this.f.setDuration(200L);
                bv3 bv3Var3 = bv3.this;
                if (iRound > bv3Var3.d) {
                    bv3Var3.f.setStartDelay(100L);
                }
                bv3 bv3Var4 = bv3.this;
                bv3Var4.f.setInterpolator(bv3Var4.e);
                bv3.this.f.addUpdateListener(new ev(this, 6));
                bv3.this.f.start();
                bv3.this.d = iRound;
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
        }
    }

    public bv3(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.Y, R.attr.carbon_viewPagerIndicatorStyle, 3), attributeSet, R.attr.carbon_viewPagerIndicatorStyle);
        this.b = new Paint(1);
        this.c = 0.0f;
        this.d = 0;
        this.e = new DecelerateInterpolator();
        this.g = new a();
        this.m = new o23(this, 1);
        this.n = new fe2(this, 2);
        a(attributeSet, R.attr.carbon_viewPagerIndicatorStyle);
    }

    public final void a(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.Y, i, R.style.carbon_ViewPagerIndicator);
        hv.t(this, typedArrayObtainStyledAttributes, o);
        typedArrayObtainStyledAttributes.recycle();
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
        colorStateList.getColorForState(getDrawableState(), this.h.getDefaultColor());
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        yu3 yu3Var = this.a;
        int count = (yu3Var == null || yu3Var.getAdapter() == null) ? 5 : this.a.getAdapter().getCount();
        this.b.setStyle(Paint.Style.STROKE);
        float height = (getHeight() / 2.0f) - 1.0f;
        if (count <= 1) {
            this.b.setColor(getTint().getColorForState(new int[android.R.attr.state_selected], getTint().getDefaultColor()));
            this.b.setStyle(Paint.Style.FILL);
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, height, this.b);
            return;
        }
        ColorStateList tint = getTint();
        int[] iArr = new int[1];
        iArr[0] = isEnabled() ? android.R.attr.state_enabled : -16842910;
        this.b.setColor(tint.getColorForState(iArr, getTint().getDefaultColor()));
        for (int i = 0; i < count; i++) {
            canvas.drawCircle((getHeight() / 2.0f) + (((getWidth() - getHeight()) * i) / (count - 1)), getHeight() / 2.0f, height, this.b);
        }
        this.b.setStyle(Paint.Style.FILL);
        this.b.setColor(getTint().getColorForState(isEnabled() ? new int[]{android.R.attr.state_selected, android.R.attr.state_enabled} : new int[]{-16842913}, getTint().getDefaultColor()));
        float f = this.c;
        double d = f;
        double dFloor = Math.floor(f);
        Double.isNaN(d);
        float f2 = (float) (d - dFloor);
        this.b.setAlpha((int) ((1.0f - f2) * Color.alpha(r5)));
        double height2 = getHeight() / 2.0f;
        double width = getWidth() - getHeight();
        double dFloor2 = Math.floor(this.c);
        Double.isNaN(width);
        double d2 = count - 1;
        Double.isNaN(d2);
        Double.isNaN(height2);
        canvas.drawCircle((float) (((dFloor2 * width) / d2) + height2), getHeight() / 2.0f, height, this.b);
        this.b.setAlpha((int) (f2 * Color.alpha(r5)));
        double height3 = getHeight() / 2.0f;
        double width2 = getWidth() - getHeight();
        double dCeil = Math.ceil(this.c);
        Double.isNaN(width2);
        Double.isNaN(d2);
        Double.isNaN(height3);
        canvas.drawCircle((float) (((dCeil * width2) / d2) + height3), getHeight() / 2.0f, height, this.b);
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

    public yu3 getViewPager() {
        return this.a;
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
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        this.k = mode;
        b();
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

    public void setViewPager(yu3 yu3Var) {
        if (yu3Var != null) {
            yu3Var.removeOnPageChangeListener(this.g);
        }
        this.a = yu3Var;
        if (yu3Var != null) {
            yu3Var.addOnPageChangeListener(this.g);
        }
    }

    public bv3(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.Y, i, 3), attributeSet, i);
        this.b = new Paint(1);
        this.c = 0.0f;
        this.d = 0;
        this.e = new DecelerateInterpolator();
        this.g = new a();
        this.m = new m6(this, 3);
        this.n = new cv(this, 5);
        a(attributeSet, i);
    }
}
