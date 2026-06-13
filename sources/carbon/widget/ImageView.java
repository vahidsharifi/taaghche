package carbon.widget;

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
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageHelper;
import androidx.core.view.ViewCompat;
import carbon.animation.AnimatedColorStateList;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.a12;
import defpackage.a6;
import defpackage.bz2;
import defpackage.dt3;
import defpackage.e8;
import defpackage.e93;
import defpackage.gc2;
import defpackage.gg3;
import defpackage.h61;
import defpackage.h93;
import defpackage.hv;
import defpackage.j12;
import defpackage.mz2;
import defpackage.n6;
import defpackage.nl3;
import defpackage.nm3;
import defpackage.nv;
import defpackage.ps;
import defpackage.qs;
import defpackage.rc0;
import defpackage.rs;
import defpackage.se3;
import defpackage.t93;
import defpackage.te3;
import defpackage.uy2;
import defpackage.z5;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class ImageView extends android.widget.ImageView implements e93, bz2, nm3, te3, e8, t93, nl3, gg3, j12 {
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
    public Paint a;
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
            if (hv.v(ImageView.this.g)) {
                outline.setRect(0, 0, ImageView.this.getWidth(), ImageView.this.getHeight());
                return;
            }
            ImageView imageView = ImageView.this;
            imageView.h.setBounds(0, 0, imageView.getWidth(), ImageView.this.getHeight());
            ImageView.this.h.getOutline(outline);
        }
    }

    public ImageView(Context context) {
        super(nv.a(context), null, R.attr.carbon_imageViewStyle);
        this.a = new Paint(3);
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
        this.z = new rs(this, 1);
        this.A = new n6(this, 3);
        this.E = Integer.MAX_VALUE;
        this.F = Integer.MAX_VALUE;
        this.G = new ArrayList();
        f(null, R.attr.carbon_imageViewStyle);
    }

    public static /* synthetic */ void a(ImageView imageView) {
        imageView.j();
        ViewCompat.postInvalidateOnAnimation(imageView);
    }

    public static /* synthetic */ void c(ImageView imageView) {
        imageView.l();
        ViewCompat.postInvalidateOnAnimation(imageView);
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

    public final void d(@NonNull Canvas canvas) {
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

    @Override // android.view.View
    public final boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        if (this.d != null && motionEvent.getAction() == 0) {
            this.d.setHotspot(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(@NonNull Canvas canvas) {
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
        if (isInEditMode() && z && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            d(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.c, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.a);
            return;
        }
        if (getWidth() <= 0 || getHeight() <= 0 || ((!z || hv.a) && this.g.a())) {
            d(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        d(canvas);
        this.a.setXfermode(hv.c);
        if (z) {
            this.c.setFillType(Path.FillType.INVERSE_WINDING);
            canvas.drawPath(this.c, this.a);
        }
        this.a.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        this.a.setXfermode(null);
    }

    @Override // android.widget.ImageView, android.view.View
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

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<gc2>] */
    public final void e() {
        ?? r0 = this.G;
        if (r0 == 0) {
            return;
        }
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            ((gc2) it.next()).a();
        }
    }

    public final void f(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.C, i, R.style.carbon_ImageView);
        for (int i2 = 0; i2 < typedArrayObtainStyledAttributes.getIndexCount(); i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 2) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                if (resourceId != 0 && getContext().getResources().getResourceTypeName(resourceId).equals("raw")) {
                    if (isInEditMode()) {
                        setImageResource(R.drawable.carbon_iconplaceholder);
                    } else {
                        setImageDrawable(new dt3(getResources(), resourceId));
                    }
                }
            } else if (index == 0) {
                setEnabled(typedArrayObtainStyledAttributes.getBoolean(index, true));
            }
        }
        new AppCompatImageHelper(this).loadFromAttributes(attributeSet, i);
        hv.l(this, typedArrayObtainStyledAttributes, 1);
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

    public final void h() {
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

    public final void i(long j) {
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

    @Override // android.view.View
    public final void invalidate(@NonNull Rect rect) {
        super.invalidate(rect);
        h();
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        super.invalidateDrawable(drawable);
        h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final void j() {
        Object background = getBackground();
        boolean z = background instanceof uy2;
        ?? background2 = background;
        if (z) {
            background2 = ((uy2) background).getBackground();
        }
        if (background2 == 0) {
            return;
        }
        hv.w(background2, this.r);
        hv.y(background2, this.s);
        if (background2.isStateful()) {
            background2.setState(getDrawableState());
        }
    }

    public final void k() {
        if (hv.a) {
            setClipToOutline(true);
            setOutlineProvider(new a());
        }
        this.b.set(0, 0, getWidth(), getHeight());
        this.h.e(this.b, this.c);
    }

    public final void l() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        hv.w(drawable, this.p);
        hv.y(drawable, this.q);
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        k();
        uy2 uy2Var = this.d;
        if (uy2Var != null) {
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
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
        i(j);
    }

    @Override // android.view.View
    public void setAlpha(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        super.setAlpha(f);
        h();
        e();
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
        j();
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
        j();
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        this.s = mode;
        j();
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

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        super.setImageDrawable(drawable);
        l();
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        if (i == 0 || !getContext().getResources().getResourceTypeName(i).equals("raw")) {
            super.setImageResource(i);
        } else {
            setImageDrawable(new dt3(getResources(), i));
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
        h();
        e();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        super.setPivotY(f);
        h();
        e();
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
        h();
        e();
    }

    @Override // android.view.View
    public void setRotationX(float f) {
        super.setRotationX(f);
        h();
        e();
    }

    @Override // android.view.View
    public void setRotationY(float f) {
        super.setRotationY(f);
        h();
        e();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        h();
        e();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        h();
        e();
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
        k();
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
        l();
    }

    @Override // defpackage.nl3
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.q = mode;
        l();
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
        h();
        e();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        h();
        e();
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

    @Override // android.widget.ImageView, android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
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
        h();
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j, int i, int i2, int i3, int i4) {
        super.postInvalidateDelayed(j, i, i2, i3, i4);
        i(j);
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
        h();
    }

    public void setStroke(int i) {
        setStroke(ColorStateList.valueOf(i));
    }

    public ImageView(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.C, R.attr.carbon_imageViewStyle, 30), attributeSet, R.attr.carbon_imageViewStyle);
        this.a = new Paint(3);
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
        this.z = new ps(this, 1);
        this.A = new a6(this, 2);
        this.E = Integer.MAX_VALUE;
        this.F = Integer.MAX_VALUE;
        this.G = new ArrayList();
        f(attributeSet, R.attr.carbon_imageViewStyle);
    }

    public ImageView(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.C, i, 30), attributeSet, i);
        this.a = new Paint(3);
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
        int i2 = 2;
        this.z = new qs(this, i2);
        this.A = new z5(this, i2);
        this.E = Integer.MAX_VALUE;
        this.F = Integer.MAX_VALUE;
        this.G = new ArrayList();
        f(attributeSet, i);
    }
}
