package carbon.widget;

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
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.a12;
import defpackage.bz2;
import defpackage.dl;
import defpackage.e8;
import defpackage.e93;
import defpackage.gc2;
import defpackage.gg3;
import defpackage.h61;
import defpackage.h93;
import defpackage.hf3;
import defpackage.hv;
import defpackage.j12;
import defpackage.j80;
import defpackage.mz2;
import defpackage.nm3;
import defpackage.op0;
import defpackage.rc0;
import defpackage.se3;
import defpackage.t93;
import defpackage.te3;
import defpackage.ti1;
import defpackage.uy2;
import defpackage.yb2;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends androidx.constraintlayout.widget.ConstraintLayout implements e93, bz2, nm3, te3, e8, t93, ti1, gg3, j12 {
    public static int[] K = {24, 27, 25, 26};
    public static int[] L = {14, 23};
    public static int[] M = {31, 33, 35, 34, 32};
    public static int[] N = {15, 18, 20, 19, 16, 17};
    public static int[] O = {28, 29};
    public static int[] P = {9, 8, 7, 6, 5, 4, 3, 2, 1, 0};
    public static int[] Q = {22, 21};
    public static int[] R = {10, 12, 11, 13};
    public int A;
    public yb2 B;
    public List<View> C;
    public ColorStateList D;
    public float E;
    public Paint F;
    public int G;
    public int H;
    public List<gc2> I;
    public List<dl> J;
    public View.OnTouchListener a;
    public Paint b;
    public boolean c;
    public Rect d;
    public Path e;
    public uy2 f;
    public float g;
    public float h;
    public h93 i;
    public a12 j;
    public ColorStateList k;
    public ColorStateList l;
    public Rect m;
    public final RectF n;
    public se3 o;
    public Animator p;
    public Animator q;
    public int r;
    public int s;
    public int y;
    public int z;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            if (hv.v(ConstraintLayout.this.i)) {
                outline.setRect(0, 0, ConstraintLayout.this.getWidth(), ConstraintLayout.this.getHeight());
                return;
            }
            ConstraintLayout constraintLayout = ConstraintLayout.this;
            constraintLayout.j.setBounds(0, 0, constraintLayout.getWidth(), ConstraintLayout.this.getHeight());
            ConstraintLayout.this.j.getOutline(outline);
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.l, R.attr.carbon_constraintLayoutStyle, 30), attributeSet, R.attr.carbon_constraintLayoutStyle);
        this.b = new Paint(3);
        this.c = false;
        this.d = new Rect();
        this.e = new Path();
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = new h93();
        this.j = new a12(this.i);
        this.m = new Rect();
        this.n = new RectF();
        this.o = new se3(this);
        this.p = null;
        this.q = null;
        this.r = -1;
        this.s = -1;
        this.y = -1;
        this.z = -1;
        this.C = new ArrayList();
        this.G = Integer.MAX_VALUE;
        this.H = Integer.MAX_VALUE;
        this.I = new ArrayList();
        this.J = new ArrayList();
        i(attributeSet);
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
            this.b.setAlpha((int) (fA * 127.0f));
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.b, 31);
            Matrix matrix = getMatrix();
            this.j.setTintList(this.l);
            this.j.setAlpha(68);
            this.j.f(translationZ);
            float f = translationZ / 2.0f;
            this.j.setBounds(getLeft(), (int) (getTop() + f), getRight(), (int) (getBottom() + f));
            this.j.draw(canvas);
            if (iSaveLayer != 0) {
                canvas.translate(getLeft(), getTop());
                canvas.concat(matrix);
                this.b.setXfermode(hv.c);
            }
            if (z) {
                this.e.setFillType(Path.FillType.WINDING);
                canvas.drawPath(this.e, this.b);
            }
            if (iSaveLayer != 0) {
                canvas.restoreToCount(iSaveLayer);
                this.b.setXfermode(null);
                this.b.setAlpha(255);
            }
        }
    }

    public final void c(@NonNull Canvas canvas) {
        Collections.sort(getViews(), new op0());
        super.dispatchDraw(canvas);
        if (this.D != null) {
            e(canvas);
        }
        uy2 uy2Var = this.f;
        if (uy2Var != null && uy2Var.c() == 1) {
            this.f.draw(canvas);
        }
        int i = this.A;
        if (i != 0) {
            this.b.setColor(i);
            this.b.setAlpha(255);
            int i2 = this.r;
            if (i2 != 0) {
                canvas.drawRect(0.0f, 0.0f, i2, getHeight(), this.b);
            }
            if (this.s != 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), this.s, this.b);
            }
            if (this.y != 0) {
                canvas.drawRect(getWidth() - this.y, 0.0f, getWidth(), getHeight(), this.b);
            }
            if (this.z != 0) {
                canvas.drawRect(0.0f, getHeight() - this.z, getWidth(), getHeight(), this.b);
            }
        }
    }

    public final void d(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.D != null) {
            e(canvas);
        }
        uy2 uy2Var = this.f;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.f.draw(canvas);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(@NonNull Canvas canvas) {
        boolean z = !hv.v(this.i);
        if (hv.b) {
            ColorStateList colorStateList = this.l;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.l.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.k;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.k.getDefaultColor()));
            }
        }
        if (isInEditMode() && !this.c && z && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            c(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.e, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.b);
        } else if (this.c || !z || getWidth() <= 0 || getHeight() <= 0 || hv.a) {
            c(canvas);
        } else {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            c(canvas);
            this.b.setXfermode(hv.c);
            if (z) {
                canvas.drawPath(this.e, this.b);
            }
            this.b.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
        }
        this.c = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.a;
        if (onTouchListener != null && onTouchListener.onTouch(this, motionEvent)) {
            return true;
        }
        if (this.f != null && motionEvent.getAction() == 0) {
            this.f.setHotspot(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(@NonNull Canvas canvas) {
        this.c = true;
        boolean zV = true ^ hv.v(this.i);
        if (hv.b) {
            ColorStateList colorStateList = this.l;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.l.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.k;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.k.getDefaultColor()));
            }
        }
        if (isInEditMode() && zV && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            d(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.e, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.b);
            return;
        }
        if (getWidth() <= 0 || getHeight() <= 0 || ((!zV || hv.a) && this.i.a())) {
            d(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        d(canvas);
        this.b.setXfermode(hv.c);
        if (zV) {
            this.e.setFillType(Path.FillType.INVERSE_WINDING);
            canvas.drawPath(this.e, this.b);
        }
        this.b.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        this.b.setXfermode(null);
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

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        uy2 uy2Var = this.f;
        if (uy2Var != null && uy2Var.c() != 2) {
            this.f.setState(getDrawableState());
        }
        se3 se3Var = this.o;
        if (se3Var != null) {
            se3Var.c(getDrawableState());
        }
    }

    public final void e(Canvas canvas) {
        this.F.setStrokeWidth(this.E * 2.0f);
        this.F.setColor(this.D.getColorForState(getDrawableState(), this.D.getDefaultColor()));
        this.e.setFillType(Path.FillType.WINDING);
        canvas.drawPath(this.e, this.F);
    }

    @Override // defpackage.ti1
    public final void f(int i, int i2, int i3, int i4) {
        this.r = i;
        this.s = i2;
        this.y = i3;
        this.z = i4;
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(@NonNull Rect rect) {
        if (this.r == -1) {
            this.r = rect.left;
        }
        if (this.s == -1) {
            this.s = rect.top;
        }
        if (this.y == -1) {
            this.y = rect.right;
        }
        if (this.z == -1) {
            this.z = rect.bottom;
        }
        rect.set(this.r, this.s, this.y, this.z);
        yb2 yb2Var = this.B;
        if (yb2Var != null) {
            yb2Var.a();
        }
        postInvalidate();
        return super.fitSystemWindows(rect);
    }

    @Override // defpackage.nm3
    public final void g(int i, int i2, int i3, int i4) {
        this.m.set(i, i2, i3, i4);
    }

    @Override // defpackage.e8
    public Animator getAnimator() {
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        if (this.C.size() != i) {
            getViews();
        }
        return indexOfChild((View) this.C.get(i2));
    }

    @Override // android.view.View, defpackage.e93
    public float getElevation() {
        return this.g;
    }

    @Override // defpackage.e93
    public ColorStateList getElevationShadowColor() {
        return this.k;
    }

    @Override // android.view.View
    public final void getHitRect(@NonNull Rect rect) {
        Matrix matrix = getMatrix();
        if (matrix.isIdentity()) {
            rect.set(getLeft(), getTop(), getRight(), getBottom());
        } else {
            this.n.set(0.0f, 0.0f, getWidth(), getHeight());
            matrix.mapRect(this.n);
            rect.set(getLeft() + ((int) this.n.left), getTop() + ((int) this.n.top), getLeft() + ((int) this.n.right), getTop() + ((int) this.n.bottom));
        }
        int i = rect.left;
        Rect rect2 = this.m;
        rect.left = i - rect2.left;
        rect.top -= rect2.top;
        rect.right += rect2.right;
        rect.bottom += rect2.bottom;
    }

    public Animator getInAnimator() {
        return this.p;
    }

    public int getInsetBottom() {
        return this.z;
    }

    public int getInsetColor() {
        return this.A;
    }

    public int getInsetLeft() {
        return this.r;
    }

    public int getInsetRight() {
        return this.y;
    }

    public int getInsetTop() {
        return this.s;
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
        return this.H;
    }

    public int getMaximumWidth() {
        return this.G;
    }

    public Animator getOutAnimator() {
        return this.q;
    }

    @Override // android.view.View
    public int getOutlineAmbientShadowColor() {
        return this.k.getDefaultColor();
    }

    @Override // android.view.View
    public int getOutlineSpotShadowColor() {
        return this.l.getDefaultColor();
    }

    @Override // defpackage.bz2
    public uy2 getRippleDrawable() {
        return this.f;
    }

    @Override // defpackage.t93
    public h93 getShapeModel() {
        return this.i;
    }

    @Override // defpackage.te3
    public se3 getStateAnimator() {
        return this.o;
    }

    public ColorStateList getStroke() {
        return this.D;
    }

    public float getStrokeWidth() {
        return this.E;
    }

    public Rect getTouchMargin() {
        return this.m;
    }

    @Override // android.view.View, defpackage.e93
    public float getTranslationZ() {
        return this.h;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    public List<View> getViews() {
        this.C.clear();
        for (int i = 0; i < getChildCount(); i++) {
            this.C.add(getChildAt(i));
        }
        return this.C;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<gc2>] */
    public final void h() {
        ?? r0 = this.I;
        if (r0 == 0) {
            return;
        }
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            ((gc2) it.next()).a();
        }
    }

    public final void i(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.l, R.attr.carbon_constraintLayoutStyle, R.style.carbon_ConstraintLayout);
        hv.n(this, typedArrayObtainStyledAttributes, R);
        hv.r(this, typedArrayObtainStyledAttributes, K);
        hv.i(this, typedArrayObtainStyledAttributes, L);
        hv.u(this, typedArrayObtainStyledAttributes, M);
        hv.p(this, typedArrayObtainStyledAttributes, N);
        hv.q(this, typedArrayObtainStyledAttributes, Q);
        hv.s(this, typedArrayObtainStyledAttributes, O);
        hv.k(this, typedArrayObtainStyledAttributes, P);
        typedArrayObtainStyledAttributes.recycle();
        setChildrenDrawingOrderEnabled(true);
        setClipToPadding(false);
    }

    @Override // android.view.View
    public final void invalidate(@NonNull Rect rect) {
        super.invalidate(rect);
        j();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        super.invalidateDrawable(drawable);
        j();
    }

    public final void j() {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.f;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).invalidate();
        }
        if (this.g > 0.0f || !hv.v(this.i)) {
            ((View) getParent()).invalidate();
        }
    }

    public final void k(long j) {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.f;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
        if (this.g > 0.0f || !hv.v(this.i)) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
    }

    public final void l() {
        if (hv.a) {
            setClipToOutline(true);
            setOutlineProvider(new a());
        }
        this.d.set(0, 0, getWidth(), getHeight());
        this.j.e(this.d, this.e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hf3.b(this.J).a(j80.b);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hf3 hf3VarB = hf3.b(this.J);
        while (hf3VarB.a.hasNext()) {
            ((dl) hf3VarB.a.next()).getClass();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        l();
        uy2 uy2Var = this.f;
        if (uy2Var != null) {
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > this.G || getMeasuredHeight() > this.H) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.G;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            }
            int measuredHeight = getMeasuredHeight();
            int i4 = this.H;
            if (measuredHeight > i4) {
                i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            }
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j) {
        super.postInvalidateDelayed(j);
        k(j);
    }

    @Override // android.view.View
    public void setAlpha(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        super.setAlpha(f);
        j();
        h();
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
        uy2 uy2Var = this.f;
        if (uy2Var != null && uy2Var.c() == 2) {
            this.f.setCallback(null);
            this.f = null;
        }
        super.setBackgroundDrawable(drawable);
    }

    public void setCornerCut(float f) {
        this.i.b(new rc0(f));
        setShapeModel(this.i);
    }

    public void setCornerRadius(float f) {
        this.i.b(new mz2(f));
        setShapeModel(this.i);
    }

    @Override // android.view.View, defpackage.e93
    public void setElevation(float f) {
        if (hv.b) {
            super.setElevation(f);
            super.setTranslationZ(this.h);
        } else if (hv.a) {
            if (this.k == null || this.l == null) {
                super.setElevation(f);
                super.setTranslationZ(this.h);
            } else {
                super.setElevation(0.0f);
                super.setTranslationZ(0.0f);
            }
        } else if (f != this.g && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.g = f;
    }

    @Override // defpackage.e93
    public void setElevationShadowColor(ColorStateList colorStateList) {
        this.l = colorStateList;
        this.k = colorStateList;
        setElevation(this.g);
        setTranslationZ(this.h);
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
        Animator animator2 = this.p;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.p = animator;
        if (animator != null) {
            animator.setTarget(this);
        }
    }

    public void setInsetBottom(int i) {
        this.z = i;
    }

    @Override // defpackage.ti1
    public void setInsetColor(int i) {
        this.A = i;
    }

    public void setInsetLeft(int i) {
        this.r = i;
    }

    public void setInsetRight(int i) {
        this.y = i;
    }

    public void setInsetTop(int i) {
        this.s = i;
    }

    @Override // defpackage.j12
    public void setMaximumHeight(int i) {
        this.H = i;
        requestLayout();
    }

    @Override // defpackage.j12
    public void setMaximumWidth(int i) {
        this.G = i;
        requestLayout();
    }

    public void setOnDispatchTouchListener(View.OnTouchListener onTouchListener) {
        this.a = onTouchListener;
    }

    public void setOnInsetsChangedListener(yb2 yb2Var) {
        this.B = yb2Var;
    }

    @Override // defpackage.e8
    public void setOutAnimator(Animator animator) {
        Animator animator2 = this.q;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.q = animator;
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
        j();
        h();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        super.setPivotY(f);
        j();
        h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bz2
    public void setRippleDrawable(uy2 uy2Var) {
        uy2 uy2Var2 = this.f;
        if (uy2Var2 != null) {
            uy2Var2.setCallback(null);
            if (this.f.c() == 2) {
                super.setBackgroundDrawable(this.f.getBackground());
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
        this.f = uy2Var;
    }

    @Override // android.view.View
    public void setRotation(float f) {
        super.setRotation(f);
        j();
        h();
    }

    @Override // android.view.View
    public void setRotationX(float f) {
        super.setRotationX(f);
        j();
        h();
    }

    @Override // android.view.View
    public void setRotationY(float f) {
        super.setRotationY(f);
        j();
        h();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        j();
        h();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        j();
        h();
    }

    @Override // defpackage.t93
    public void setShapeModel(h93 h93Var) {
        if (!hv.a) {
            postInvalidate();
        }
        this.i = h93Var;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        l();
    }

    @Override // defpackage.gg3
    public void setStroke(ColorStateList colorStateList) {
        this.D = colorStateList;
        if (colorStateList != null && this.F == null) {
            Paint paint = new Paint(1);
            this.F = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
    }

    @Override // defpackage.gg3
    public void setStrokeWidth(float f) {
        this.E = f;
    }

    public void setTouchMarginBottom(int i) {
        this.m.bottom = i;
    }

    public void setTouchMarginLeft(int i) {
        this.m.left = i;
    }

    public void setTouchMarginRight(int i) {
        this.m.right = i;
    }

    public void setTouchMarginTop(int i) {
        this.m.top = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        j();
        h();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        j();
        h();
    }

    @Override // android.view.View, defpackage.e93
    public void setTranslationZ(float f) {
        float f2 = this.h;
        if (f == f2) {
            return;
        }
        if (hv.b) {
            super.setTranslationZ(f);
        } else if (hv.a) {
            if (this.k == null || this.l == null) {
                super.setTranslationZ(f);
            } else {
                super.setTranslationZ(0.0f);
            }
        } else if (f != f2 && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.h = f;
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

    @Override // android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || this.f == drawable;
    }

    @Override // defpackage.e93
    public void setOutlineAmbientShadowColor(ColorStateList colorStateList) {
        this.k = colorStateList;
        if (hv.b) {
            super.setOutlineAmbientShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.g);
            setTranslationZ(this.h);
        }
    }

    @Override // defpackage.e93
    public void setOutlineSpotShadowColor(ColorStateList colorStateList) {
        this.l = colorStateList;
        if (hv.b) {
            super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.g);
            setTranslationZ(this.h);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        j();
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j, int i, int i2, int i3, int i4) {
        super.postInvalidateDelayed(j, i, i2, i3, i4);
        k(j);
    }

    public void setElevationShadowColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        this.l = colorStateListValueOf;
        this.k = colorStateListValueOf;
        setElevation(this.g);
        setTranslationZ(this.h);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        j();
    }

    public void setStroke(int i) {
        setStroke(ColorStateList.valueOf(i));
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.l, i, 30), attributeSet, i);
        this.b = new Paint(3);
        this.c = false;
        this.d = new Rect();
        this.e = new Path();
        this.g = 0.0f;
        this.h = 0.0f;
        this.i = new h93();
        this.j = new a12(this.i);
        this.m = new Rect();
        this.n = new RectF();
        this.o = new se3(this);
        this.p = null;
        this.q = null;
        this.r = -1;
        this.s = -1;
        this.y = -1;
        this.z = -1;
        this.C = new ArrayList();
        this.G = Integer.MAX_VALUE;
        this.H = Integer.MAX_VALUE;
        this.I = new ArrayList();
        this.J = new ArrayList();
        i(attributeSet);
    }
}
