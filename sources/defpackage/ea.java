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
import android.widget.LinearLayout;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ea extends AppBarLayout implements e93, bz2, nm3, te3, e8, t93, ti1, gg3, j12 {
    public static int[] e0 = {27, 30, 28, 29};
    public static int[] f0 = {17, 26};
    public static int[] g0 = {34, 36, 38, 37, 35};
    public static int[] h0 = {18, 21, 23, 22, 19, 20};
    public static int[] i0 = {31, 32};
    public static int[] j0 = {12, 11, 10, 9, 8, 7, 6, 5, 4, 3};
    public static int[] k0 = {25, 24};
    public static int[] l0 = {13, 15, 14, 16};
    public Rect A;
    public Path B;
    public uy2 C;
    public float D;
    public float E;
    public h93 F;
    public a12 G;
    public ColorStateList H;
    public ColorStateList I;
    public Rect J;
    public final RectF K;
    public se3 L;
    public Animator M;
    public Animator N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public yb2 T;
    public List<View> U;
    public ColorStateList V;
    public float W;
    public Paint a0;
    public int b0;
    public int c0;
    public List<gc2> d0;
    public View.OnTouchListener s;
    public Paint y;
    public boolean z;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            if (hv.v(ea.this.F)) {
                outline.setRect(0, 0, ea.this.getWidth(), ea.this.getHeight());
                return;
            }
            ea eaVar = ea.this;
            eaVar.G.setBounds(0, 0, eaVar.getWidth(), ea.this.getHeight());
            ea.this.G.getOutline(outline);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ea(Context context, AttributeSet attributeSet) {
        int[] iArr = h61.b;
        super(hv.h(context, attributeSet, iArr, R.attr.carbon_appBarLayoutStyle, 30), attributeSet);
        this.y = new Paint(3);
        this.z = false;
        this.A = new Rect();
        this.B = new Path();
        this.D = 0.0f;
        this.E = 0.0f;
        this.F = new h93();
        this.G = new a12(this.F);
        this.J = new Rect();
        this.K = new RectF();
        this.L = new se3(this);
        this.M = null;
        this.N = null;
        this.O = -1;
        this.P = -1;
        this.Q = -1;
        this.R = -1;
        this.U = new ArrayList();
        this.b0 = Integer.MAX_VALUE;
        this.c0 = Integer.MAX_VALUE;
        this.d0 = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, iArr, R.attr.carbon_appBarLayoutStyle, 0);
        hv.r(this, typedArrayObtainStyledAttributes, e0);
        hv.n(this, typedArrayObtainStyledAttributes, l0);
        hv.i(this, typedArrayObtainStyledAttributes, f0);
        hv.u(this, typedArrayObtainStyledAttributes, g0);
        hv.p(this, typedArrayObtainStyledAttributes, h0);
        hv.q(this, typedArrayObtainStyledAttributes, k0);
        hv.s(this, typedArrayObtainStyledAttributes, i0);
        hv.k(this, typedArrayObtainStyledAttributes, j0);
        typedArrayObtainStyledAttributes.recycle();
        setChildrenDrawingOrderEnabled(true);
        setClipToPadding(false);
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
            this.y.setAlpha((int) (fA * 127.0f));
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.y, 31);
            Matrix matrix = getMatrix();
            this.G.setTintList(this.I);
            this.G.setAlpha(68);
            this.G.f(translationZ);
            float f = translationZ / 2.0f;
            this.G.setBounds(getLeft(), (int) (getTop() + f), getRight(), (int) (getBottom() + f));
            this.G.draw(canvas);
            if (iSaveLayer != 0) {
                canvas.translate(getLeft(), getTop());
                canvas.concat(matrix);
                this.y.setXfermode(hv.c);
            }
            if (z) {
                this.B.setFillType(Path.FillType.WINDING);
                canvas.drawPath(this.B, this.y);
            }
            if (iSaveLayer != 0) {
                canvas.restoreToCount(iSaveLayer);
                this.y.setXfermode(null);
                this.y.setAlpha(255);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(@NonNull Canvas canvas) {
        boolean z = !hv.v(this.F);
        if (hv.b) {
            ColorStateList colorStateList = this.I;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.I.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.H;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.H.getDefaultColor()));
            }
        }
        if (isInEditMode() && !this.z && z && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            m(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.B, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.y);
        } else if (this.z || !z || getWidth() <= 0 || getHeight() <= 0 || hv.a) {
            m(canvas);
        } else {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            m(canvas);
            this.y.setXfermode(hv.c);
            if (z) {
                canvas.drawPath(this.B, this.y);
            }
            this.y.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
        }
        this.z = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.s;
        if (onTouchListener != null && onTouchListener.onTouch(this, motionEvent)) {
            return true;
        }
        if (this.C != null && motionEvent.getAction() == 0) {
            this.C.setHotspot(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(@NonNull Canvas canvas) {
        this.z = true;
        boolean zV = true ^ hv.v(this.F);
        if (hv.b) {
            ColorStateList colorStateList = this.I;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.I.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.H;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.H.getDefaultColor()));
            }
        }
        if (isInEditMode() && zV && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            n(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.B, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.y);
            return;
        }
        if (getWidth() <= 0 || getHeight() <= 0 || ((!zV || hv.a) && this.F.a())) {
            n(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        n(canvas);
        this.y.setXfermode(hv.c);
        if (zV) {
            this.B.setFillType(Path.FillType.INVERSE_WINDING);
            canvas.drawPath(this.B, this.y);
        }
        this.y.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        this.y.setXfermode(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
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

    @Override // com.google.android.material.appbar.AppBarLayout, android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        uy2 uy2Var = this.C;
        if (uy2Var != null && uy2Var.c() != 2) {
            this.C.setState(getDrawableState());
        }
        se3 se3Var = this.L;
        if (se3Var != null) {
            se3Var.c(getDrawableState());
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout
    /* JADX INFO: renamed from: e */
    public final AppBarLayout.e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    @Override // defpackage.ti1
    public final void f(int i, int i2, int i3, int i4) {
        this.O = i;
        this.P = i2;
        this.Q = i3;
        this.R = i4;
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(@NonNull Rect rect) {
        if (this.O == -1) {
            this.O = rect.left;
        }
        if (this.P == -1) {
            this.P = rect.top;
        }
        if (this.Q == -1) {
            this.Q = rect.right;
        }
        if (this.R == -1) {
            this.R = rect.bottom;
        }
        rect.set(this.O, this.P, this.Q, this.R);
        yb2 yb2Var = this.T;
        if (yb2Var != null) {
            yb2Var.a();
        }
        postInvalidate();
        return super.fitSystemWindows(rect);
    }

    @Override // defpackage.nm3
    public final void g(int i, int i2, int i3, int i4) {
        this.J.set(i, i2, i3, i4);
    }

    @Override // defpackage.e8
    public Animator getAnimator() {
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        if (this.U.size() != i) {
            getViews();
        }
        return indexOfChild((View) this.U.get(i2));
    }

    @Override // android.view.View, defpackage.e93
    public float getElevation() {
        return this.D;
    }

    @Override // defpackage.e93
    public ColorStateList getElevationShadowColor() {
        return this.H;
    }

    @Override // android.view.View
    public final void getHitRect(@NonNull Rect rect) {
        Matrix matrix = getMatrix();
        if (matrix.isIdentity()) {
            rect.set(getLeft(), getTop(), getRight(), getBottom());
        } else {
            this.K.set(0.0f, 0.0f, getWidth(), getHeight());
            matrix.mapRect(this.K);
            rect.set(getLeft() + ((int) this.K.left), getTop() + ((int) this.K.top), getLeft() + ((int) this.K.right), getTop() + ((int) this.K.bottom));
        }
        int i = rect.left;
        Rect rect2 = this.J;
        rect.left = i - rect2.left;
        rect.top -= rect2.top;
        rect.right += rect2.right;
        rect.bottom += rect2.bottom;
    }

    public Animator getInAnimator() {
        return this.M;
    }

    public int getInsetBottom() {
        return this.R;
    }

    public int getInsetColor() {
        return this.S;
    }

    public int getInsetLeft() {
        return this.O;
    }

    public int getInsetRight() {
        return this.Q;
    }

    public int getInsetTop() {
        return this.P;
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
        return this.c0;
    }

    public int getMaximumWidth() {
        return this.b0;
    }

    public Animator getOutAnimator() {
        return this.N;
    }

    @Override // android.view.View
    public int getOutlineAmbientShadowColor() {
        return this.H.getDefaultColor();
    }

    @Override // android.view.View
    public int getOutlineSpotShadowColor() {
        return this.I.getDefaultColor();
    }

    @Override // defpackage.bz2
    public uy2 getRippleDrawable() {
        return this.C;
    }

    @Override // defpackage.t93
    public h93 getShapeModel() {
        return this.F;
    }

    @Override // defpackage.te3
    public se3 getStateAnimator() {
        return this.L;
    }

    public ColorStateList getStroke() {
        return this.V;
    }

    public float getStrokeWidth() {
        return this.W;
    }

    public Rect getTouchMargin() {
        return this.J;
    }

    @Override // android.view.View, defpackage.e93
    public float getTranslationZ() {
        return this.E;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    public List<View> getViews() {
        this.U.clear();
        for (int i = 0; i < getChildCount(); i++) {
            this.U.add(getChildAt(i));
        }
        return this.U;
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

    public final void m(@NonNull Canvas canvas) {
        Collections.sort(getViews(), new op0());
        super.dispatchDraw(canvas);
        if (this.V != null) {
            o(canvas);
        }
        uy2 uy2Var = this.C;
        if (uy2Var != null && uy2Var.c() == 1) {
            this.C.draw(canvas);
        }
        int i = this.S;
        if (i != 0) {
            this.y.setColor(i);
            this.y.setAlpha(255);
            int i2 = this.O;
            if (i2 != 0) {
                canvas.drawRect(0.0f, 0.0f, i2, getHeight(), this.y);
            }
            if (this.P != 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), this.P, this.y);
            }
            if (this.Q != 0) {
                canvas.drawRect(getWidth() - this.Q, 0.0f, getWidth(), getHeight(), this.y);
            }
            if (this.R != 0) {
                canvas.drawRect(0.0f, getHeight() - this.R, getWidth(), getHeight(), this.y);
            }
        }
    }

    public final void n(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.V != null) {
            o(canvas);
        }
        uy2 uy2Var = this.C;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.C.draw(canvas);
    }

    public final void o(Canvas canvas) {
        this.a0.setStrokeWidth(this.W * 2.0f);
        this.a0.setColor(this.V.getColorForState(getDrawableState(), this.V.getDefaultColor()));
        this.B.setFillType(Path.FillType.WINDING);
        canvas.drawPath(this.B, this.a0);
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        b bVar;
        int i5;
        View viewFindViewById;
        super.onLayout(z, i, i2, i3, i4);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (i5 = (bVar = (b) childAt.getLayoutParams()).d) != 0 && (viewFindViewById = findViewById(i5)) != null && viewFindViewById != childAt) {
                int left = childAt.getLeft();
                int right = childAt.getRight();
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                if ((bVar.e & 80) == 80) {
                    int bottom2 = viewFindViewById.getBottom();
                    int i7 = ((LinearLayout.LayoutParams) bVar).height;
                    top = bottom2 - (i7 / 2);
                    bottom = i7 + top;
                }
                if ((bVar.e & 48) == 48) {
                    int top2 = viewFindViewById.getTop();
                    int i8 = ((LinearLayout.LayoutParams) bVar).height;
                    top = top2 - (i8 / 2);
                    bottom = i8 + top;
                }
                if ((GravityCompat.getAbsoluteGravity(bVar.e, ViewCompat.getLayoutDirection(childAt)) & 3) == 3) {
                    int left2 = viewFindViewById.getLeft();
                    int i9 = ((LinearLayout.LayoutParams) bVar).width;
                    left = left2 - (i9 / 2);
                    right = i9 + left;
                }
                if ((GravityCompat.getAbsoluteGravity(bVar.e, ViewCompat.getLayoutDirection(childAt)) & 5) == 5) {
                    int right2 = viewFindViewById.getRight();
                    int i10 = ((LinearLayout.LayoutParams) bVar).width;
                    left = right2 - (i10 / 2);
                    right = left + i10;
                }
                childAt.layout(left, top, right, bottom);
            }
        }
        if (!z || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        u();
        uy2 uy2Var = this.C;
        if (uy2Var != null) {
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > this.b0 || getMeasuredHeight() > this.c0) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.b0;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            }
            int measuredHeight = getMeasuredHeight();
            int i4 = this.c0;
            if (measuredHeight > i4) {
                i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            }
            super.onMeasure(i, i2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<gc2>] */
    public final void p() {
        ?? r0 = this.d0;
        if (r0 == 0) {
            return;
        }
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            ((gc2) it.next()).a();
        }
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j) {
        super.postInvalidateDelayed(j);
        t(j);
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final b generateDefaultLayoutParams() {
        return new b((ViewGroup.MarginLayoutParams) super.generateDefaultLayoutParams());
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public final b generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    public final void s() {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.C;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).invalidate();
        }
        if (this.D > 0.0f || !hv.v(this.F)) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.view.View
    public void setAlpha(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        super.setAlpha(f);
        s();
        p();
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
        uy2 uy2Var = this.C;
        if (uy2Var != null && uy2Var.c() == 2) {
            this.C.setCallback(null);
            this.C = null;
        }
        super.setBackgroundDrawable(drawable);
    }

    public void setCornerCut(float f) {
        this.F.b(new rc0(f));
        setShapeModel(this.F);
    }

    public void setCornerRadius(float f) {
        this.F.b(new mz2(f));
        setShapeModel(this.F);
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.view.View
    public void setElevation(float f) {
        if (hv.b) {
            super.setElevation(f);
            super.setTranslationZ(this.E);
        } else if (hv.a) {
            if (this.H == null || this.I == null) {
                super.setElevation(f);
                super.setTranslationZ(this.E);
            } else {
                super.setElevation(0.0f);
                super.setTranslationZ(0.0f);
            }
        } else if (f != this.D && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.D = f;
    }

    @Override // defpackage.e93
    public void setElevationShadowColor(ColorStateList colorStateList) {
        this.I = colorStateList;
        this.H = colorStateList;
        setElevation(this.D);
        setTranslationZ(this.E);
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
        Animator animator2 = this.M;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.M = animator;
        if (animator != null) {
            animator.setTarget(this);
        }
    }

    public void setInsetBottom(int i) {
        this.R = i;
    }

    @Override // defpackage.ti1
    public void setInsetColor(int i) {
        this.S = i;
    }

    public void setInsetLeft(int i) {
        this.O = i;
    }

    public void setInsetRight(int i) {
        this.Q = i;
    }

    public void setInsetTop(int i) {
        this.P = i;
    }

    @Override // defpackage.j12
    public void setMaximumHeight(int i) {
        this.c0 = i;
        requestLayout();
    }

    @Override // defpackage.j12
    public void setMaximumWidth(int i) {
        this.b0 = i;
        requestLayout();
    }

    public void setOnDispatchTouchListener(View.OnTouchListener onTouchListener) {
        this.s = onTouchListener;
    }

    public void setOnInsetsChangedListener(yb2 yb2Var) {
        this.T = yb2Var;
    }

    @Override // defpackage.e8
    public void setOutAnimator(Animator animator) {
        Animator animator2 = this.N;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.N = animator;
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
        p();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        super.setPivotY(f);
        s();
        p();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bz2
    public void setRippleDrawable(uy2 uy2Var) {
        uy2 uy2Var2 = this.C;
        if (uy2Var2 != null) {
            uy2Var2.setCallback(null);
            if (this.C.c() == 2) {
                super.setBackgroundDrawable(this.C.getBackground());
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
        this.C = uy2Var;
    }

    @Override // android.view.View
    public void setRotation(float f) {
        super.setRotation(f);
        s();
        p();
    }

    @Override // android.view.View
    public void setRotationX(float f) {
        super.setRotationX(f);
        s();
        p();
    }

    @Override // android.view.View
    public void setRotationY(float f) {
        super.setRotationY(f);
        s();
        p();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        s();
        p();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        s();
        p();
    }

    @Override // defpackage.t93
    public void setShapeModel(h93 h93Var) {
        if (!hv.a) {
            postInvalidate();
        }
        this.F = h93Var;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        u();
    }

    @Override // defpackage.gg3
    public void setStroke(ColorStateList colorStateList) {
        this.V = colorStateList;
        if (colorStateList != null && this.a0 == null) {
            Paint paint = new Paint(1);
            this.a0 = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
    }

    @Override // defpackage.gg3
    public void setStrokeWidth(float f) {
        this.W = f;
    }

    public void setTouchMarginBottom(int i) {
        this.J.bottom = i;
    }

    public void setTouchMarginLeft(int i) {
        this.J.left = i;
    }

    public void setTouchMarginRight(int i) {
        this.J.right = i;
    }

    public void setTouchMarginTop(int i) {
        this.J.top = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        s();
        p();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        s();
        p();
    }

    @Override // android.view.View, defpackage.e93
    public void setTranslationZ(float f) {
        float f2 = this.E;
        if (f == f2) {
            return;
        }
        if (hv.b) {
            super.setTranslationZ(f);
        } else if (hv.a) {
            if (this.H == null || this.I == null) {
                super.setTranslationZ(f);
            } else {
                super.setTranslationZ(0.0f);
            }
        } else if (f != f2 && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.E = f;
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
        uy2 uy2Var = this.C;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
        if (this.D > 0.0f || !hv.v(this.F)) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
    }

    public final void u() {
        if (hv.a) {
            setClipToOutline(true);
            setOutlineProvider(new a());
        }
        this.A.set(0, 0, getWidth(), getHeight());
        this.G.e(this.A, this.B);
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || this.C == drawable;
    }

    @Override // defpackage.e93
    public void setOutlineAmbientShadowColor(ColorStateList colorStateList) {
        this.H = colorStateList;
        if (hv.b) {
            super.setOutlineAmbientShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.D);
            setTranslationZ(this.E);
        }
    }

    @Override // defpackage.e93
    public void setOutlineSpotShadowColor(ColorStateList colorStateList) {
        this.I = colorStateList;
        if (hv.b) {
            super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.D);
            setTranslationZ(this.E);
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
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

    @Override // com.google.android.material.appbar.AppBarLayout, android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    public void setElevationShadowColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        this.I = colorStateListValueOf;
        this.H = colorStateListValueOf;
        setElevation(this.D);
        setTranslationZ(this.E);
    }

    public static class b extends AppBarLayout.e {
        public int d;
        public int e;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h61.c);
            this.d = typedArrayObtainStyledAttributes.getResourceId(0, -1);
            this.e = typedArrayObtainStyledAttributes.getInt(1, -1);
            typedArrayObtainStyledAttributes.recycle();
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        s();
    }

    public void setStroke(int i) {
        setStroke(ColorStateList.valueOf(i));
    }
}
