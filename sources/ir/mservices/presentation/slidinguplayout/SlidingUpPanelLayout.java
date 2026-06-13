package ir.mservices.presentation.slidinguplayout;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import defpackage.jm3;
import defpackage.q23;
import ir.mservices.presentation.slidinguplayout.a;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SlidingUpPanelLayout extends ViewGroup {
    public static final int[] N = {R.attr.gravity};
    public float A;
    public boolean B;
    public boolean C;
    public float D;
    public float E;
    public float F;
    public float G;
    public boolean H;
    public final List<c> I;
    public View.OnClickListener J;
    public final ir.mservices.presentation.slidinguplayout.a K;
    public boolean L;
    public final Rect M;
    public int a;
    public int b;
    public final Paint c;
    public final Drawable d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    public boolean i;
    public boolean j;
    public View k;
    public int l;
    public View m;
    public int n;
    public q23 o;
    public View p;
    public View q;
    public d r;
    public d s;
    public float y;
    public int z;

    public class a extends a.c {
        public a() {
        }

        @Override // ir.mservices.presentation.slidinguplayout.a.c
        public final void a(int i) {
            SlidingUpPanelLayout.b(SlidingUpPanelLayout.this, i);
            SlidingUpPanelLayout.this.invalidate();
        }
    }

    public interface c {
        void m1(d dVar, d dVar2);

        void onPanelSlide(View view, float f);
    }

    public enum d {
        EXPANDED,
        COLLAPSED,
        ANCHORED,
        HIDDEN,
        DRAGGING
    }

    public SlidingUpPanelLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List<ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout$c>, java.util.concurrent.CopyOnWriteArrayList] */
    public static void b(SlidingUpPanelLayout slidingUpPanelLayout, int i) {
        d dVar = slidingUpPanelLayout.r;
        d dVar2 = d.DRAGGING;
        if (dVar != dVar2) {
            slidingUpPanelLayout.s = dVar;
        }
        slidingUpPanelLayout.setPanelStateInternal(dVar2);
        slidingUpPanelLayout.y = slidingUpPanelLayout.e(i);
        slidingUpPanelLayout.c();
        View view = slidingUpPanelLayout.p;
        synchronized (slidingUpPanelLayout.I) {
            Iterator it = slidingUpPanelLayout.I.iterator();
            while (it.hasNext()) {
                ((c) it.next()).onPanelSlide(view, slidingUpPanelLayout.y);
            }
        }
        b bVar = (b) slidingUpPanelLayout.q.getLayoutParams();
        int height = ((slidingUpPanelLayout.getHeight() - slidingUpPanelLayout.getPaddingBottom()) - slidingUpPanelLayout.getPaddingTop()) - slidingUpPanelLayout.e;
        if (slidingUpPanelLayout.y > 0.0f || slidingUpPanelLayout.i) {
            if (((ViewGroup.MarginLayoutParams) bVar).height == -1 || slidingUpPanelLayout.i) {
                return;
            }
            ((ViewGroup.MarginLayoutParams) bVar).height = -1;
            slidingUpPanelLayout.q.requestLayout();
            return;
        }
        int paddingBottom = slidingUpPanelLayout.h ? i - slidingUpPanelLayout.getPaddingBottom() : ((slidingUpPanelLayout.getHeight() - slidingUpPanelLayout.getPaddingBottom()) - slidingUpPanelLayout.p.getMeasuredHeight()) - i;
        ((ViewGroup.MarginLayoutParams) bVar).height = paddingBottom;
        if (paddingBottom == height) {
            ((ViewGroup.MarginLayoutParams) bVar).height = -1;
        }
        slidingUpPanelLayout.q.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List<ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout$c>, java.util.concurrent.CopyOnWriteArrayList] */
    public void setPanelStateInternal(d dVar) {
        d dVar2 = this.r;
        if (dVar2 == dVar) {
            return;
        }
        this.r = dVar;
        synchronized (this.I) {
            Iterator it = this.I.iterator();
            while (it.hasNext()) {
                ((c) it.next()).m1(dVar2, dVar);
            }
        }
        sendAccessibilityEvent(32);
    }

    @SuppressLint({"NewApi"})
    public final void c() {
        if (this.g > 0) {
            ViewCompat.setTranslationY(this.q, getCurrentParallaxOffset());
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof b) && super.checkLayoutParams(layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void computeScroll() {
        /*
            r9 = this;
            ir.mservices.presentation.slidinguplayout.a r0 = r9.K
            if (r0 == 0) goto L8f
            android.view.View r1 = r0.q
            r2 = 0
            if (r1 != 0) goto Lb
            goto L7e
        Lb:
            int r1 = r0.a
            r3 = 2
            if (r1 != r3) goto L79
            androidx.core.widget.ScrollerCompat r1 = r0.o
            boolean r1 = r1.computeScrollOffset()
            androidx.core.widget.ScrollerCompat r4 = r0.o
            int r4 = r4.getCurrX()
            androidx.core.widget.ScrollerCompat r5 = r0.o
            int r5 = r5.getCurrY()
            android.view.View r6 = r0.q
            int r6 = r6.getLeft()
            int r6 = r4 - r6
            android.view.View r7 = r0.q
            int r7 = r7.getTop()
            int r7 = r5 - r7
            if (r1 != 0) goto L3c
            if (r7 == 0) goto L3c
            android.view.View r0 = r0.q
            r0.setTop(r2)
            goto L7d
        L3c:
            if (r6 == 0) goto L43
            android.view.View r8 = r0.q
            r8.offsetLeftAndRight(r6)
        L43:
            if (r7 == 0) goto L4a
            android.view.View r8 = r0.q
            r8.offsetTopAndBottom(r7)
        L4a:
            if (r6 != 0) goto L4e
            if (r7 == 0) goto L53
        L4e:
            ir.mservices.presentation.slidinguplayout.a$c r6 = r0.p
            r6.a(r5)
        L53:
            if (r1 == 0) goto L70
            androidx.core.widget.ScrollerCompat r6 = r0.o
            int r6 = r6.getFinalX()
            if (r4 != r6) goto L70
            androidx.core.widget.ScrollerCompat r4 = r0.o
            int r4 = r4.getFinalY()
            if (r5 != r4) goto L70
            androidx.core.widget.ScrollerCompat r1 = r0.o
            r1.abortAnimation()
            androidx.core.widget.ScrollerCompat r1 = r0.o
            boolean r1 = r1.isFinished()
        L70:
            if (r1 != 0) goto L79
            android.view.ViewGroup r1 = r0.s
            ir.mservices.presentation.slidinguplayout.a$b r4 = r0.t
            r1.post(r4)
        L79:
            int r0 = r0.a
            if (r0 != r3) goto L7e
        L7d:
            r2 = 1
        L7e:
            if (r2 == 0) goto L8f
            boolean r0 = r9.isEnabled()
            if (r0 != 0) goto L8c
            ir.mservices.presentation.slidinguplayout.a r0 = r9.K
            r0.a()
            return
        L8c:
            androidx.core.view.ViewCompat.postInvalidateOnAnimation(r9)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.computeScroll():void");
    }

    public final int d(float f) {
        View view = this.p;
        int i = (int) (f * this.z);
        return this.h ? ((getMeasuredHeight() - getPaddingBottom()) - this.e) - i : (getPaddingTop() - (view != null ? view.getMeasuredHeight() : 0)) + this.e + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ed  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        View view;
        int bottom;
        int bottom2;
        super.draw(canvas);
        if (this.d == null || (view = this.p) == null) {
            return;
        }
        int right = view.getRight();
        if (this.h) {
            bottom = this.p.getTop() - this.f;
            bottom2 = this.p.getTop();
        } else {
            bottom = this.p.getBottom();
            bottom2 = this.p.getBottom() + this.f;
        }
        this.d.setBounds(this.p.getLeft(), bottom, right, bottom2);
        this.d.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean zDrawChild;
        int iSave = canvas.save();
        View view2 = this.p;
        if (view2 == null || view2 == view) {
            zDrawChild = super.drawChild(canvas, view, j);
        } else {
            canvas.getClipBounds(this.M);
            if (!this.i) {
                if (this.h) {
                    Rect rect = this.M;
                    rect.bottom = Math.min(rect.bottom, this.p.getTop());
                } else {
                    Rect rect2 = this.M;
                    rect2.top = Math.max(rect2.top, this.p.getBottom());
                }
            }
            if (this.j) {
                canvas.clipRect(this.M);
            }
            zDrawChild = super.drawChild(canvas, view, j);
            int i = this.b;
            if (i != 0) {
                float f = this.y;
                if (f > 0.0f) {
                    this.c.setColor((i & ViewCompat.MEASURED_SIZE_MASK) | (((int) ((((-16777216) & i) >>> 24) * f)) << 24));
                    canvas.drawRect(this.M, this.c);
                }
            }
        }
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    public final float e(int i) {
        float f;
        int i2;
        int iD = d(0.0f);
        if (this.h) {
            f = iD - i;
            i2 = this.z;
        } else {
            f = i - iD;
            i2 = this.z;
        }
        return f / i2;
    }

    public final boolean f() {
        return (!this.C || this.p == null || this.r == d.HIDDEN) ? false : true;
    }

    public final boolean g(View view, int i, int i2) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr2);
        int i3 = iArr2[0] + i;
        int i4 = iArr2[1] + i2;
        if (i3 < iArr[0]) {
            return false;
        }
        if (i3 >= view.getWidth() + iArr[0] || i4 < iArr[1]) {
            return false;
        }
        return i4 < view.getHeight() + iArr[1];
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new b();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    public float getAnchorPoint() {
        return this.A;
    }

    public int getCoveredFadeColor() {
        return this.b;
    }

    public int getCurrentParallaxOffset() {
        int iMax = (int) (Math.max(this.y, 0.0f) * this.g);
        return this.h ? -iMax : iMax;
    }

    public int getMinFlingVelocity() {
        return this.a;
    }

    public int getPanelHeight() {
        return this.e;
    }

    public d getPanelState() {
        return this.r;
    }

    public int getShadowHeight() {
        return this.f;
    }

    public final void h() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    public final boolean i(float f) {
        if (isEnabled() && this.p != null) {
            int iD = d(f);
            ir.mservices.presentation.slidinguplayout.a aVar = this.K;
            View view = this.p;
            int left = view.getLeft();
            aVar.q = view;
            aVar.c = -1;
            if (aVar.j(left, iD, 0, 0)) {
                h();
                ViewCompat.postInvalidateOnAnimation(this);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j() {
        /*
            r11 = this;
            int r0 = r11.getChildCount()
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r11.getPaddingLeft()
            int r1 = r11.getWidth()
            int r2 = r11.getPaddingRight()
            int r1 = r1 - r2
            int r2 = r11.getPaddingTop()
            int r3 = r11.getHeight()
            int r4 = r11.getPaddingBottom()
            int r3 = r3 - r4
            android.view.View r4 = r11.p
            r5 = 0
            if (r4 == 0) goto L51
            android.graphics.drawable.Drawable r4 = r4.getBackground()
            if (r4 == 0) goto L35
            int r4 = r4.getOpacity()
            r6 = -1
            if (r4 != r6) goto L35
            r4 = 1
            goto L36
        L35:
            r4 = 0
        L36:
            if (r4 == 0) goto L51
            android.view.View r4 = r11.p
            int r4 = r4.getLeft()
            android.view.View r6 = r11.p
            int r6 = r6.getRight()
            android.view.View r7 = r11.p
            int r7 = r7.getTop()
            android.view.View r8 = r11.p
            int r8 = r8.getBottom()
            goto L55
        L51:
            r4 = 0
            r6 = 0
            r7 = 0
            r8 = 0
        L55:
            android.view.View r9 = r11.getChildAt(r5)
            int r10 = r9.getLeft()
            int r0 = java.lang.Math.max(r0, r10)
            int r10 = r9.getTop()
            int r2 = java.lang.Math.max(r2, r10)
            int r10 = r9.getRight()
            int r1 = java.lang.Math.min(r1, r10)
            int r10 = r9.getBottom()
            int r3 = java.lang.Math.min(r3, r10)
            if (r0 < r4) goto L82
            if (r2 < r7) goto L82
            if (r1 > r6) goto L82
            if (r3 > r8) goto L82
            r5 = 4
        L82:
            r9.setVisibility(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.j():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.L = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L = true;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int i = this.l;
        if (i != -1) {
            setDragView(findViewById(i));
        }
        int i2 = this.n;
        if (i2 != -1) {
            setScrollableView(findViewById(i2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0160  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.L) {
            int iOrdinal = this.r.ordinal();
            if (iOrdinal == 0) {
                this.y = 1.0f;
            } else if (iOrdinal == 2) {
                this.y = this.A;
            } else if (iOrdinal != 3) {
                this.y = 0.0f;
            } else {
                this.y = e(d(0.0f) + (this.h ? this.e : -this.e));
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            b bVar = (b) childAt.getLayoutParams();
            if (childAt.getVisibility() != 8 || (i5 != 0 && !this.L)) {
                int measuredHeight = childAt.getMeasuredHeight();
                int iD = childAt == this.p ? d(this.y) : paddingTop;
                if (!this.h && childAt == this.q && !this.i) {
                    iD = d(this.y) + this.p.getMeasuredHeight();
                }
                int i6 = ((ViewGroup.MarginLayoutParams) bVar).leftMargin + paddingLeft;
                childAt.layout(i6, iD, childAt.getMeasuredWidth() + i6, measuredHeight + iD);
            }
        }
        if (this.L) {
            j();
        }
        c();
        this.L = false;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int iMakeMeasureSpec;
        d dVar = d.HIDDEN;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 && mode != Integer.MIN_VALUE) {
            throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
        }
        if (mode2 != 1073741824 && mode2 != Integer.MIN_VALUE) {
            throw new IllegalStateException("Height must have an exact value or MATCH_PARENT");
        }
        int childCount = getChildCount();
        if (childCount != 2) {
            throw new IllegalStateException("Sliding up panel layout must have exactly 2 children!");
        }
        this.q = getChildAt(0);
        View childAt = getChildAt(1);
        this.p = childAt;
        if (this.k == null) {
            setDragView(childAt);
        }
        if (this.p.getVisibility() != 0) {
            this.r = dVar;
        }
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt2 = getChildAt(i5);
            b bVar = (b) childAt2.getLayoutParams();
            if (childAt2.getVisibility() != 8 || i5 != 0) {
                if (childAt2 == this.q) {
                    i3 = (this.i || this.r == dVar) ? paddingTop : paddingTop - this.e;
                    i4 = paddingLeft - (((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin);
                } else {
                    i3 = childAt2 == this.p ? paddingTop - ((ViewGroup.MarginLayoutParams) bVar).topMargin : paddingTop;
                    i4 = paddingLeft;
                }
                int i6 = ((ViewGroup.MarginLayoutParams) bVar).width;
                int iMakeMeasureSpec2 = i6 == -2 ? View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE) : i6 == -1 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : View.MeasureSpec.makeMeasureSpec(i6, 1073741824);
                int i7 = ((ViewGroup.MarginLayoutParams) bVar).height;
                if (i7 == -2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
                } else {
                    float f = bVar.a;
                    if (f > 0.0f && f < 1.0f) {
                        i3 = (int) (i3 * f);
                    } else if (i7 != -1) {
                        i3 = i7;
                    }
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                }
                childAt2.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
                View view = this.p;
                if (childAt2 == view) {
                    this.z = view.getMeasuredHeight() - this.e;
                }
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            d dVar = (d) bundle.getSerializable("sliding_state");
            this.r = dVar;
            if (dVar == null) {
                dVar = d.COLLAPSED;
            }
            this.r = dVar;
            parcelable = bundle.getParcelable("superState");
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("superState", super.onSaveInstanceState());
        d dVar = this.r;
        if (dVar == d.DRAGGING) {
            dVar = this.s;
        }
        bundle.putSerializable("sliding_state", dVar);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i2 != i4) {
            this.L = true;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled() || !f()) {
            return super.onTouchEvent(motionEvent);
        }
        try {
            this.K.k(motionEvent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void setAnchorPoint(float f) {
        if (f <= 0.0f || f > 1.0f) {
            return;
        }
        this.A = f;
        this.L = true;
        requestLayout();
    }

    public void setClipPanel(boolean z) {
        this.j = z;
    }

    public void setCoveredFadeColor(int i) {
        this.b = i;
        requestLayout();
    }

    public void setDragView(View view) {
        View view2 = this.k;
        if (view2 != null) {
            view2.setOnClickListener(null);
        }
        this.k = view;
        if (view != null) {
            view.setClickable(true);
            this.k.setFocusable(false);
            this.k.setFocusableInTouchMode(false);
            this.k.setOnClickListener(new jm3(this, 6));
        }
    }

    public void setFadeOnClickListener(View.OnClickListener onClickListener) {
        this.J = onClickListener;
    }

    public void setGravity(int i) {
        if (i != 48 && i != 80) {
            throw new IllegalArgumentException("gravity must be set to either top or bottom");
        }
        this.h = i == 80;
        if (this.L) {
            return;
        }
        requestLayout();
    }

    public void setMinFlingVelocity(int i) {
        this.a = i;
    }

    public void setOverlayed(boolean z) {
        this.i = z;
    }

    public void setPanelHeight(int i) {
        if (getPanelHeight() == i) {
            return;
        }
        this.e = i;
        if (!this.L) {
            requestLayout();
        }
        if (getPanelState() == d.COLLAPSED) {
            i(0.0f);
            invalidate();
        }
    }

    public void setPanelState(d dVar) {
        d dVar2;
        d dVar3;
        ir.mservices.presentation.slidinguplayout.a aVar = this.K;
        if (aVar.a == 2) {
            aVar.a();
        }
        if (dVar == null || dVar == (dVar2 = d.DRAGGING)) {
            throw new IllegalArgumentException("Panel state cannot be null or DRAGGING.");
        }
        if (isEnabled()) {
            boolean z = this.L;
            if ((!z && this.p == null) || dVar == (dVar3 = this.r) || dVar3 == dVar2) {
                return;
            }
            if (z) {
                setPanelStateInternal(dVar);
                return;
            }
            if (dVar3 == d.HIDDEN) {
                this.p.setVisibility(0);
                requestLayout();
            }
            int iOrdinal = dVar.ordinal();
            if (iOrdinal == 0) {
                i(1.0f);
                return;
            }
            if (iOrdinal == 1) {
                i(0.0f);
            } else if (iOrdinal == 2) {
                i(this.A);
            } else {
                if (iOrdinal != 3) {
                    return;
                }
                i(e(d(0.0f) + (this.h ? this.e : -this.e)));
            }
        }
    }

    public void setParallaxOffset(int i) {
        this.g = i;
        if (this.L) {
            return;
        }
        requestLayout();
    }

    public void setScrollableView(View view) {
        this.m = view;
    }

    public void setScrollableViewHelper(q23 q23Var) {
        this.o = q23Var;
    }

    public void setShadowHeight(int i) {
        this.f = i;
        if (this.L) {
            return;
        }
        invalidate();
    }

    public void setTouchEnabled(boolean z) {
        this.C = z;
    }

    public static class b extends ViewGroup.MarginLayoutParams {
        public static final int[] b = {R.attr.layout_weight};
        public float a;

        public b() {
            super(-1, -1);
            this.a = 0.0f;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0.0f;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.a = 0.0f;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b);
            if (typedArrayObtainStyledAttributes != null) {
                this.a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public SlidingUpPanelLayout(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ir.mservices.presentation.slidinguplayout.SlidingUpPanelLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public void setDragView(int i) {
        this.l = i;
        setDragView(findViewById(i));
    }
}
