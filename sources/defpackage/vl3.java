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
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.Toolbar;
import carbon.widget.ImageView;
import carbon.widget.TextView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class vl3 extends Toolbar implements e93, bz2, nm3, te3, e8, t93, ti1, gg3, j12 {
    public static int[] N = {20, 23};
    public static int[] O = {24, 25};
    public static int[] P = {14, 13, 12, 11, 10, 9, 8, 7, 6, 5};
    public static int[] Q = {22, 21};
    public static int[] R = {15, 17, 16, 18};
    public int A;
    public int B;
    public int C;
    public int D;
    public yb2 E;
    public List<View> F;
    public ColorStateList G;
    public float H;
    public Paint I;
    public int J;
    public int K;
    public List<gc2> L;
    public List<dl> M;
    public ViewGroup a;
    public ImageView b;
    public TextView c;
    public View.OnTouchListener d;
    public Paint e;
    public boolean f;
    public Rect g;
    public Path h;
    public uy2 i;
    public float j;
    public float k;
    public h93 l;
    public a12 m;
    public ColorStateList n;
    public ColorStateList o;
    public Rect p;
    public final RectF q;
    public se3 r;
    public Animator s;
    public Animator y;
    public int z;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            if (hv.v(vl3.this.l)) {
                outline.setRect(0, 0, vl3.this.getWidth(), vl3.this.getHeight());
                return;
            }
            vl3 vl3Var = vl3.this;
            vl3Var.m.setBounds(0, 0, vl3Var.getWidth(), vl3.this.getHeight());
            vl3.this.m.getOutline(outline);
        }
    }

    public vl3(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.V, R.attr.toolbarStyle, 26), attributeSet, R.attr.toolbarStyle);
        this.e = new Paint(3);
        this.f = false;
        this.g = new Rect();
        this.h = new Path();
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = new h93();
        this.m = new a12(this.l);
        this.p = new Rect();
        this.q = new RectF();
        this.r = new se3(this);
        this.s = null;
        this.y = null;
        this.z = -1;
        this.A = -1;
        this.B = -1;
        this.C = -1;
        this.F = new ArrayList();
        this.J = Integer.MAX_VALUE;
        this.K = Integer.MAX_VALUE;
        this.L = new ArrayList();
        this.M = new ArrayList();
        i(attributeSet, R.attr.toolbarStyle);
    }

    public final void a(@NonNull Canvas canvas) {
        Collections.sort(getViews(), new op0());
        super.dispatchDraw(canvas);
        if (this.G != null) {
            d(canvas);
        }
        uy2 uy2Var = this.i;
        if (uy2Var != null && uy2Var.c() == 1) {
            this.i.draw(canvas);
        }
        int i = this.D;
        if (i != 0) {
            this.e.setColor(i);
            this.e.setAlpha(255);
            int i2 = this.z;
            if (i2 != 0) {
                canvas.drawRect(0.0f, 0.0f, i2, getHeight(), this.e);
            }
            if (this.A != 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), this.A, this.e);
            }
            if (this.B != 0) {
                canvas.drawRect(getWidth() - this.B, 0.0f, getWidth(), getHeight(), this.e);
            }
            if (this.C != 0) {
                canvas.drawRect(0.0f, getHeight() - this.C, getWidth(), getHeight(), this.e);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(@NonNull View view, int i, ViewGroup.LayoutParams layoutParams) {
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            viewGroup.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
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
            this.e.setAlpha((int) (fA * 127.0f));
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.e, 31);
            Matrix matrix = getMatrix();
            this.m.setTintList(this.o);
            this.m.setAlpha(68);
            this.m.f(translationZ);
            float f = translationZ / 2.0f;
            this.m.setBounds(getLeft(), (int) (getTop() + f), getRight(), (int) (getBottom() + f));
            this.m.draw(canvas);
            if (iSaveLayer != 0) {
                canvas.translate(getLeft(), getTop());
                canvas.concat(matrix);
                this.e.setXfermode(hv.c);
            }
            if (z) {
                this.h.setFillType(Path.FillType.WINDING);
                canvas.drawPath(this.h, this.e);
            }
            if (iSaveLayer != 0) {
                canvas.restoreToCount(iSaveLayer);
                this.e.setXfermode(null);
                this.e.setAlpha(255);
            }
        }
    }

    public final void c(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.G != null) {
            d(canvas);
        }
        uy2 uy2Var = this.i;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.i.draw(canvas);
    }

    public final void d(Canvas canvas) {
        this.I.setStrokeWidth(this.H * 2.0f);
        this.I.setColor(this.G.getColorForState(getDrawableState(), this.G.getDefaultColor()));
        this.h.setFillType(Path.FillType.WINDING);
        canvas.drawPath(this.h, this.I);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(@NonNull Canvas canvas) {
        boolean z = !hv.v(this.l);
        if (hv.b) {
            ColorStateList colorStateList = this.o;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.o.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.n;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.n.getDefaultColor()));
            }
        }
        if (isInEditMode() && !this.f && z && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            a(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.h, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.e);
        } else if (this.f || !z || getWidth() <= 0 || getHeight() <= 0 || hv.a) {
            a(canvas);
        } else {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            a(canvas);
            this.e.setXfermode(hv.c);
            if (z) {
                canvas.drawPath(this.h, this.e);
            }
            this.e.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
        }
        this.f = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.d;
        if (onTouchListener != null && onTouchListener.onTouch(this, motionEvent)) {
            return true;
        }
        if (this.i != null && motionEvent.getAction() == 0) {
            this.i.setHotspot(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(@NonNull Canvas canvas) {
        this.f = true;
        boolean zV = true ^ hv.v(this.l);
        if (hv.b) {
            ColorStateList colorStateList = this.o;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.o.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.n;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.n.getDefaultColor()));
            }
        }
        if (isInEditMode() && zV && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            c(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.h, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.e);
            return;
        }
        if (getWidth() <= 0 || getHeight() <= 0 || ((!zV || hv.a) && this.l.a())) {
            c(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        c(canvas);
        this.e.setXfermode(hv.c);
        if (zV) {
            this.h.setFillType(Path.FillType.INVERSE_WINDING);
            canvas.drawPath(this.h, this.e);
        }
        this.e.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        this.e.setXfermode(null);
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
        uy2 uy2Var = this.i;
        if (uy2Var != null && uy2Var.c() != 2) {
            this.i.setState(getDrawableState());
        }
        se3 se3Var = this.r;
        if (se3Var != null) {
            se3Var.c(getDrawableState());
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<gc2>] */
    public final void e() {
        ?? r0 = this.L;
        if (r0 == 0) {
            return;
        }
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            ((gc2) it.next()).a();
        }
    }

    @Override // defpackage.ti1
    public final void f(int i, int i2, int i3, int i4) {
        this.z = i;
        this.A = i2;
        this.B = i3;
        this.C = i4;
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(@NonNull Rect rect) {
        if (this.z == -1) {
            this.z = rect.left;
        }
        if (this.A == -1) {
            this.A = rect.top;
        }
        if (this.B == -1) {
            this.B = rect.right;
        }
        if (this.C == -1) {
            this.C = rect.bottom;
        }
        rect.set(this.z, this.A, this.B, this.C);
        yb2 yb2Var = this.E;
        if (yb2Var != null) {
            yb2Var.a();
        }
        postInvalidate();
        return super.fitSystemWindows(rect);
    }

    @Override // defpackage.nm3
    public final void g(int i, int i2, int i3, int i4) {
        this.p.set(i, i2, i3, i4);
    }

    @Override // defpackage.e8
    public Animator getAnimator() {
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        if (this.F.size() != i) {
            getViews();
        }
        return indexOfChild((View) this.F.get(i2));
    }

    @Override // android.view.View, defpackage.e93
    public float getElevation() {
        return this.j;
    }

    @Override // defpackage.e93
    public ColorStateList getElevationShadowColor() {
        return this.n;
    }

    @Override // android.view.View
    public final void getHitRect(@NonNull Rect rect) {
        Matrix matrix = getMatrix();
        if (matrix.isIdentity()) {
            rect.set(getLeft(), getTop(), getRight(), getBottom());
        } else {
            this.q.set(0.0f, 0.0f, getWidth(), getHeight());
            matrix.mapRect(this.q);
            rect.set(getLeft() + ((int) this.q.left), getTop() + ((int) this.q.top), getLeft() + ((int) this.q.right), getTop() + ((int) this.q.bottom));
        }
        int i = rect.left;
        Rect rect2 = this.p;
        rect.left = i - rect2.left;
        rect.top -= rect2.top;
        rect.right += rect2.right;
        rect.bottom += rect2.bottom;
    }

    public Drawable getIcon() {
        return this.b.getDrawable();
    }

    public View getIconView() {
        return this.b;
    }

    public Animator getInAnimator() {
        return this.s;
    }

    public int getInsetBottom() {
        return this.C;
    }

    public int getInsetColor() {
        return this.D;
    }

    public int getInsetLeft() {
        return this.z;
    }

    public int getInsetRight() {
        return this.B;
    }

    public int getInsetTop() {
        return this.A;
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
        return this.K;
    }

    public int getMaximumWidth() {
        return this.J;
    }

    public Animator getOutAnimator() {
        return this.y;
    }

    @Override // android.view.View
    public int getOutlineAmbientShadowColor() {
        return this.n.getDefaultColor();
    }

    @Override // android.view.View
    public int getOutlineSpotShadowColor() {
        return this.o.getDefaultColor();
    }

    @Override // defpackage.bz2
    public uy2 getRippleDrawable() {
        return this.i;
    }

    @Override // defpackage.t93
    public h93 getShapeModel() {
        return this.l;
    }

    @Override // defpackage.te3
    public se3 getStateAnimator() {
        return this.r;
    }

    public ColorStateList getStroke() {
        return this.G;
    }

    public float getStrokeWidth() {
        return this.H;
    }

    public TextView getTitleView() {
        return this.c;
    }

    public Rect getTouchMargin() {
        return this.p;
    }

    @Override // android.view.View, defpackage.e93
    public float getTranslationZ() {
        return this.k;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    public List<View> getViews() {
        this.F.clear();
        for (int i = 0; i < getChildCount(); i++) {
            this.F.add(getChildAt(i));
        }
        return this.F;
    }

    public final void h() {
        View.inflate(getContext(), R.layout.carbon_toolbar, this);
        super.setNavigationIcon((Drawable) null);
        super.setTitle((CharSequence) null);
        this.a = (ViewGroup) findViewById(R.id.carbon_toolbarContent);
        this.c = (TextView) findViewById(R.id.carbon_toolbarTitle);
        ImageView imageView = (ImageView) findViewById(R.id.carbon_toolbarIcon);
        this.b = imageView;
        imageView.setOnClickListener(new ul3(this, 0));
    }

    public final void i(AttributeSet attributeSet, int i) {
        if (this.c == null) {
            h();
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.V, i, R.style.carbon_Toolbar);
        setTitle(typedArrayObtainStyledAttributes.getString(3));
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(19, 0);
        if (resourceId == 0) {
            setIconVisible(false);
        } else if (!isInEditMode()) {
            setIcon(resourceId);
        }
        hv.n(this, typedArrayObtainStyledAttributes, R);
        hv.i(this, typedArrayObtainStyledAttributes, N);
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
        uy2 uy2Var = this.i;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).invalidate();
        }
        if (this.j > 0.0f || !hv.v(this.l)) {
            ((View) getParent()).invalidate();
        }
    }

    public final void k(long j) {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.i;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
        if (this.j > 0.0f || !hv.v(this.l)) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
    }

    public final void l() {
        if (hv.a) {
            setClipToOutline(true);
            setOutlineProvider(new a());
        }
        this.g.set(0, 0, getWidth(), getHeight());
        this.m.e(this.g, this.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hf3.b(this.M).a(j80.c);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hf3 hf3VarB = hf3.b(this.M);
        while (hf3VarB.a.hasNext()) {
            ((dl) hf3VarB.a.next()).getClass();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        l();
        uy2 uy2Var = this.i;
        if (uy2Var != null) {
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > this.J || getMeasuredHeight() > this.K) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.J;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            }
            int measuredHeight = getMeasuredHeight();
            int i4 = this.K;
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
        e();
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
        uy2 uy2Var = this.i;
        if (uy2Var != null && uy2Var.c() == 2) {
            this.i.setCallback(null);
            this.i = null;
        }
        super.setBackgroundDrawable(drawable);
    }

    public void setCornerCut(float f) {
        this.l.b(new rc0(f));
        setShapeModel(this.l);
    }

    public void setCornerRadius(float f) {
        this.l.b(new mz2(f));
        setShapeModel(this.l);
    }

    @Override // android.view.View, defpackage.e93
    public void setElevation(float f) {
        if (hv.b) {
            super.setElevation(f);
            super.setTranslationZ(this.k);
        } else if (hv.a) {
            if (this.n == null || this.o == null) {
                super.setElevation(f);
                super.setTranslationZ(this.k);
            } else {
                super.setElevation(0.0f);
                super.setTranslationZ(0.0f);
            }
        } else if (f != this.j && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.j = f;
    }

    @Override // defpackage.e93
    public void setElevationShadowColor(ColorStateList colorStateList) {
        this.o = colorStateList;
        this.n = colorStateList;
        setElevation(this.j);
        setTranslationZ(this.k);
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

    public void setIcon(int i) {
        if (this.b == null) {
            h();
        }
        this.b.setImageResource(i);
        setIconVisible(i != 0);
    }

    public void setIconVisible(boolean z) {
        if (this.b == null) {
            h();
        }
        this.b.setVisibility(z ? 0 : 8);
    }

    @Override // defpackage.e8
    public void setInAnimator(Animator animator) {
        Animator animator2 = this.s;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.s = animator;
        if (animator != null) {
            animator.setTarget(this);
        }
    }

    public void setInsetBottom(int i) {
        this.C = i;
    }

    @Override // defpackage.ti1
    public void setInsetColor(int i) {
        this.D = i;
    }

    public void setInsetLeft(int i) {
        this.z = i;
    }

    public void setInsetRight(int i) {
        this.B = i;
    }

    public void setInsetTop(int i) {
        this.A = i;
    }

    @Override // defpackage.j12
    public void setMaximumHeight(int i) {
        this.K = i;
        requestLayout();
    }

    @Override // defpackage.j12
    public void setMaximumWidth(int i) {
        this.J = i;
        requestLayout();
    }

    public void setOnDispatchTouchListener(View.OnTouchListener onTouchListener) {
        this.d = onTouchListener;
    }

    public void setOnInsetsChangedListener(yb2 yb2Var) {
        this.E = yb2Var;
    }

    @Override // defpackage.e8
    public void setOutAnimator(Animator animator) {
        Animator animator2 = this.y;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.y = animator;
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
        e();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        super.setPivotY(f);
        j();
        e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bz2
    public void setRippleDrawable(uy2 uy2Var) {
        uy2 uy2Var2 = this.i;
        if (uy2Var2 != null) {
            uy2Var2.setCallback(null);
            if (this.i.c() == 2) {
                super.setBackgroundDrawable(this.i.getBackground());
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
        this.i = uy2Var;
    }

    @Override // android.view.View
    public void setRotation(float f) {
        super.setRotation(f);
        j();
        e();
    }

    @Override // android.view.View
    public void setRotationX(float f) {
        super.setRotationX(f);
        j();
        e();
    }

    @Override // android.view.View
    public void setRotationY(float f) {
        super.setRotationY(f);
        j();
        e();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        j();
        e();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        j();
        e();
    }

    @Override // defpackage.t93
    public void setShapeModel(h93 h93Var) {
        if (!hv.a) {
            postInvalidate();
        }
        this.l = h93Var;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        l();
    }

    @Override // defpackage.gg3
    public void setStroke(ColorStateList colorStateList) {
        this.G = colorStateList;
        if (colorStateList != null && this.I == null) {
            Paint paint = new Paint(1);
            this.I = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
    }

    @Override // defpackage.gg3
    public void setStrokeWidth(float f) {
        this.H = f;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(@StringRes int i) {
        setTitle(getResources().getString(i));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void setTitleTextAppearance(Context context, @StyleRes int i) {
        if (this.c == null) {
            h();
        }
        this.c.setTextAppearance(context, i);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitleTextColor(@ColorInt int i) {
        if (this.c == null) {
            h();
        }
        this.c.setTextColor(i);
    }

    public void setTouchMarginBottom(int i) {
        this.p.bottom = i;
    }

    public void setTouchMarginLeft(int i) {
        this.p.left = i;
    }

    public void setTouchMarginRight(int i) {
        this.p.right = i;
    }

    public void setTouchMarginTop(int i) {
        this.p.top = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        j();
        e();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        j();
        e();
    }

    @Override // android.view.View, defpackage.e93
    public void setTranslationZ(float f) {
        float f2 = this.k;
        if (f == f2) {
            return;
        }
        if (hv.b) {
            super.setTranslationZ(f);
        } else if (hv.a) {
            if (this.n == null || this.o == null) {
                super.setTranslationZ(f);
            } else {
                super.setTranslationZ(0.0f);
            }
        } else if (f != f2 && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.k = f;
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
        return super.verifyDrawable(drawable) || this.i == drawable;
    }

    @Override // defpackage.e93
    public void setOutlineAmbientShadowColor(ColorStateList colorStateList) {
        this.n = colorStateList;
        if (hv.b) {
            super.setOutlineAmbientShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.j);
            setTranslationZ(this.k);
        }
    }

    @Override // defpackage.e93
    public void setOutlineSpotShadowColor(ColorStateList colorStateList) {
        this.o = colorStateList;
        if (hv.b) {
            super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.j);
            setTranslationZ(this.k);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(@Nullable CharSequence charSequence) {
        if (this.c == null) {
            h();
        }
        this.c.setText(charSequence);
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
        this.o = colorStateListValueOf;
        this.n = colorStateListValueOf;
        setElevation(this.j);
        setTranslationZ(this.k);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        j();
    }

    public void setIcon(Drawable drawable) {
        if (this.b == null) {
            h();
        }
        this.b.setImageDrawable(drawable);
        setIconVisible(drawable != null);
    }

    public void setStroke(int i) {
        setStroke(ColorStateList.valueOf(i));
    }

    public void setIcon(Bitmap bitmap) {
        if (this.b == null) {
            h();
        }
        this.b.setImageBitmap(bitmap);
        setIconVisible(bitmap != null);
    }

    public vl3(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.V, i, 26), attributeSet, i);
        this.e = new Paint(3);
        this.f = false;
        this.g = new Rect();
        this.h = new Path();
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = new h93();
        this.m = new a12(this.l);
        this.p = new Rect();
        this.q = new RectF();
        this.r = new se3(this);
        this.s = null;
        this.y = null;
        this.z = -1;
        this.A = -1;
        this.B = -1;
        this.C = -1;
        this.F = new ArrayList();
        this.J = Integer.MAX_VALUE;
        this.K = Integer.MAX_VALUE;
        this.L = new ArrayList();
        this.M = new ArrayList();
        i(attributeSet, i);
    }
}
