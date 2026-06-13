package defpackage;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class z40 extends CollapsingToolbarLayout implements e93, bz2, nm3, te3, e8, t93, ti1, gg3, j12 {
    public static int[] p0 = {24, 27, 25, 26};
    public static int[] q0 = {14, 23};
    public static int[] r0 = {31, 33, 35, 34, 32};
    public static int[] s0 = {15, 18, 20, 19, 16, 17};
    public static int[] t0 = {28, 29};
    public static int[] u0 = {9, 8, 7, 6, 5, 4, 3, 2, 1, 0};
    public static int[] v0 = {22, 21};
    public static int[] w0 = {10, 12, 11, 13};
    public View.OnTouchListener I;
    public Paint J;
    public boolean K;
    public Rect L;
    public Path M;
    public uy2 N;
    public float O;
    public float P;
    public h93 Q;
    public a12 R;
    public ColorStateList S;
    public ColorStateList T;
    public Rect U;
    public final RectF V;
    public se3 W;
    public Animator a0;
    public Animator b0;
    public int c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public yb2 h0;
    public List<View> i0;
    public ColorStateList j0;
    public float k0;
    public Paint l0;
    public int m0;
    public int n0;
    public List<gc2> o0;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            if (hv.v(z40.this.Q)) {
                outline.setRect(0, 0, z40.this.getWidth(), z40.this.getHeight());
                return;
            }
            z40 z40Var = z40.this;
            z40Var.R.setBounds(0, 0, z40Var.getWidth(), z40.this.getHeight());
            z40.this.R.getOutline(outline);
        }
    }

    public z40(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.j, R.attr.carbon_collapsingToolbarLayoutStyle, 30), attributeSet);
        this.J = new Paint(3);
        this.K = false;
        this.L = new Rect();
        this.M = new Path();
        this.O = 0.0f;
        this.P = 0.0f;
        this.Q = new h93();
        this.R = new a12(this.Q);
        this.U = new Rect();
        this.V = new RectF();
        this.W = new se3(this);
        this.a0 = null;
        this.b0 = null;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.i0 = new ArrayList();
        this.m0 = Integer.MAX_VALUE;
        this.n0 = Integer.MAX_VALUE;
        this.o0 = new ArrayList();
        r(attributeSet, R.attr.carbon_collapsingToolbarLayoutStyle);
    }

    @Override // defpackage.e93
    public final void b(Canvas canvas) {
        float fA = (hv.a(this) * ((getAlpha() * hv.d(getBackground())) / 255.0f)) / 255.0f;
        if (fA == 0.0f) {
            return;
        }
        boolean z = false;
        if (getTranslationZ() + getElevation() >= 0.01f && getWidth() > 0 && getHeight() > 0) {
            float translationZ = getTranslationZ() + getElevation();
            if (getBackground() != null && fA != 1.0f) {
                z = true;
            }
            this.J.setAlpha((int) (fA * 127.0f));
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.J, 31);
            Matrix matrix = getMatrix();
            this.R.setTintList(this.T);
            this.R.setAlpha(68);
            this.R.f(translationZ);
            float f = translationZ / 2.0f;
            this.R.setBounds(getLeft(), (int) (getTop() + f), getRight(), (int) (getBottom() + f));
            this.R.draw(canvas);
            if (iSaveLayer != 0) {
                canvas.translate(getLeft(), getTop());
                canvas.concat(matrix);
                this.J.setXfermode(hv.c);
            }
            if (z) {
                this.M.setFillType(Path.FillType.WINDING);
                canvas.drawPath(this.M, this.J);
            }
            if (iSaveLayer != 0) {
                canvas.restoreToCount(iSaveLayer);
                this.J.setXfermode(null);
                this.J.setAlpha(255);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(@NonNull Canvas canvas) {
        boolean z = !hv.v(this.Q);
        if (hv.b) {
            ColorStateList colorStateList = this.T;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.T.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.S;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.S.getDefaultColor()));
            }
        }
        if (isInEditMode() && !this.K && z && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            n(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.M, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.J);
        } else if (this.K || !z || getWidth() <= 0 || getHeight() <= 0 || hv.a) {
            n(canvas);
        } else {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            n(canvas);
            this.J.setXfermode(hv.c);
            if (z) {
                canvas.drawPath(this.M, this.J);
            }
            this.J.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
        }
        this.K = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.I;
        if (onTouchListener != null && onTouchListener.onTouch(this, motionEvent)) {
            return true;
        }
        if (this.N != null && motionEvent.getAction() == 0) {
            this.N.setHotspot(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.google.android.material.appbar.CollapsingToolbarLayout, android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(@NonNull Canvas canvas) {
        this.K = true;
        boolean zV = true ^ hv.v(this.Q);
        if (hv.b) {
            ColorStateList colorStateList = this.T;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.T.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.S;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.S.getDefaultColor()));
            }
        }
        if (isInEditMode() && zV && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            o(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.M, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.J);
            return;
        }
        if (getWidth() <= 0 || getHeight() <= 0 || ((!zV || hv.a) && this.Q.a())) {
            o(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        o(canvas);
        this.J.setXfermode(hv.c);
        if (zV) {
            this.M.setFillType(Path.FillType.INVERSE_WINDING);
            canvas.drawPath(this.M, this.J);
        }
        this.J.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        this.J.setXfermode(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.appbar.CollapsingToolbarLayout, android.view.ViewGroup
    public final boolean drawChild(@NonNull Canvas canvas, @NonNull View view, long j) {
        uy2 rippleDrawable;
        if ((view instanceof e93) && (!hv.a || (!hv.b && ((e93) view).getElevationShadowColor() != null))) {
            ((e93) view).b(canvas);
        }
        if ((view instanceof bz2) && (rippleDrawable = ((bz2) view).getRippleDrawable()) != null && rippleDrawable.c() == 3) {
            int iSave = canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            rippleDrawable.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // com.google.android.material.appbar.CollapsingToolbarLayout, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        uy2 uy2Var = this.N;
        if (uy2Var != null && uy2Var.c() != 2) {
            this.N.setState(getDrawableState());
        }
        se3 se3Var = this.W;
        if (se3Var != null) {
            se3Var.c(getDrawableState());
        }
    }

    @Override // defpackage.ti1
    public final void f(int i, int i2, int i3, int i4) {
        this.c0 = i;
        this.d0 = i2;
        this.e0 = i3;
        this.f0 = i4;
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(@NonNull Rect rect) {
        if (this.c0 == -1) {
            this.c0 = rect.left;
        }
        if (this.d0 == -1) {
            this.d0 = rect.top;
        }
        if (this.e0 == -1) {
            this.e0 = rect.right;
        }
        if (this.f0 == -1) {
            this.f0 = rect.bottom;
        }
        rect.set(this.c0, this.d0, this.e0, this.f0);
        yb2 yb2Var = this.h0;
        if (yb2Var != null) {
            yb2Var.a();
        }
        postInvalidate();
        return super.fitSystemWindows(rect);
    }

    @Override // defpackage.nm3
    public final void g(int i, int i2, int i3, int i4) {
        this.U.set(i, i2, i3, i4);
    }

    @Override // defpackage.e8
    public Animator getAnimator() {
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        if (this.i0.size() != i) {
            getViews();
        }
        return indexOfChild((View) this.i0.get(i2));
    }

    @Override // android.view.View, defpackage.e93
    public float getElevation() {
        return this.O;
    }

    @Override // defpackage.e93
    public ColorStateList getElevationShadowColor() {
        return this.S;
    }

    @Override // android.view.View
    public final void getHitRect(@NonNull Rect rect) {
        Matrix matrix = getMatrix();
        if (matrix.isIdentity()) {
            rect.set(getLeft(), getTop(), getRight(), getBottom());
        } else {
            this.V.set(0.0f, 0.0f, getWidth(), getHeight());
            matrix.mapRect(this.V);
            rect.set(getLeft() + ((int) this.V.left), getTop() + ((int) this.V.top), getLeft() + ((int) this.V.right), getTop() + ((int) this.V.bottom));
        }
        int i = rect.left;
        Rect rect2 = this.U;
        rect.left = i - rect2.left;
        rect.top -= rect2.top;
        rect.right += rect2.right;
        rect.bottom += rect2.bottom;
    }

    public Animator getInAnimator() {
        return this.a0;
    }

    public int getInsetBottom() {
        return this.f0;
    }

    public int getInsetColor() {
        return this.g0;
    }

    public int getInsetLeft() {
        return this.c0;
    }

    public int getInsetRight() {
        return this.e0;
    }

    public int getInsetTop() {
        return this.d0;
    }

    public Point getLocationInWindow() {
        int[] iArr = new int[2];
        super.getLocationInWindow(iArr);
        return new Point(iArr[0], iArr[1]);
    }

    public Point getLocationOnScreen() {
        int[] iArr = new int[2];
        super.getLocationOnScreen(iArr);
        return new Point(iArr[0], iArr[1]);
    }

    public int getMaximumHeight() {
        return this.n0;
    }

    public int getMaximumWidth() {
        return this.m0;
    }

    public Animator getOutAnimator() {
        return this.b0;
    }

    @Override // android.view.View
    public int getOutlineAmbientShadowColor() {
        return this.S.getDefaultColor();
    }

    @Override // android.view.View
    public int getOutlineSpotShadowColor() {
        return this.T.getDefaultColor();
    }

    @Override // defpackage.bz2
    public uy2 getRippleDrawable() {
        return this.N;
    }

    @Override // defpackage.t93
    public h93 getShapeModel() {
        return this.Q;
    }

    @Override // defpackage.te3
    public se3 getStateAnimator() {
        return this.W;
    }

    public ColorStateList getStroke() {
        return this.j0;
    }

    public float getStrokeWidth() {
        return this.k0;
    }

    public Rect getTouchMargin() {
        return this.U;
    }

    @Override // android.view.View, defpackage.e93
    public float getTranslationZ() {
        return this.P;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    public List<View> getViews() {
        this.i0.clear();
        for (int i = 0; i < getChildCount(); i++) {
            this.i0.add(getChildAt(i));
        }
        return this.i0;
    }

    @Override // android.view.View
    public final void invalidate(@NonNull Rect rect) {
        super.invalidate(rect);
        s();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        super.invalidateDrawable(drawable);
        s();
    }

    public final void n(@NonNull Canvas canvas) {
        Collections.sort(getViews(), new op0());
        super.dispatchDraw(canvas);
        if (this.j0 != null) {
            p(canvas);
        }
        uy2 uy2Var = this.N;
        if (uy2Var != null && uy2Var.c() == 1) {
            this.N.draw(canvas);
        }
        int i = this.g0;
        if (i != 0) {
            this.J.setColor(i);
            this.J.setAlpha(255);
            int i2 = this.c0;
            if (i2 != 0) {
                canvas.drawRect(0.0f, 0.0f, i2, getHeight(), this.J);
            }
            if (this.d0 != 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), this.d0, this.J);
            }
            if (this.e0 != 0) {
                canvas.drawRect(getWidth() - this.e0, 0.0f, getWidth(), getHeight(), this.J);
            }
            if (this.f0 != 0) {
                canvas.drawRect(0.0f, getHeight() - this.f0, getWidth(), getHeight(), this.J);
            }
        }
    }

    public final void o(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.j0 != null) {
            p(canvas);
        }
        uy2 uy2Var = this.N;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.N.draw(canvas);
    }

    @Override // com.google.android.material.appbar.CollapsingToolbarLayout, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        u();
        uy2 uy2Var = this.N;
        if (uy2Var != null) {
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override // com.google.android.material.appbar.CollapsingToolbarLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > this.m0 || getMeasuredHeight() > this.n0) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.m0;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            }
            int measuredHeight = getMeasuredHeight();
            int i4 = this.n0;
            if (measuredHeight > i4) {
                i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            }
            super.onMeasure(i, i2);
        }
    }

    public final void p(Canvas canvas) {
        this.l0.setStrokeWidth(this.k0 * 2.0f);
        this.l0.setColor(this.j0.getColorForState(getDrawableState(), this.j0.getDefaultColor()));
        this.M.setFillType(Path.FillType.WINDING);
        canvas.drawPath(this.M, this.l0);
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j) {
        super.postInvalidateDelayed(j);
        t(j);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<gc2>] */
    public final void q() {
        ?? r02 = this.o0;
        if (r02 == 0) {
            return;
        }
        Iterator it = r02.iterator();
        while (it.hasNext()) {
            ((gc2) it.next()).a();
        }
    }

    public final void r(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.j, i, 0);
        hv.n(this, typedArrayObtainStyledAttributes, w0);
        hv.r(this, typedArrayObtainStyledAttributes, p0);
        hv.i(this, typedArrayObtainStyledAttributes, q0);
        hv.u(this, typedArrayObtainStyledAttributes, r0);
        hv.p(this, typedArrayObtainStyledAttributes, s0);
        hv.q(this, typedArrayObtainStyledAttributes, v0);
        hv.s(this, typedArrayObtainStyledAttributes, t0);
        hv.k(this, typedArrayObtainStyledAttributes, u0);
        typedArrayObtainStyledAttributes.recycle();
        setChildrenDrawingOrderEnabled(true);
        setClipToPadding(false);
    }

    public final void s() {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.N;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).invalidate();
        }
        if (this.O > 0.0f || !hv.v(this.Q)) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.view.View
    public void setAlpha(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        super.setAlpha(f);
        s();
        q();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable instanceof uy2) {
            setRippleDrawable((uy2) drawable);
            return;
        }
        uy2 uy2Var = this.N;
        if (uy2Var != null && uy2Var.c() == 2) {
            this.N.setCallback(null);
            this.N = null;
        }
        super.setBackgroundDrawable(drawable);
    }

    public void setCornerCut(float f) {
        this.Q.b(new rc0(f));
        setShapeModel(this.Q);
    }

    public void setCornerRadius(float f) {
        this.Q.b(new mz2(f));
        setShapeModel(this.Q);
    }

    @Override // android.view.View, defpackage.e93
    public void setElevation(float f) {
        if (hv.b) {
            super.setElevation(f);
            super.setTranslationZ(this.P);
        } else if (hv.a) {
            if (this.S == null || this.T == null) {
                super.setElevation(f);
                super.setTranslationZ(this.P);
            } else {
                super.setElevation(0.0f);
                super.setTranslationZ(0.0f);
            }
        } else if (f != this.O && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.O = f;
    }

    @Override // defpackage.e93
    public void setElevationShadowColor(ColorStateList colorStateList) {
        this.T = colorStateList;
        this.S = colorStateList;
        setElevation(this.O);
        setTranslationZ(this.P);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setHeight(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(-2, i));
        } else {
            layoutParams.height = i;
            setLayoutParams(layoutParams);
        }
    }

    @Override // defpackage.e8
    public void setInAnimator(Animator animator) {
        Animator animator2 = this.a0;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.a0 = animator;
        if (animator != null) {
            animator.setTarget(this);
        }
    }

    public void setInsetBottom(int i) {
        this.f0 = i;
    }

    @Override // defpackage.ti1
    public void setInsetColor(int i) {
        this.g0 = i;
    }

    public void setInsetLeft(int i) {
        this.c0 = i;
    }

    public void setInsetRight(int i) {
        this.e0 = i;
    }

    public void setInsetTop(int i) {
        this.d0 = i;
    }

    @Override // defpackage.j12
    public void setMaximumHeight(int i) {
        this.n0 = i;
        requestLayout();
    }

    @Override // defpackage.j12
    public void setMaximumWidth(int i) {
        this.m0 = i;
        requestLayout();
    }

    public void setOnDispatchTouchListener(View.OnTouchListener onTouchListener) {
        this.I = onTouchListener;
    }

    public void setOnInsetsChangedListener(yb2 yb2Var) {
        this.h0 = yb2Var;
    }

    @Override // defpackage.e8
    public void setOutAnimator(Animator animator) {
        Animator animator2 = this.b0;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.b0 = animator;
        if (animator != null) {
            animator.setTarget(this);
        }
    }

    @Override // android.view.View
    public void setOutlineAmbientShadowColor(int i) {
        setOutlineAmbientShadowColor(ColorStateList.valueOf(i));
    }

    @Override // android.view.View
    public void setOutlineSpotShadowColor(int i) {
        setOutlineSpotShadowColor(ColorStateList.valueOf(i));
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        super.setPivotX(f);
        s();
        q();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        super.setPivotY(f);
        s();
        q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bz2
    public void setRippleDrawable(uy2 uy2Var) {
        uy2 uy2Var2 = this.N;
        if (uy2Var2 != null) {
            uy2Var2.setCallback(null);
            if (this.N.c() == 2) {
                super.setBackgroundDrawable(this.N.getBackground());
            }
        }
        if (uy2Var != 0) {
            uy2Var.setCallback(this);
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
            uy2Var.setState(getDrawableState());
            Drawable drawable = (Drawable) uy2Var;
            drawable.setVisible(getVisibility() == 0, false);
            if (uy2Var.c() == 2) {
                super.setBackgroundDrawable(drawable);
            }
        }
        this.N = uy2Var;
    }

    @Override // android.view.View
    public void setRotation(float f) {
        super.setRotation(f);
        s();
        q();
    }

    @Override // android.view.View
    public void setRotationX(float f) {
        super.setRotationX(f);
        s();
        q();
    }

    @Override // android.view.View
    public void setRotationY(float f) {
        super.setRotationY(f);
        s();
        q();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        s();
        q();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        s();
        q();
    }

    @Override // defpackage.t93
    public void setShapeModel(h93 h93Var) {
        if (!hv.a) {
            postInvalidate();
        }
        this.Q = h93Var;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        u();
    }

    @Override // defpackage.gg3
    public void setStroke(ColorStateList colorStateList) {
        this.j0 = colorStateList;
        if (colorStateList != null && this.l0 == null) {
            Paint paint = new Paint(1);
            this.l0 = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
    }

    @Override // defpackage.gg3
    public void setStrokeWidth(float f) {
        this.k0 = f;
    }

    public void setTouchMarginBottom(int i) {
        this.U.bottom = i;
    }

    public void setTouchMarginLeft(int i) {
        this.U.left = i;
    }

    public void setTouchMarginRight(int i) {
        this.U.right = i;
    }

    public void setTouchMarginTop(int i) {
        this.U.top = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        s();
        q();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        s();
        q();
    }

    @Override // android.view.View, defpackage.e93
    public void setTranslationZ(float f) {
        float f2 = this.P;
        if (f == f2) {
            return;
        }
        if (hv.b) {
            super.setTranslationZ(f);
        } else if (hv.a) {
            if (this.S == null || this.T == null) {
                super.setTranslationZ(f);
            } else {
                super.setTranslationZ(0.0f);
            }
        } else if (f != f2 && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.P = f;
    }

    public void setWidth(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(i, -2));
        } else {
            layoutParams.width = i;
            setLayoutParams(layoutParams);
        }
    }

    public final void t(long j) {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.N;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
        if (this.O > 0.0f || !hv.v(this.Q)) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
    }

    public final void u() {
        if (hv.a) {
            setClipToOutline(true);
            setOutlineProvider(new a());
        }
        this.L.set(0, 0, getWidth(), getHeight());
        this.R.e(this.L, this.M);
    }

    @Override // com.google.android.material.appbar.CollapsingToolbarLayout, android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || this.N == drawable;
    }

    @Override // defpackage.e93
    public void setOutlineAmbientShadowColor(ColorStateList colorStateList) {
        this.S = colorStateList;
        if (hv.b) {
            super.setOutlineAmbientShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.O);
            setTranslationZ(this.P);
        }
    }

    @Override // defpackage.e93
    public void setOutlineSpotShadowColor(ColorStateList colorStateList) {
        this.T = colorStateList;
        if (hv.b) {
            super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.O);
            setTranslationZ(this.P);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        s();
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j, int i, int i2, int i3, int i4) {
        super.postInvalidateDelayed(j, i, i2, i3, i4);
        t(j);
    }

    public void setElevationShadowColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        this.T = colorStateListValueOf;
        this.S = colorStateListValueOf;
        setElevation(this.O);
        setTranslationZ(this.P);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        s();
    }

    public void setStroke(int i) {
        setStroke(ColorStateList.valueOf(i));
    }

    public z40(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.j, i, 30), attributeSet, i);
        this.J = new Paint(3);
        this.K = false;
        this.L = new Rect();
        this.M = new Path();
        this.O = 0.0f;
        this.P = 0.0f;
        this.Q = new h93();
        this.R = new a12(this.Q);
        this.U = new Rect();
        this.V = new RectF();
        this.W = new se3(this);
        this.a0 = null;
        this.b0 = null;
        this.c0 = -1;
        this.d0 = -1;
        this.e0 = -1;
        this.f0 = -1;
        this.i0 = new ArrayList();
        this.m0 = Integer.MAX_VALUE;
        this.n0 = Integer.MAX_VALUE;
        this.o0 = new ArrayList();
        r(attributeSet, i);
    }
}
