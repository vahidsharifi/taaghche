package ir.mservices.presentation.views;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import defpackage.fm1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class StickyScrollView extends ScrollView {
    public ArrayList<View> a;
    public View b;
    public float c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    public Drawable i;
    public final a j;
    public boolean k;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StickyScrollView stickyScrollView = StickyScrollView.this;
            View view = stickyScrollView.b;
            if (view != null) {
                int iC = stickyScrollView.c(view);
                StickyScrollView stickyScrollView2 = StickyScrollView.this;
                View view2 = stickyScrollView2.b;
                stickyScrollView2.getClass();
                int bottom = view2.getBottom();
                while (view2.getParent() != stickyScrollView2.getChildAt(0)) {
                    view2 = (View) view2.getParent();
                    bottom += view2.getBottom();
                }
                StickyScrollView stickyScrollView3 = StickyScrollView.this;
                int iD = stickyScrollView3.d(stickyScrollView3.b);
                float scrollY = StickyScrollView.this.getScrollY();
                float height = StickyScrollView.this.b.getHeight();
                StickyScrollView stickyScrollView4 = StickyScrollView.this;
                stickyScrollView4.invalidate(iC, bottom, iD, (int) (height + stickyScrollView4.c + scrollY));
            }
            StickyScrollView.this.postDelayed(this, 16L);
        }
    }

    public StickyScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.scrollViewStyle);
    }

    public final void a() {
        float fMin;
        Iterator<View> it = this.a.iterator();
        View view = null;
        View view2 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            int iF = (f(next) - getScrollY()) + (this.f ? 0 : getPaddingTop());
            if (iF <= 0) {
                if (view != null) {
                    if (iF > (f(view) - getScrollY()) + (this.f ? 0 : getPaddingTop())) {
                    }
                }
                view = next;
            } else {
                if (view2 != null) {
                    if (iF < (f(view2) - getScrollY()) + (this.f ? 0 : getPaddingTop())) {
                    }
                }
                view2 = next;
            }
        }
        if (view == null) {
            if (this.b != null) {
                g();
                return;
            }
            return;
        }
        if (view2 == null) {
            fMin = 0.0f;
        } else {
            fMin = Math.min(0, ((f(view2) - getScrollY()) + (this.f ? 0 : getPaddingTop())) - view.getHeight());
        }
        this.c = fMin;
        View view3 = this.b;
        if (view != view3) {
            if (view3 != null) {
                g();
            }
            this.d = c(view);
            this.b = view;
            if (String.valueOf(view.getTag()).contains("-hastransparancy")) {
                this.b.setAlpha(0.0f);
            }
            if (((String) this.b.getTag()).contains("-nonconstant")) {
                post(this.j);
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final void addView(View view) {
        super.addView(view);
        b(view);
    }

    public final void b(View view) {
        if (!(view instanceof ViewGroup)) {
            String str = (String) view.getTag();
            if (str == null || !str.contains("sticky")) {
                return;
            }
            this.a.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (e(viewGroup.getChildAt(i)).contains("sticky")) {
                this.a.add(viewGroup.getChildAt(i));
            } else if (viewGroup.getChildAt(i) instanceof ViewGroup) {
                b(viewGroup.getChildAt(i));
            }
        }
    }

    public final int c(View view) {
        int left = view.getLeft();
        while (view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            left += view.getLeft();
        }
        return left;
    }

    public final int d(View view) {
        int right = view.getRight();
        while (view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            right += view.getRight();
        }
        return right;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.b != null) {
            canvas.save();
            canvas.translate(getPaddingLeft() + this.d, getScrollY() + this.c + (this.f ? getPaddingTop() : 0));
            canvas.clipRect(0.0f, this.f ? -this.c : 0.0f, getWidth() - this.d, this.b.getHeight() + this.h + 1);
            if (this.i != null) {
                this.i.setBounds(0, this.b.getHeight(), this.b.getWidth(), this.b.getHeight() + this.h);
                this.i.draw(canvas);
            }
            canvas.clipRect(0.0f, this.f ? -this.c : 0.0f, getWidth(), this.b.getHeight());
            if (e(this.b).contains("-hastransparancy")) {
                this.b.setAlpha(1.0f);
                this.b.draw(canvas);
                this.b.setAlpha(0.0f);
            } else {
                this.b.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.e = true;
        }
        if (this.e) {
            boolean z = this.b != null;
            this.e = z;
            if (z) {
                this.e = motionEvent.getY() <= ((float) this.b.getHeight()) + this.c && motionEvent.getX() >= ((float) c(this.b)) && motionEvent.getX() <= ((float) d(this.b));
            }
        } else if (this.b == null) {
            this.e = false;
        }
        if (this.e) {
            motionEvent.offsetLocation(0.0f, ((getScrollY() + this.c) - f(this.b)) * (-1.0f));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final String e(View view) {
        return String.valueOf(view.getTag());
    }

    public final int f(View view) {
        int top = view.getTop();
        while (view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            top += view.getTop();
        }
        return top;
    }

    public final void g() {
        if (e(this.b).contains("-hastransparancy")) {
            this.b.setAlpha(1.0f);
        }
        this.b = null;
        removeCallbacks(this.j);
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.g) {
            this.f = true;
        }
        if (this.b != null) {
            g();
        }
        this.a.clear();
        b(getChildAt(0));
        a();
        invalidate();
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a();
    }

    @Override // android.widget.ScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.e) {
            motionEvent.offsetLocation(0.0f, (getScrollY() + this.c) - f(this.b));
        }
        if (motionEvent.getAction() == 0) {
            this.k = false;
        }
        if (this.k) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(0);
            super.onTouchEvent(motionEventObtain);
            this.k = false;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.k = true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        super.setClipToPadding(z);
        this.f = z;
        this.g = true;
    }

    public void setShadowHeight(int i) {
        this.h = i;
    }

    public StickyScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = new a();
        this.k = true;
        this.a = new ArrayList<>();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fm1.s, i, 0);
        this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, (int) ((context.getResources().getDisplayMetrics().density * 10.0f) + 0.5f));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        if (resourceId != -1) {
            this.i = context.getResources().getDrawable(resourceId);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final void addView(View view, int i) {
        super.addView(view, i);
        b(view);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        b(view);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        super.addView(view, i, i2);
        b(view);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, layoutParams);
        b(view);
    }
}
