package ir.mservices.presentation.views;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;
import defpackage.ad0;
import defpackage.b21;
import defpackage.ee2;
import defpackage.fm1;
import defpackage.qk2;
import defpackage.tf3;
import ir.mservices.presentation.TextView;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class PagerSlidingTabStrip extends HorizontalScrollView {
    public static final int[] P = {R.attr.textSize, R.attr.textColor};
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public Typeface H;
    public int I;
    public int J;
    public int K;
    public Locale L;
    public boolean M;
    public int N;
    public int O;
    public LinearLayout.LayoutParams a;
    public LinearLayout.LayoutParams b;
    public final d c;
    public ViewPager.OnPageChangeListener d;
    public LinearLayout e;
    public ViewPager f;
    public int g;
    public int h;
    public float i;
    public Paint j;
    public Paint k;
    public Paint l;
    public Paint m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public boolean s;
    public int y;
    public int z;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;

        public class a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt();
        }
    }

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PagerSlidingTabStrip.this.f.setCurrentItem(this.a);
        }
    }

    public interface b {
        String a();
    }

    public interface c {
        int a();
    }

    public class d implements ViewPager.OnPageChangeListener {
        public d() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
            if (i == 0) {
                PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
                PagerSlidingTabStrip.a(pagerSlidingTabStrip, pagerSlidingTabStrip.f.getCurrentItem(), 0);
            }
            ViewPager.OnPageChangeListener onPageChangeListener = PagerSlidingTabStrip.this.d;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageScrollStateChanged(i);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
            PagerSlidingTabStrip pagerSlidingTabStrip = PagerSlidingTabStrip.this;
            pagerSlidingTabStrip.h = i;
            pagerSlidingTabStrip.i = f;
            PagerSlidingTabStrip.a(pagerSlidingTabStrip, i, (int) (pagerSlidingTabStrip.e.getChildAt(i).getWidth() * f));
            PagerSlidingTabStrip.this.invalidate();
            ViewPager.OnPageChangeListener onPageChangeListener = PagerSlidingTabStrip.this.d;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageScrolled(i, f, i2);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            ViewPager.OnPageChangeListener onPageChangeListener = PagerSlidingTabStrip.this.d;
            if (onPageChangeListener != null) {
                onPageChangeListener.onPageSelected(i);
            }
        }
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void a(PagerSlidingTabStrip pagerSlidingTabStrip, int i, int i2) {
        if (pagerSlidingTabStrip.g == 0) {
            return;
        }
        for (int i3 = 0; i3 < pagerSlidingTabStrip.e.getChildCount(); i3++) {
            if (!(pagerSlidingTabStrip.f.getAdapter() instanceof c)) {
                if (pagerSlidingTabStrip.f.getAdapter() instanceof b) {
                    RelativeLayout relativeLayout = (RelativeLayout) pagerSlidingTabStrip.e.getChildAt(i3);
                    int childCount = relativeLayout.getChildCount();
                    if (childCount > 0) {
                        for (int i4 = 0; i4 < childCount; i4++) {
                            if (relativeLayout.getChildAt(i4) != null && (relativeLayout.getChildAt(i4) instanceof TextView) && relativeLayout.getChildAt(i4).getTag() == null) {
                                ((TextView) relativeLayout.getChildAt(i4)).setTextColor(pagerSlidingTabStrip.F);
                                ((TextView) relativeLayout.getChildAt(i4)).setTypeFaceStyle(0);
                            } else if (relativeLayout.getChildAt(i4) != null && (relativeLayout.getChildAt(i4) instanceof TextView) && relativeLayout.getChildAt(i4).getTag() != null) {
                                relativeLayout.getChildAt(i4).setAlpha(0.6f);
                            }
                        }
                    }
                } else {
                    TextView textView = (TextView) pagerSlidingTabStrip.e.getChildAt(i3);
                    textView.setTextColor(pagerSlidingTabStrip.F);
                    textView.setTypeFaceStyle(0);
                }
            }
        }
        View childAt = pagerSlidingTabStrip.e.getChildAt(i);
        if (!(pagerSlidingTabStrip.f.getAdapter() instanceof c)) {
            if (pagerSlidingTabStrip.f.getAdapter() instanceof b) {
                RelativeLayout relativeLayout2 = (RelativeLayout) childAt;
                int childCount2 = relativeLayout2.getChildCount();
                if (childCount2 > 0) {
                    for (int i5 = 0; i5 < childCount2; i5++) {
                        if (relativeLayout2.getChildAt(i5) != null && (relativeLayout2.getChildAt(i5) instanceof TextView) && relativeLayout2.getChildAt(i5).getTag() == null) {
                            ((TextView) relativeLayout2.getChildAt(i5)).setTextColor(pagerSlidingTabStrip.q);
                            ((TextView) relativeLayout2.getChildAt(i5)).setTypeFaceStyle(1);
                        } else if (relativeLayout2.getChildAt(i5) != null && (relativeLayout2.getChildAt(i5) instanceof TextView) && relativeLayout2.getChildAt(i5).getTag() != null) {
                            relativeLayout2.getChildAt(i5).setAlpha(1.0f);
                        }
                    }
                }
            } else {
                TextView textView2 = (TextView) childAt;
                textView2.setTextColor(pagerSlidingTabStrip.q);
                textView2.setTypeFaceStyle(1);
            }
        }
        int left = childAt.getLeft() + i2;
        if (i > 0 || i2 > 0) {
            left -= pagerSlidingTabStrip.y;
        }
        if (left != pagerSlidingTabStrip.J) {
            pagerSlidingTabStrip.J = left;
            pagerSlidingTabStrip.scrollTo(left, 0);
        }
    }

    public final void b(int i, View view) {
        view.setFocusable(true);
        view.setOnClickListener(new a(i));
        int i2 = this.C;
        view.setPadding(i2, 0, i2, 0);
        this.e.addView(view, i, this.r ? this.b : this.a);
    }

    public final void c(Typeface typeface) {
        this.H = typeface;
        this.I = 0;
        d();
    }

    public final void d() {
        for (int i = 0; i < this.g; i++) {
            View childAt = this.e.getChildAt(i);
            childAt.setBackgroundResource(this.K);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                textView.setTextSize(0, this.E);
                textView.setTypeface(this.H, this.I);
                textView.setTextColor(this.F);
                if (this.s) {
                    textView.setAllCaps(true);
                }
            }
        }
    }

    public int getDividerColor() {
        return this.p;
    }

    public int getDividerPadding() {
        return this.B;
    }

    public int getIndicatorColor() {
        return this.n;
    }

    public int getIndicatorHeight() {
        return this.z;
    }

    public int getScrollOffset() {
        return this.y;
    }

    public boolean getShouldExpand() {
        return this.r;
    }

    public int getTabBackground() {
        return this.K;
    }

    public int getTabPaddingLeftRight() {
        return this.C;
    }

    public int getTabTextColorSelected() {
        return this.q;
    }

    public int getTextColor() {
        return this.F;
    }

    public int getTextSize() {
        return this.E;
    }

    public int getUnderlineColor() {
        return this.o;
    }

    public int getUnderlineHeight() {
        return this.A;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        super.onDraw(canvas);
        if (isInEditMode() || this.g == 0) {
            return;
        }
        int height = getHeight();
        this.j.setColor(this.n);
        this.k.setColor(this.o);
        this.l.setColor(this.G);
        View childAt = this.e.getChildAt(this.h);
        float left = childAt.getLeft();
        float right = childAt.getRight();
        if (this.i > 0.0f && (i = this.h) < this.g - 1) {
            View childAt2 = this.e.getChildAt(i + 1);
            float left2 = childAt2.getLeft();
            float right2 = childAt2.getRight();
            float f = this.i;
            left = ad0.b(1.0f, f, left, left2 * f);
            right = ad0.b(1.0f, f, right, right2 * f);
        }
        float f2 = right;
        float f3 = left;
        if (this.M) {
            Rect rect = new Rect();
            float f4 = (f3 + f2) / 2.0f;
            int i2 = this.N;
            rect.set((int) (f4 - (i2 / 2)), height - this.z, (int) (f4 + (i2 / 2)), height);
            int i3 = rect.right - rect.left;
            int i4 = rect.bottom - rect.top;
            Point point = new Point(rect.left, rect.top);
            Point point2 = new Point(point.x + i3, point.y);
            Point point3 = new Point((i3 / 2) + point.x, point.y + i4);
            Path path = new Path();
            path.moveTo(point.x, point.y);
            path.lineTo(point3.x, point3.y);
            path.lineTo(point2.x, point2.y);
            canvas.drawPath(path, this.k);
            int i5 = rect.right - rect.left;
            int i6 = rect.bottom - rect.top;
            Point point4 = new Point(rect.left + this.O, rect.top);
            Point point5 = new Point((point4.x - this.O) + i5, point4.y);
            Point point6 = new Point(((i5 / 2) + point4.x) - this.O, point4.y + i6);
            Path path2 = new Path();
            path2.moveTo(point4.x, point4.y);
            path2.lineTo(point6.x, point6.y);
            path2.lineTo(point5.x, point5.y);
            canvas.drawPath(path2, this.l);
            this.j.setColor(this.o);
            int i7 = this.z;
            canvas.drawLine(0.0f, height - i7, rect.left, height - i7, this.k);
            canvas.drawLine(rect.right, height - this.z, this.e.getWidth(), height - this.z, this.k);
            this.j.setColor(this.G);
            canvas.drawRect(0.0f, 0.0f, this.e.getWidth(), height - this.z, this.j);
        } else {
            canvas.drawRect(f3, height - this.z, f2, height, this.j);
            this.j.setColor(this.o);
            canvas.drawRect(0.0f, height - this.z, this.e.getWidth(), (height - this.z) + this.A, this.j);
        }
        this.m.setColor(this.p);
        for (int i8 = 0; i8 < this.g - 1; i8++) {
            View childAt3 = this.e.getChildAt(i8);
            canvas.drawLine(childAt3.getRight(), this.B, childAt3.getRight(), height - this.B, this.m);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.h = savedState.a;
        requestLayout();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.h;
        return savedState;
    }

    public void setAllCaps(boolean z) {
        this.s = z;
    }

    public void setDividerColor(int i) {
        this.p = i;
        invalidate();
    }

    public void setDividerColorResource(int i) {
        this.p = getResources().getColor(i);
        invalidate();
    }

    public void setDividerPadding(int i) {
        this.B = i;
        invalidate();
    }

    public void setIndicatorColor(int i) {
        this.n = i;
        invalidate();
    }

    public void setIndicatorColorResource(int i) {
        this.n = getResources().getColor(i);
        invalidate();
    }

    public void setIndicatorHeight(int i) {
        this.z = i;
        invalidate();
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.d = onPageChangeListener;
    }

    public void setScrollOffset(int i) {
        this.y = i;
        invalidate();
    }

    public void setShouldExpand(boolean z) {
        this.r = z;
        requestLayout();
    }

    public void setTabBackground(int i) {
        this.K = i;
    }

    public void setTabPaddingLeftRight(int i) {
        this.C = i;
        d();
    }

    public void setTabTextColorSelected(int i) {
        this.q = i;
    }

    public void setTextColor(int i) {
        this.F = i;
        d();
    }

    public void setTextColorResource(int i) {
        this.F = getResources().getColor(i);
        d();
    }

    public void setTextSize(int i) {
        this.E = i;
        d();
    }

    public void setUnderlineColor(int i) {
        this.o = i;
        invalidate();
    }

    public void setUnderlineColorResource(int i) {
        this.o = getResources().getColor(i);
        invalidate();
    }

    public void setUnderlineHeight(int i) {
        this.A = i;
        invalidate();
    }

    public void setViewPager(ViewPager viewPager) {
        this.f = viewPager;
        if (viewPager.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        viewPager.setOnPageChangeListener(this.c);
        this.e.removeAllViews();
        this.g = this.f.getAdapter().getCount();
        for (int i = 0; i < this.g; i++) {
            if (this.f.getAdapter() instanceof c) {
                int iA = ((c) this.f.getAdapter()).a();
                ImageButton imageButton = new ImageButton(getContext());
                imageButton.setImageResource(iA);
                b(i, imageButton);
            } else if (this.f.getAdapter() instanceof b) {
                String string = this.f.getAdapter().getPageTitle(i).toString();
                String strA = ((b) this.f.getAdapter()).a();
                int dimension = (int) getResources().getDimension(ir.mservices.mybook.R.dimen.large_padding);
                int dimension2 = (int) getResources().getDimension(ir.mservices.mybook.R.dimen.small_padding);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                RelativeLayout relativeLayout = new RelativeLayout(getContext());
                relativeLayout.setLayoutParams(layoutParams);
                TextView textView = new TextView(getContext());
                textView.setId(1);
                textView.setText(string);
                textView.setTextSize(1, qk2.d(getResources().getDimension(ir.mservices.mybook.R.dimen.tab_text_size), getContext()));
                textView.setGravity(17);
                textView.setSingleLine();
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
                layoutParams2.addRule(13, -1);
                relativeLayout.addView(textView, layoutParams2);
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                shapeDrawable.setIntrinsicWidth(dimension);
                shapeDrawable.setIntrinsicHeight(dimension);
                shapeDrawable.getPaint().setColor(this.n);
                TextView textView2 = new TextView(getContext());
                textView2.setText(tf3.b(strA));
                textView2.setTextColor(qk2.t(this.n) ? ContextCompat.getColor(getContext(), ir.mservices.mybook.R.color.text_light_primary) : ContextCompat.getColor(getContext(), ir.mservices.mybook.R.color.text_dark));
                textView2.setTextSize(1, qk2.d(getResources().getDimension(ir.mservices.mybook.R.dimen.text_size_micro), getContext()));
                textView2.setGravity(17);
                textView2.setSingleLine();
                textView2.setBackgroundDrawable(shapeDrawable);
                textView2.setTag("badge");
                try {
                    textView2.setVisibility(Integer.valueOf(strA).intValue() > 0 ? 0 : 4);
                } catch (Exception e) {
                    e.printStackTrace();
                    textView2.setVisibility(4);
                }
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(dimension, dimension);
                layoutParams3.addRule(0, 1);
                layoutParams3.addRule(15, -1);
                layoutParams3.rightMargin = dimension2;
                relativeLayout.addView(textView2, layoutParams3);
                b(i, relativeLayout);
            } else {
                String string2 = this.f.getAdapter().getPageTitle(i).toString();
                TextView textView3 = new TextView(getContext());
                textView3.setText(string2);
                textView3.setGravity(17);
                textView3.setSingleLine();
                b(i, textView3);
            }
        }
        d();
        getViewTreeObserver().addOnGlobalLayoutListener(new ee2(this));
    }

    public PagerSlidingTabStrip(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new d();
        this.h = 0;
        this.i = 0.0f;
        this.n = -10066330;
        this.o = 436207616;
        this.p = 436207616;
        this.q = -10066330;
        this.r = false;
        this.s = true;
        this.y = 52;
        this.z = 8;
        this.A = 2;
        this.B = 12;
        this.C = 24;
        this.D = 1;
        this.E = 12;
        this.F = -10066330;
        this.G = -1;
        this.H = null;
        this.I = 0;
        this.J = 0;
        this.K = ir.mservices.mybook.R.drawable.background_tab;
        this.M = false;
        setFillViewport(true);
        setWillNotDraw(false);
        this.H = b21.a(context, "Nazanintar");
        LinearLayout linearLayout = new LinearLayout(context);
        this.e = linearLayout;
        linearLayout.setOrientation(0);
        this.e.setGravity(5);
        this.e.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(this.e);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.y = (int) TypedValue.applyDimension(1, this.y, displayMetrics);
        this.z = (int) TypedValue.applyDimension(1, this.z, displayMetrics);
        this.A = (int) TypedValue.applyDimension(1, this.A, displayMetrics);
        this.B = (int) TypedValue.applyDimension(1, this.B, displayMetrics);
        this.C = (int) TypedValue.applyDimension(1, this.C, displayMetrics);
        this.D = (int) TypedValue.applyDimension(1, this.D, displayMetrics);
        this.E = (int) TypedValue.applyDimension(2, this.E, displayMetrics);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P);
        this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.E);
        int color = typedArrayObtainStyledAttributes.getColor(1, this.F);
        this.F = color;
        this.q = color;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, fm1.m);
        this.n = typedArrayObtainStyledAttributes2.getColor(3, this.n);
        this.o = typedArrayObtainStyledAttributes2.getColor(12, this.o);
        this.p = typedArrayObtainStyledAttributes2.getColor(1, this.p);
        this.q = typedArrayObtainStyledAttributes2.getColor(10, this.q);
        this.z = typedArrayObtainStyledAttributes2.getDimensionPixelSize(4, this.z);
        this.A = typedArrayObtainStyledAttributes2.getDimensionPixelSize(13, this.A);
        this.B = typedArrayObtainStyledAttributes2.getDimensionPixelSize(2, this.B);
        this.C = typedArrayObtainStyledAttributes2.getDimensionPixelSize(8, this.C);
        this.K = typedArrayObtainStyledAttributes2.getResourceId(7, this.K);
        this.r = typedArrayObtainStyledAttributes2.getBoolean(6, this.r);
        this.y = typedArrayObtainStyledAttributes2.getDimensionPixelSize(5, this.y);
        this.s = typedArrayObtainStyledAttributes2.getBoolean(9, this.s);
        this.M = typedArrayObtainStyledAttributes2.getBoolean(11, this.M);
        this.G = typedArrayObtainStyledAttributes2.getColor(0, this.G);
        typedArrayObtainStyledAttributes2.recycle();
        this.O = qk2.c(1.0f, context);
        Paint paint = new Paint();
        this.j = paint;
        paint.setAntiAlias(true);
        this.j.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.k = paint2;
        paint2.setAntiAlias(true);
        this.k.setStyle(Paint.Style.STROKE);
        this.k.setStrokeWidth(this.O);
        Paint paint3 = new Paint();
        this.l = paint3;
        paint3.setAntiAlias(true);
        this.l.setStyle(Paint.Style.FILL);
        this.N = qk2.c(20.0f, context);
        Paint paint4 = new Paint();
        this.m = paint4;
        paint4.setAntiAlias(true);
        this.m.setStrokeWidth(this.D);
        this.a = new LinearLayout.LayoutParams(-2, -1);
        this.b = new LinearLayout.LayoutParams(0, -1, 1.0f);
        if (this.L == null) {
            this.L = getResources().getConfiguration().locale;
        }
    }
}
