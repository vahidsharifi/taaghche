package carbon.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import carbon.animation.AnimatedColorStateList;
import carbon.widget.PagerTabStrip;
import defpackage.dv;
import defpackage.fe2;
import defpackage.fv;
import defpackage.gv;
import defpackage.h6;
import defpackage.h61;
import defpackage.hv;
import defpackage.m6;
import defpackage.nl3;
import defpackage.qs;
import defpackage.vi3;
import defpackage.yu3;
import ir.mservices.mybook.R;

/* JADX INFO: loaded from: classes.dex */
public class PagerTabStrip extends HorizontalScrollView implements nl3 {
    public static int[] y = {6, 7, 1, 2, 0};
    public yu3 a;
    public Paint b;
    public android.widget.LinearLayout c;
    public float d;
    public int e;
    public float f;
    public float g;
    public DecelerateInterpolator h;
    public ValueAnimator i;
    public ValueAnimator j;
    public a k;
    public vi3 l;
    public ColorStateList m;
    public PorterDuff.Mode n;
    public ColorStateList o;
    public PorterDuff.Mode p;
    public boolean q;
    public ValueAnimator.AnimatorUpdateListener r;
    public ValueAnimator.AnimatorUpdateListener s;

    public class a implements ViewPager.OnPageChangeListener {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
            View childAt;
            int iRound = Math.round(i + f);
            PagerTabStrip pagerTabStrip = PagerTabStrip.this;
            if (iRound == pagerTabStrip.e || (childAt = pagerTabStrip.c.getChildAt(iRound)) == null) {
                return;
            }
            ValueAnimator valueAnimator = PagerTabStrip.this.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = PagerTabStrip.this.j;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
            PagerTabStrip pagerTabStrip2 = PagerTabStrip.this;
            pagerTabStrip2.i = ValueAnimator.ofFloat(pagerTabStrip2.d, childAt.getLeft());
            PagerTabStrip.this.i.setDuration(200L);
            PagerTabStrip pagerTabStrip3 = PagerTabStrip.this;
            if (iRound > pagerTabStrip3.e) {
                pagerTabStrip3.i.setStartDelay(100L);
            }
            PagerTabStrip pagerTabStrip4 = PagerTabStrip.this;
            pagerTabStrip4.i.setInterpolator(pagerTabStrip4.h);
            PagerTabStrip.this.i.addUpdateListener(new gv(this, 4));
            PagerTabStrip.this.i.start();
            PagerTabStrip pagerTabStrip5 = PagerTabStrip.this;
            pagerTabStrip5.j = ValueAnimator.ofFloat(pagerTabStrip5.f, childAt.getRight());
            PagerTabStrip.this.j.setDuration(200L);
            PagerTabStrip pagerTabStrip6 = PagerTabStrip.this;
            if (iRound < pagerTabStrip6.e) {
                pagerTabStrip6.j.setStartDelay(100L);
            }
            PagerTabStrip pagerTabStrip7 = PagerTabStrip.this;
            pagerTabStrip7.j.setInterpolator(pagerTabStrip7.h);
            PagerTabStrip.this.j.addUpdateListener(new qs(this, 3));
            PagerTabStrip.this.j.start();
            PagerTabStrip.this.setSelectedPage(iRound);
            PagerTabStrip pagerTabStrip8 = PagerTabStrip.this;
            if (pagerTabStrip8.c.getChildAt(pagerTabStrip8.e).getLeft() - PagerTabStrip.this.getScrollX() < 0) {
                PagerTabStrip pagerTabStrip9 = PagerTabStrip.this;
                pagerTabStrip9.smoothScrollTo(pagerTabStrip9.c.getChildAt(pagerTabStrip9.e).getLeft(), 0);
                return;
            }
            PagerTabStrip pagerTabStrip10 = PagerTabStrip.this;
            if (pagerTabStrip10.c.getChildAt(pagerTabStrip10.e).getRight() - PagerTabStrip.this.getScrollX() > PagerTabStrip.this.getWidth()) {
                PagerTabStrip pagerTabStrip11 = PagerTabStrip.this;
                pagerTabStrip11.smoothScrollTo(pagerTabStrip11.c.getChildAt(pagerTabStrip11.e).getRight() - PagerTabStrip.this.getWidth(), 0);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ SavedState a;

        public b(SavedState savedState) {
            this.a = savedState;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PagerTabStrip.this.setScrollX(this.a.b);
        }
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.I, R.attr.carbon_pagerTabStripStyle, 5), attributeSet, R.attr.carbon_pagerTabStripStyle);
        this.b = new Paint(1);
        this.d = 0.0f;
        this.e = 0;
        this.f = 0.0f;
        this.h = new DecelerateInterpolator();
        this.k = new a();
        this.r = new dv(this, 6);
        this.s = new fv(this, 5);
        a(attributeSet, R.attr.carbon_pagerTabStripStyle);
    }

    public final void a(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.I, i, R.style.carbon_PagerTabStrip);
        setIndicatorHeight(typedArrayObtainStyledAttributes.getDimension(4, 2.0f));
        setFixed(typedArrayObtainStyledAttributes.getBoolean(3, true));
        hv.t(this, typedArrayObtainStyledAttributes, y);
        typedArrayObtainStyledAttributes.recycle();
        setHorizontalFadingEdgeEnabled(false);
        setHorizontalScrollBarEnabled(false);
        android.widget.LinearLayout linearLayout = new android.widget.LinearLayout(getContext());
        this.c = linearLayout;
        addView(linearLayout, -1, -1);
        b();
    }

    public final void b() {
        this.c.removeAllViews();
        yu3 yu3Var = this.a;
        if (yu3Var == null) {
            return;
        }
        PagerAdapter adapter = yu3Var.getAdapter();
        if (this.a.getAdapter() == null) {
            return;
        }
        if (this.l == null) {
            this.l = new h6(this);
        }
        final int i = 0;
        while (i < adapter.getCount()) {
            PagerTabStrip pagerTabStrip = (PagerTabStrip) ((h6) this.l).a;
            View viewInflate = View.inflate(pagerTabStrip.getContext(), R.layout.carbon_tab, null);
            ((TextView) viewInflate.findViewById(R.id.carbon_tabText)).setText(pagerTabStrip.getViewPager().getAdapter().getPageTitle(i).toString().toUpperCase());
            this.c.addView(viewInflate, new LinearLayout.LayoutParams(0, -1, 1.0f));
            viewInflate.setSelected(i == 0);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: ge2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PagerTabStrip pagerTabStrip2 = this.a;
                    pagerTabStrip2.a.setCurrentItem(i);
                }
            });
            i++;
        }
    }

    public final void c() {
        if (getBackground() == null) {
            return;
        }
        ColorStateList colorStateList = this.o;
        if (colorStateList == null || this.p == null) {
            getBackground().setColorFilter(null);
        } else {
            getBackground().setColorFilter(new PorterDuffColorFilter(colorStateList.getColorForState(getDrawableState(), this.o.getDefaultColor()), this.n));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        super.dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        super.dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.c.getChildCount() == 0) {
            return;
        }
        if (this.d == this.f) {
            this.f = this.c.getChildAt(this.e).getWidth();
        }
        this.b.setColor(getTint().getColorForState(getDrawableState(), getTint().getDefaultColor()));
        canvas.drawRect(this.d, getHeight() - this.g, this.f, getHeight(), this.b);
    }

    @Override // defpackage.nl3
    public ColorStateList getBackgroundTint() {
        return this.o;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.p;
    }

    public float getIndicatorHeight() {
        return this.g;
    }

    public ColorStateList getTint() {
        return this.m;
    }

    public PorterDuff.Mode getTintMode() {
        return this.n;
    }

    public yu3 getViewPager() {
        return this.a;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setSelectedPage(savedState.a);
        this.d = savedState.c;
        this.f = savedState.d;
        post(new b(savedState));
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.e, getScrollX(), this.d, this.f);
    }

    @Override // defpackage.nl3
    public void setAnimateColorChangesEnabled(boolean z) {
        this.q = z;
        ColorStateList colorStateList = this.m;
        if (colorStateList != null && !(colorStateList instanceof AnimatedColorStateList)) {
            setTintList(AnimatedColorStateList.a(colorStateList, this.r));
        }
        ColorStateList colorStateList2 = this.o;
        if (colorStateList2 == null || (colorStateList2 instanceof AnimatedColorStateList)) {
            return;
        }
        setBackgroundTintList(AnimatedColorStateList.a(colorStateList2, this.s));
    }

    public void setBackgroundTint(int i) {
        setBackgroundTintList(ColorStateList.valueOf(i));
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.q && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.s);
        }
        this.o = colorStateList;
        c();
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        this.p = mode;
        c();
    }

    public void setFixed(boolean z) {
        setFillViewport(z);
    }

    public void setIndicatorHeight(float f) {
        this.g = f;
        postInvalidate();
    }

    public void setSelectedPage(int i) {
        if (this.a == null) {
            return;
        }
        int childCount = this.c.getChildCount();
        int i2 = this.e;
        if (childCount > i2) {
            this.c.getChildAt(i2).setSelected(false);
        }
        this.e = i;
        int childCount2 = this.c.getChildCount();
        int i3 = this.e;
        if (childCount2 > i3) {
            this.c.getChildAt(i3).setSelected(true);
        }
    }

    public void setTabBuilder(vi3 vi3Var) {
        this.l = vi3Var;
        b();
    }

    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // defpackage.nl3
    public void setTintList(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = null;
        } else if (this.q && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.r);
        }
        this.m = colorStateList;
    }

    @Override // defpackage.nl3
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.n = mode;
    }

    public void setViewPager(yu3 yu3Var) {
        if (yu3Var != null) {
            yu3Var.removeOnPageChangeListener(this.k);
        }
        this.a = yu3Var;
        if (yu3Var != null) {
            yu3Var.addOnPageChangeListener(this.k);
        }
        b();
    }

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public final int a;
        public final int b;
        public final float c;
        public final float d;

        public static class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable, int i, int i2, float f, float f2) {
            super(parcelable);
            this.a = i;
            this.b = i2;
            this.c = f;
            this.d = f2;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeFloat(this.c);
            parcel.writeFloat(this.d);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readFloat();
            this.d = parcel.readFloat();
        }
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.I, i, 5), attributeSet, i);
        this.b = new Paint(1);
        this.d = 0.0f;
        this.e = 0;
        this.f = 0.0f;
        this.h = new DecelerateInterpolator();
        this.k = new a();
        this.r = new fe2(this, 0);
        this.s = new m6(this, 1);
        a(attributeSet, i);
    }
}
