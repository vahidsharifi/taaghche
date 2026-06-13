package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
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
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import carbon.animation.AnimatedColorStateList;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class ut3 extends View implements e93, bz2, nm3, te3, e8, t93, nl3, gg3, j12 {
    public static int[] H = {24, 27, 25, 26};
    public static int[] I = {20, 23};
    public static int[] J = {33, 35, 37, 36, 34};
    public static int[] K = {31, 32, 4, 5, 3};
    public static int[] L = {28, 29};
    public static int[] M = {15, 14, 13, 12, 11, 10, 9, 8, 7, 6};
    public static int[] N = {22, 21};
    public static int[] O = {16, 18, 17, 19};
    public ValueAnimator.AnimatorUpdateListener A;
    public ColorStateList B;
    public float C;
    public Paint D;
    public int E;
    public int F;
    public List<gc2> G;
    public TextPaint a;
    public Rect b;
    public Path c;
    public uy2 d;
    public float e;
    public float f;
    public h93 g;
    public a12 h;
    public ColorStateList i;
    public ColorStateList j;
    public Rect k;
    public final RectF l;
    public se3 m;
    public Animator n;
    public Animator o;
    public ColorStateList p;
    public PorterDuff.Mode q;
    public ColorStateList r;
    public PorterDuff.Mode s;
    public boolean y;
    public ValueAnimator.AnimatorUpdateListener z;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            if (hv.v(ut3.this.g)) {
                outline.setRect(0, 0, ut3.this.getWidth(), ut3.this.getHeight());
                return;
            }
            ut3 ut3Var = ut3.this;
            ut3Var.h.setBounds(0, 0, ut3Var.getWidth(), ut3.this.getHeight());
            ut3.this.h.getOutline(outline);
        }
    }

    public ut3(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.W, 0, 30), attributeSet);
        this.a = new TextPaint(3);
        this.b = new Rect();
        this.c = new Path();
        this.e = 0.0f;
        this.f = 0.0f;
        this.g = new h93();
        this.h = new a12(this.g);
        this.k = new Rect();
        this.l = new RectF();
        this.m = new se3(this);
        this.n = null;
        this.o = null;
        this.z = new c6(this, 2);
        this.A = new d6(this, 1);
        this.E = Integer.MAX_VALUE;
        this.F = Integer.MAX_VALUE;
        this.G = new ArrayList();
        d(attributeSet, 0);
    }

    public final void a(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.B != null) {
            this.D.setStrokeWidth(this.C * 2.0f);
            this.D.setColor(this.B.getColorForState(getDrawableState(), this.B.getDefaultColor()));
            this.c.setFillType(Path.FillType.WINDING);
            canvas.drawPath(this.c, this.D);
        }
        uy2 uy2Var = this.d;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.d.draw(canvas);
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
            this.a.setAlpha((int) (fA * 127.0f));
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.a, 31);
            Matrix matrix = getMatrix();
            this.h.setTintList(this.j);
            this.h.setAlpha(68);
            this.h.f(translationZ);
            float f = translationZ / 2.0f;
            this.h.setBounds(getLeft(), (int) (getTop() + f), getRight(), (int) (getBottom() + f));
            this.h.draw(canvas);
            if (iSaveLayer != 0) {
                canvas.translate(getLeft(), getTop());
                canvas.concat(matrix);
                this.a.setXfermode(hv.c);
            }
            if (z) {
                this.c.setFillType(Path.FillType.WINDING);
                canvas.drawPath(this.c, this.a);
            }
            if (iSaveLayer != 0) {
                canvas.restoreToCount(iSaveLayer);
                this.a.setXfermode(null);
                this.a.setAlpha(255);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<gc2>] */
    public final void c() {
        ?? r0 = this.G;
        if (r0 == 0) {
            return;
        }
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            ((gc2) it.next()).a();
        }
    }

    public final void d(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.W, i, R.style.carbon_View);
        hv.r(this, typedArrayObtainStyledAttributes, H);
        hv.n(this, typedArrayObtainStyledAttributes, O);
        hv.t(this, typedArrayObtainStyledAttributes, K);
        hv.i(this, typedArrayObtainStyledAttributes, I);
        hv.u(this, typedArrayObtainStyledAttributes, J);
        hv.q(this, typedArrayObtainStyledAttributes, N);
        hv.s(this, typedArrayObtainStyledAttributes, L);
        hv.k(this, typedArrayObtainStyledAttributes, M);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        if (this.d != null && motionEvent.getAction() == 0) {
            this.d.setHotspot(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@NonNull Canvas canvas) {
        boolean z = !hv.v(this.g);
        if (hv.b) {
            ColorStateList colorStateList = this.j;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.j.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.i;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.i.getDefaultColor()));
            }
        }
        if (!isInEditMode()) {
            if (getWidth() <= 0 || getHeight() <= 0 || ((!z || hv.a) && this.g.a())) {
                a(canvas);
                return;
            }
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            a(canvas);
            this.a.setXfermode(hv.c);
            if (z) {
                this.c.setFillType(Path.FillType.INVERSE_WINDING);
                canvas.drawPath(this.c, this.a);
            }
            this.a.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
            this.a.setXfermode(null);
            return;
        }
        if (!z || getWidth() <= 0 || getHeight() <= 0) {
            a(canvas);
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        a(new Canvas(bitmapCreateBitmap));
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap2).drawPath(this.c, new Paint(-1));
        for (int i = 0; i < getWidth(); i++) {
            for (int i2 = 0; i2 < getHeight(); i2++) {
                bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
            }
        }
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.a);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        uy2 uy2Var = this.d;
        if (uy2Var != null && uy2Var.c() != 2) {
            this.d.setState(getDrawableState());
        }
        se3 se3Var = this.m;
        if (se3Var != null) {
            se3Var.c(getDrawableState());
        }
        ColorStateList colorStateList = this.p;
        if (colorStateList != null && (colorStateList instanceof AnimatedColorStateList)) {
            ((AnimatedColorStateList) colorStateList).c(getDrawableState());
        }
        ColorStateList colorStateList2 = this.r;
        if (colorStateList2 == null || !(colorStateList2 instanceof AnimatedColorStateList)) {
            return;
        }
        ((AnimatedColorStateList) colorStateList2).c(getDrawableState());
    }

    public final void e() {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.d;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).invalidate();
        }
        if (this.e > 0.0f || !hv.v(this.g)) {
            ((View) getParent()).invalidate();
        }
    }

    public final void f(long j) {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.d;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
        if (this.e > 0.0f || !hv.v(this.g)) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
    }

    @Override // defpackage.nm3
    public final void g(int i, int i2, int i3, int i4) {
        this.k.set(i, i2, i3, i4);
    }

    @Override // defpackage.e8
    public Animator getAnimator() {
        return null;
    }

    @Override // defpackage.nl3
    public ColorStateList getBackgroundTint() {
        return this.r;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.s;
    }

    @Override // android.view.View, defpackage.e93
    public float getElevation() {
        return this.e;
    }

    @Override // defpackage.e93
    public ColorStateList getElevationShadowColor() {
        return this.i;
    }

    @Override // android.view.View
    public final void getHitRect(@NonNull Rect rect) {
        Matrix matrix = getMatrix();
        if (matrix.isIdentity()) {
            rect.set(getLeft(), getTop(), getRight(), getBottom());
        } else {
            this.l.set(0.0f, 0.0f, getWidth(), getHeight());
            matrix.mapRect(this.l);
            rect.set(getLeft() + ((int) this.l.left), getTop() + ((int) this.l.top), getLeft() + ((int) this.l.right), getTop() + ((int) this.l.bottom));
        }
        int i = rect.left;
        Rect rect2 = this.k;
        rect.left = i - rect2.left;
        rect.top -= rect2.top;
        rect.right += rect2.right;
        rect.bottom += rect2.bottom;
    }

    public Animator getInAnimator() {
        return this.n;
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
        return this.F;
    }

    public int getMaximumWidth() {
        return this.E;
    }

    public Animator getOutAnimator() {
        return this.o;
    }

    @Override // android.view.View
    public int getOutlineAmbientShadowColor() {
        return this.i.getDefaultColor();
    }

    @Override // android.view.View
    public int getOutlineSpotShadowColor() {
        return this.j.getDefaultColor();
    }

    @Override // defpackage.bz2
    public uy2 getRippleDrawable() {
        return this.d;
    }

    @Override // defpackage.t93
    public h93 getShapeModel() {
        return this.g;
    }

    @Override // defpackage.te3
    public se3 getStateAnimator() {
        return this.m;
    }

    public ColorStateList getStroke() {
        return this.B;
    }

    public float getStrokeWidth() {
        return this.C;
    }

    public ColorStateList getTint() {
        return this.p;
    }

    public PorterDuff.Mode getTintMode() {
        return this.q;
    }

    public Rect getTouchMargin() {
        return this.k;
    }

    @Override // android.view.View, defpackage.e93
    public float getTranslationZ() {
        return this.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final void h() {
        PorterDuff.Mode mode;
        Object background = getBackground();
        boolean z = background instanceof uy2;
        ?? background2 = background;
        if (z) {
            background2 = ((uy2) background).getBackground();
        }
        if (background2 == 0) {
            return;
        }
        ColorStateList colorStateList = this.r;
        if (colorStateList == null || (mode = this.s) == null) {
            hv.w(background2, null);
        } else {
            hv.x(background2, colorStateList, mode);
        }
        if (background2.isStateful()) {
            background2.setState(getDrawableState());
        }
    }

    public final void i() {
        if (hv.a) {
            setClipToOutline(true);
            setOutlineProvider(new a());
        }
        this.b.set(0, 0, getWidth(), getHeight());
        this.h.e(this.b, this.c);
    }

    @Override // android.view.View
    public final void invalidate(@NonNull Rect rect) {
        super.invalidate(rect);
        e();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        super.invalidateDrawable(drawable);
        e();
    }

    public void j() {
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        i();
        uy2 uy2Var = this.d;
        if (uy2Var != null) {
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > this.E || getMeasuredHeight() > this.F) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.E;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            }
            int measuredHeight = getMeasuredHeight();
            int i4 = this.F;
            if (measuredHeight > i4) {
                i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            }
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j) {
        super.postInvalidateDelayed(j);
        f(j);
    }

    @Override // android.view.View
    public void setAlpha(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        super.setAlpha(f);
        e();
        c();
    }

    @Override // defpackage.nl3
    public void setAnimateColorChangesEnabled(boolean z) {
        this.y = z;
        ColorStateList colorStateList = this.p;
        if (colorStateList != null && !(colorStateList instanceof AnimatedColorStateList)) {
            setTintList(AnimatedColorStateList.a(colorStateList, this.z));
        }
        ColorStateList colorStateList2 = this.r;
        if (colorStateList2 == null || (colorStateList2 instanceof AnimatedColorStateList)) {
            return;
        }
        setBackgroundTintList(AnimatedColorStateList.a(colorStateList2, this.A));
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
        uy2 uy2Var = this.d;
        if (uy2Var != null && uy2Var.c() == 2) {
            this.d.setCallback(null);
            this.d = null;
        }
        super.setBackgroundDrawable(drawable);
        h();
    }

    public void setBackgroundTint(int i) {
        setBackgroundTintList(ColorStateList.valueOf(i));
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.y && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.A);
        }
        this.r = colorStateList;
        h();
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        this.s = mode;
        h();
    }

    public void setCornerCut(float f) {
        this.g.b(new rc0(f));
        setShapeModel(this.g);
    }

    public void setCornerRadius(float f) {
        this.g.b(new mz2(f));
        setShapeModel(this.g);
    }

    @Override // android.view.View, defpackage.e93
    public void setElevation(float f) {
        if (hv.b) {
            super.setElevation(f);
            super.setTranslationZ(this.f);
        } else if (hv.a) {
            if (this.i == null || this.j == null) {
                super.setElevation(f);
                super.setTranslationZ(this.f);
            } else {
                super.setElevation(0.0f);
                super.setTranslationZ(0.0f);
            }
        } else if (f != this.e && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.e = f;
    }

    @Override // defpackage.e93
    public void setElevationShadowColor(ColorStateList colorStateList) {
        this.j = colorStateList;
        this.i = colorStateList;
        setElevation(this.e);
        setTranslationZ(this.f);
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
        Animator animator2 = this.n;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.n = animator;
        if (animator != null) {
            animator.setTarget(this);
        }
    }

    @Override // defpackage.j12
    public void setMaximumHeight(int i) {
        this.F = i;
        requestLayout();
    }

    @Override // defpackage.j12
    public void setMaximumWidth(int i) {
        this.E = i;
        requestLayout();
    }

    @Override // defpackage.e8
    public void setOutAnimator(Animator animator) {
        Animator animator2 = this.o;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.o = animator;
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
        e();
        c();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        super.setPivotY(f);
        e();
        c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bz2
    public void setRippleDrawable(uy2 uy2Var) {
        uy2 uy2Var2 = this.d;
        if (uy2Var2 != null) {
            uy2Var2.setCallback(null);
            if (this.d.c() == 2) {
                super.setBackgroundDrawable(this.d.getBackground());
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
        this.d = uy2Var;
    }

    @Override // android.view.View
    public void setRotation(float f) {
        super.setRotation(f);
        e();
        c();
    }

    @Override // android.view.View
    public void setRotationX(float f) {
        super.setRotationX(f);
        e();
        c();
    }

    @Override // android.view.View
    public void setRotationY(float f) {
        super.setRotationY(f);
        e();
        c();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        e();
        c();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        e();
        c();
    }

    @Override // defpackage.t93
    public void setShapeModel(h93 h93Var) {
        if (!hv.a) {
            postInvalidate();
        }
        this.g = h93Var;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        i();
    }

    @Override // defpackage.gg3
    public void setStroke(ColorStateList colorStateList) {
        this.B = colorStateList;
        if (colorStateList != null && this.D == null) {
            Paint paint = new Paint(1);
            this.D = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
    }

    @Override // defpackage.gg3
    public void setStrokeWidth(float f) {
        this.C = f;
    }

    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // defpackage.nl3
    public void setTintList(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = null;
        } else if (this.y && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.z);
        }
        this.p = colorStateList;
        j();
    }

    @Override // defpackage.nl3
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.q = mode;
        j();
    }

    public void setTouchMarginBottom(int i) {
        this.k.bottom = i;
    }

    public void setTouchMarginLeft(int i) {
        this.k.left = i;
    }

    public void setTouchMarginRight(int i) {
        this.k.right = i;
    }

    public void setTouchMarginTop(int i) {
        this.k.top = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        e();
        c();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        e();
        c();
    }

    @Override // android.view.View, defpackage.e93
    public void setTranslationZ(float f) {
        float f2 = this.f;
        if (f == f2) {
            return;
        }
        if (hv.b) {
            super.setTranslationZ(f);
        } else if (hv.a) {
            if (this.i == null || this.j == null) {
                super.setTranslationZ(f);
            } else {
                super.setTranslationZ(0.0f);
            }
        } else if (f != f2 && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.f = f;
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
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || this.d == drawable;
    }

    @Override // defpackage.e93
    public void setOutlineAmbientShadowColor(ColorStateList colorStateList) {
        this.i = colorStateList;
        if (hv.b) {
            super.setOutlineAmbientShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.e);
            setTranslationZ(this.f);
        }
    }

    @Override // defpackage.e93
    public void setOutlineSpotShadowColor(ColorStateList colorStateList) {
        this.j = colorStateList;
        if (hv.b) {
            super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.e);
            setTranslationZ(this.f);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        e();
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j, int i, int i2, int i3, int i4) {
        super.postInvalidateDelayed(j, i, i2, i3, i4);
        f(j);
    }

    public void setElevationShadowColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        this.j = colorStateListValueOf;
        this.i = colorStateListValueOf;
        setElevation(this.e);
        setTranslationZ(this.f);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        e();
    }

    public void setStroke(int i) {
        setStroke(ColorStateList.valueOf(i));
    }

    public ut3(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.W, i, 30), attributeSet, i);
        this.a = new TextPaint(3);
        this.b = new Rect();
        this.c = new Path();
        this.e = 0.0f;
        this.f = 0.0f;
        this.g = new h93();
        this.h = new a12(this.g);
        this.k = new Rect();
        this.l = new RectF();
        this.m = new se3(this);
        this.n = null;
        this.o = null;
        this.z = new tt3(this, 0);
        this.A = new l6(this, 1);
        this.E = Integer.MAX_VALUE;
        this.F = Integer.MAX_VALUE;
        this.G = new ArrayList();
        d(attributeSet, i);
    }
}
