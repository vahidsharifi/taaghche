package carbon.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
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
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.a12;
import defpackage.ag2;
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
import defpackage.mz2;
import defpackage.nm3;
import defpackage.nv;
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
public class FrameLayout extends android.widget.FrameLayout implements e93, bz2, nm3, te3, e8, t93, ti1, gg3, j12 {
    public static int[] M = {24, 27, 25, 26};
    public static int[] N = {14, 23};
    public static int[] O = {31, 33, 35, 34, 32};
    public static int[] P = {15, 18, 20, 19, 16, 17};
    public static int[] Q = {28, 29};
    public static int[] R = {9, 8, 7, 6, 5, 4, 3, 2, 1, 0};
    public static int[] S = {22, 21};
    public static int[] T = {10, 12, 11, 13};
    public int A;
    public int B;
    public int C;
    public yb2 D;
    public List<View> E;
    public ColorStateList F;
    public float G;
    public Paint H;
    public int I;
    public int J;
    public List<gc2> K;
    public List<dl> L;
    public final ag2 a;
    public View.OnTouchListener b;
    public Paint c;
    public boolean d;
    public Rect e;
    public Path f;
    public uy2 g;
    public float h;
    public float i;
    public h93 j;
    public a12 k;
    public ColorStateList l;
    public ColorStateList m;
    public Rect n;
    public final RectF o;
    public se3 p;
    public Animator q;
    public Animator r;
    public Animator s;
    public int y;
    public int z;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            if (hv.v(FrameLayout.this.j)) {
                outline.setRect(0, 0, FrameLayout.this.getWidth(), FrameLayout.this.getHeight());
                return;
            }
            FrameLayout frameLayout = FrameLayout.this;
            frameLayout.k.setBounds(0, 0, frameLayout.getWidth(), FrameLayout.this.getHeight());
            FrameLayout.this.k.getOutline(outline);
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            animator.removeListener(this);
            FrameLayout.this.s = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            animator.removeListener(this);
            FrameLayout.this.s = null;
        }
    }

    public class c extends AnimatorListenerAdapter {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            animator.removeListener(this);
            FrameLayout.this.s = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (((ValueAnimator) animator).getAnimatedFraction() == 1.0f) {
                FrameLayout.this.setVisibility(this.a);
            }
            animator.removeListener(this);
            FrameLayout.this.s = null;
        }
    }

    public FrameLayout(Context context) {
        super(nv.a(context), null, R.attr.carbon_frameLayoutStyle);
        this.a = new ag2(this);
        this.c = new Paint(3);
        this.d = false;
        this.e = new Rect();
        this.f = new Path();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new h93();
        this.k = new a12(this.j);
        this.n = new Rect();
        this.o = new RectF();
        this.p = new se3(this);
        this.q = null;
        this.r = null;
        this.y = -1;
        this.z = -1;
        this.A = -1;
        this.B = -1;
        this.E = new ArrayList();
        this.I = Integer.MAX_VALUE;
        this.J = Integer.MAX_VALUE;
        this.K = new ArrayList();
        this.L = new ArrayList();
        m(null);
    }

    private void i(@NonNull Canvas canvas) {
        Collections.sort(getViews(), new op0());
        super.dispatchDraw(canvas);
        if (this.F != null) {
            k(canvas);
        }
        uy2 uy2Var = this.g;
        if (uy2Var != null && uy2Var.c() == 1) {
            this.g.draw(canvas);
        }
        int i = this.C;
        if (i != 0) {
            this.c.setColor(i);
            this.c.setAlpha(255);
            int i2 = this.y;
            if (i2 != 0) {
                canvas.drawRect(0.0f, 0.0f, i2, getHeight(), this.c);
            }
            if (this.z != 0) {
                canvas.drawRect(0.0f, 0.0f, getWidth(), this.z, this.c);
            }
            if (this.A != 0) {
                canvas.drawRect(getWidth() - this.A, 0.0f, getWidth(), getHeight(), this.c);
            }
            if (this.B != 0) {
                canvas.drawRect(0.0f, getHeight() - this.B, getWidth(), getHeight(), this.c);
            }
        }
    }

    private void k(Canvas canvas) {
        this.H.setStrokeWidth(this.G * 2.0f);
        this.H.setColor(this.F.getColorForState(getDrawableState(), this.F.getDefaultColor()));
        this.f.setFillType(Path.FillType.WINDING);
        canvas.drawPath(this.f, this.H);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<gc2>] */
    private void l() {
        ?? r0 = this.K;
        if (r0 == 0) {
            return;
        }
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            ((gc2) it.next()).a();
        }
    }

    private void n() {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.g;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).invalidate();
        }
        if (this.h > 0.0f || !hv.v(this.j)) {
            ((View) getParent()).invalidate();
        }
    }

    private void o(long j) {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.g;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
        if (this.h > 0.0f || !hv.v(this.j)) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
    }

    private void p() {
        if (hv.a) {
            setClipToOutline(true);
            setOutlineProvider(new a());
        }
        this.e.set(0, 0, getWidth(), getHeight());
        this.k.e(this.e, this.f);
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
            this.c.setAlpha((int) (fA * 127.0f));
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.c, 31);
            Matrix matrix = getMatrix();
            this.k.setTintList(this.m);
            this.k.setAlpha(68);
            this.k.f(translationZ);
            float f = translationZ / 2.0f;
            this.k.setBounds(getLeft(), (int) (getTop() + f), getRight(), (int) (getBottom() + f));
            this.k.draw(canvas);
            if (iSaveLayer != 0) {
                canvas.translate(getLeft(), getTop());
                canvas.concat(matrix);
                this.c.setXfermode(hv.c);
            }
            if (z) {
                this.f.setFillType(Path.FillType.WINDING);
                canvas.drawPath(this.f, this.c);
            }
            if (iSaveLayer != 0) {
                canvas.restoreToCount(iSaveLayer);
                this.c.setXfermode(null);
                this.c.setAlpha(255);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(@NonNull Canvas canvas) {
        boolean z = !hv.v(this.j);
        if (hv.b) {
            ColorStateList colorStateList = this.m;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.m.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.l;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.l.getDefaultColor()));
            }
        }
        if (isInEditMode() && !this.d && z && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            i(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.f, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.c);
        } else if (this.d || !z || getWidth() <= 0 || getHeight() <= 0 || hv.a) {
            i(canvas);
        } else {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            i(canvas);
            this.c.setXfermode(hv.c);
            if (z) {
                canvas.drawPath(this.f, this.c);
            }
            this.c.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
        }
        this.d = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.b;
        if (onTouchListener != null && onTouchListener.onTouch(this, motionEvent)) {
            return true;
        }
        if (this.g != null && motionEvent.getAction() == 0) {
            this.g.setHotspot(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(@NonNull Canvas canvas) {
        this.d = true;
        boolean zV = true ^ hv.v(this.j);
        if (hv.b) {
            ColorStateList colorStateList = this.m;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.m.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.l;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.l.getDefaultColor()));
            }
        }
        if (isInEditMode() && zV && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            j(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.f, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.c);
            return;
        }
        if (getWidth() <= 0 || getHeight() <= 0 || ((!zV || hv.a) && this.j.a())) {
            j(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        j(canvas);
        this.c.setXfermode(hv.c);
        if (zV) {
            this.f.setFillType(Path.FillType.INVERSE_WINDING);
            canvas.drawPath(this.f, this.c);
        }
        this.c.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        this.c.setXfermode(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final boolean drawChild(@NonNull Canvas canvas, @NonNull View view, long j) {
        uy2 rippleDrawable;
        if ((view instanceof e93) && (!hv.a || (((e93) view).getElevationShadowColor() != null && !hv.b))) {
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
        uy2 uy2Var = this.g;
        if (uy2Var != null && uy2Var.c() != 2) {
            this.g.setState(getDrawableState());
        }
        se3 se3Var = this.p;
        if (se3Var != null) {
            se3Var.c(getDrawableState());
        }
    }

    @Override // defpackage.ti1
    public final void f(int i, int i2, int i3, int i4) {
        this.y = i;
        this.z = i2;
        this.A = i3;
        this.B = i4;
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(@NonNull Rect rect) {
        if (this.y == -1) {
            this.y = rect.left;
        }
        if (this.z == -1) {
            this.z = rect.top;
        }
        if (this.A == -1) {
            this.A = rect.right;
        }
        if (this.B == -1) {
            this.B = rect.bottom;
        }
        rect.set(this.y, this.z, this.A, this.B);
        yb2 yb2Var = this.D;
        if (yb2Var != null) {
            yb2Var.a();
        }
        postInvalidate();
        return super.fitSystemWindows(rect);
    }

    @Override // defpackage.nm3
    public final void g(int i, int i2, int i3, int i4) {
        this.n.set(i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new d(super.generateDefaultLayoutParams());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    @Override // defpackage.e8
    public Animator getAnimator() {
        return this.s;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        if (this.E.size() != i) {
            getViews();
        }
        return indexOfChild((View) this.E.get(i2));
    }

    @Override // android.view.View, defpackage.e93
    public float getElevation() {
        return this.h;
    }

    @Override // defpackage.e93
    public ColorStateList getElevationShadowColor() {
        return this.l;
    }

    @Override // android.view.View
    public final void getHitRect(@NonNull Rect rect) {
        Matrix matrix = getMatrix();
        if (matrix.isIdentity()) {
            rect.set(getLeft(), getTop(), getRight(), getBottom());
        } else {
            this.o.set(0.0f, 0.0f, getWidth(), getHeight());
            matrix.mapRect(this.o);
            rect.set(getLeft() + ((int) this.o.left), getTop() + ((int) this.o.top), getLeft() + ((int) this.o.right), getTop() + ((int) this.o.bottom));
        }
        int i = rect.left;
        Rect rect2 = this.n;
        rect.left = i - rect2.left;
        rect.top -= rect2.top;
        rect.right += rect2.right;
        rect.bottom += rect2.bottom;
    }

    public Animator getInAnimator() {
        return this.q;
    }

    public int getInsetBottom() {
        return this.B;
    }

    public int getInsetColor() {
        return this.C;
    }

    public int getInsetLeft() {
        return this.y;
    }

    public int getInsetRight() {
        return this.A;
    }

    public int getInsetTop() {
        return this.z;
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
        return this.J;
    }

    public int getMaximumWidth() {
        return this.I;
    }

    public Animator getOutAnimator() {
        return this.r;
    }

    @Override // android.view.View
    public int getOutlineAmbientShadowColor() {
        return this.l.getDefaultColor();
    }

    @Override // android.view.View
    public int getOutlineSpotShadowColor() {
        return this.m.getDefaultColor();
    }

    @Override // defpackage.bz2
    public uy2 getRippleDrawable() {
        return this.g;
    }

    @Override // defpackage.t93
    public h93 getShapeModel() {
        return this.j;
    }

    @Override // defpackage.te3
    public se3 getStateAnimator() {
        return this.p;
    }

    public ColorStateList getStroke() {
        return this.F;
    }

    public float getStrokeWidth() {
        return this.G;
    }

    public Rect getTouchMargin() {
        return this.n;
    }

    @Override // android.view.View, defpackage.e93
    public float getTranslationZ() {
        return this.i;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    public List<View> getViews() {
        this.E.clear();
        for (int i = 0; i < getChildCount(); i++) {
            this.E.add(getChildAt(i));
        }
        return this.E;
    }

    public final Animator h(int i) {
        if (i == 0 && (getVisibility() != 0 || this.s != null)) {
            Animator animator = this.s;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = this.q;
            if (animator2 != null) {
                this.s = animator2;
                animator2.addListener(new b());
                this.s.start();
            }
            setVisibility(i);
        } else if (i == 0 || (getVisibility() != 0 && this.s == null)) {
            setVisibility(i);
        } else {
            Animator animator3 = this.s;
            if (animator3 != null) {
                animator3.cancel();
            }
            Animator animator4 = this.r;
            if (animator4 == null) {
                setVisibility(i);
                return null;
            }
            this.s = animator4;
            animator4.addListener(new c(i));
            this.s.start();
        }
        return this.s;
    }

    @Override // android.view.View
    public final void invalidate(@NonNull Rect rect) {
        super.invalidate(rect);
        n();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        super.invalidateDrawable(drawable);
        n();
    }

    public final void j(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.F != null) {
            k(canvas);
        }
        uy2 uy2Var = this.g;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.g.draw(canvas);
    }

    public final void m(AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.y, R.attr.carbon_frameLayoutStyle, R.style.carbon_FrameLayout);
        hv.n(this, typedArrayObtainStyledAttributes, T);
        hv.r(this, typedArrayObtainStyledAttributes, M);
        hv.i(this, typedArrayObtainStyledAttributes, N);
        hv.u(this, typedArrayObtainStyledAttributes, O);
        hv.p(this, typedArrayObtainStyledAttributes, P);
        hv.q(this, typedArrayObtainStyledAttributes, S);
        hv.s(this, typedArrayObtainStyledAttributes, Q);
        hv.k(this, typedArrayObtainStyledAttributes, R);
        typedArrayObtainStyledAttributes.recycle();
        setChildrenDrawingOrderEnabled(true);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        hf3 hf3VarB = hf3.b(this.L);
        while (hf3VarB.a.hasNext()) {
            ((dl) hf3VarB.a.next()).getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hf3 hf3VarB = hf3.b(this.L);
        while (hf3VarB.a.hasNext()) {
            ((dl) hf3VarB.a.next()).getClass();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        d dVar;
        int i5;
        View viewFindViewById;
        super.onLayout(z, i, i2, i3, i4);
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (i5 = (dVar = (d) childAt.getLayoutParams()).b) != 0 && (viewFindViewById = findViewById(i5)) != null && viewFindViewById != childAt) {
                int left = childAt.getLeft();
                int right = childAt.getRight();
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                if ((dVar.c & 80) == 80) {
                    int bottom2 = viewFindViewById.getBottom();
                    int i7 = ((FrameLayout.LayoutParams) dVar).height;
                    top = bottom2 - (i7 / 2);
                    bottom = i7 + top;
                }
                if ((dVar.c & 48) == 48) {
                    int top2 = viewFindViewById.getTop();
                    int i8 = ((FrameLayout.LayoutParams) dVar).height;
                    top = top2 - (i8 / 2);
                    bottom = i8 + top;
                }
                if ((GravityCompat.getAbsoluteGravity(dVar.c, ViewCompat.getLayoutDirection(childAt)) & 3) == 3) {
                    int left2 = viewFindViewById.getLeft();
                    int i9 = ((FrameLayout.LayoutParams) dVar).width;
                    left = left2 - (i9 / 2);
                    right = i9 + left;
                }
                if ((GravityCompat.getAbsoluteGravity(dVar.c, ViewCompat.getLayoutDirection(childAt)) & 5) == 5) {
                    int right2 = viewFindViewById.getRight();
                    int i10 = ((FrameLayout.LayoutParams) dVar).width;
                    left = right2 - (i10 / 2);
                    right = left + i10;
                }
                childAt.layout(left, top, right, bottom);
            }
        }
        if (!z || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        p();
        uy2 uy2Var = this.g;
        if (uy2Var != null) {
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
        }
        this.a.d();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        this.a.a(i, i2);
        super.onMeasure(i, i2);
        if (this.a.c()) {
            super.onMeasure(i, i2);
        }
        if (getMeasuredWidth() > this.I || getMeasuredHeight() > this.J) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.I;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            }
            int measuredHeight = getMeasuredHeight();
            int i4 = this.J;
            if (measuredHeight > i4) {
                i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            }
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j) {
        super.postInvalidateDelayed(j);
        o(j);
    }

    @Override // android.view.View
    public void setAlpha(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        super.setAlpha(f);
        n();
        l();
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
        uy2 uy2Var = this.g;
        if (uy2Var != null && uy2Var.c() == 2) {
            this.g.setCallback(null);
            this.g = null;
        }
        super.setBackgroundDrawable(drawable);
    }

    public void setCornerCut(float f) {
        this.j.b(new rc0(f));
        setShapeModel(this.j);
    }

    public void setCornerRadius(float f) {
        this.j.b(new mz2(f));
        setShapeModel(this.j);
    }

    @Override // android.view.View, defpackage.e93
    public void setElevation(float f) {
        if (hv.b) {
            super.setElevation(f);
            super.setTranslationZ(this.i);
        } else if (hv.a) {
            if (this.l == null || this.m == null) {
                super.setElevation(f);
                super.setTranslationZ(this.i);
            } else {
                super.setElevation(0.0f);
                super.setTranslationZ(0.0f);
            }
        } else if (f != this.h && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.h = f;
    }

    @Override // defpackage.e93
    public void setElevationShadowColor(ColorStateList colorStateList) {
        this.m = colorStateList;
        this.l = colorStateList;
        setElevation(this.h);
        setTranslationZ(this.i);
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
        Animator animator2 = this.q;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.q = animator;
        if (animator != null) {
            animator.setTarget(this);
        }
    }

    public void setInsetBottom(int i) {
        this.B = i;
    }

    @Override // defpackage.ti1
    public void setInsetColor(int i) {
        this.C = i;
    }

    public void setInsetLeft(int i) {
        this.y = i;
    }

    public void setInsetRight(int i) {
        this.A = i;
    }

    public void setInsetTop(int i) {
        this.z = i;
    }

    @Override // defpackage.j12
    public void setMaximumHeight(int i) {
        this.J = i;
        requestLayout();
    }

    @Override // defpackage.j12
    public void setMaximumWidth(int i) {
        this.I = i;
        requestLayout();
    }

    public void setOnDispatchTouchListener(View.OnTouchListener onTouchListener) {
        this.b = onTouchListener;
    }

    public void setOnInsetsChangedListener(yb2 yb2Var) {
        this.D = yb2Var;
    }

    @Override // defpackage.e8
    public void setOutAnimator(Animator animator) {
        Animator animator2 = this.r;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.r = animator;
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
        n();
        l();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        super.setPivotY(f);
        n();
        l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bz2
    public void setRippleDrawable(uy2 uy2Var) {
        uy2 uy2Var2 = this.g;
        if (uy2Var2 != null) {
            uy2Var2.setCallback(null);
            if (this.g.c() == 2) {
                super.setBackgroundDrawable(this.g.getBackground());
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
        this.g = uy2Var;
    }

    @Override // android.view.View
    public void setRotation(float f) {
        super.setRotation(f);
        n();
        l();
    }

    @Override // android.view.View
    public void setRotationX(float f) {
        super.setRotationX(f);
        n();
        l();
    }

    @Override // android.view.View
    public void setRotationY(float f) {
        super.setRotationY(f);
        n();
        l();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        n();
        l();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        n();
        l();
    }

    @Override // defpackage.t93
    public void setShapeModel(h93 h93Var) {
        if (!hv.a) {
            postInvalidate();
        }
        this.j = h93Var;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        p();
    }

    @Override // defpackage.gg3
    public void setStroke(ColorStateList colorStateList) {
        this.F = colorStateList;
        if (colorStateList != null && this.H == null) {
            Paint paint = new Paint(1);
            this.H = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
    }

    @Override // defpackage.gg3
    public void setStrokeWidth(float f) {
        this.G = f;
    }

    public void setTouchMarginBottom(int i) {
        this.n.bottom = i;
    }

    public void setTouchMarginLeft(int i) {
        this.n.left = i;
    }

    public void setTouchMarginRight(int i) {
        this.n.right = i;
    }

    public void setTouchMarginTop(int i) {
        this.n.top = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        n();
        l();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        n();
        l();
    }

    @Override // android.view.View, defpackage.e93
    public void setTranslationZ(float f) {
        float f2 = this.i;
        if (f == f2) {
            return;
        }
        if (hv.b) {
            super.setTranslationZ(f);
        } else if (hv.a) {
            if (this.l == null || this.m == null) {
                super.setTranslationZ(f);
            } else {
                super.setTranslationZ(0.0f);
            }
        } else if (f != f2 && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.i = f;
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
        return super.verifyDrawable(drawable) || this.g == drawable;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new d(super.generateDefaultLayoutParams());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    @Override // defpackage.e93
    public void setOutlineAmbientShadowColor(ColorStateList colorStateList) {
        this.l = colorStateList;
        if (hv.b) {
            super.setOutlineAmbientShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.h);
            setTranslationZ(this.i);
        }
    }

    @Override // defpackage.e93
    public void setOutlineSpotShadowColor(ColorStateList colorStateList) {
        this.m = colorStateList;
        if (hv.b) {
            super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.h);
            setTranslationZ(this.i);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new d(layoutParams);
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        n();
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j, int i, int i2, int i3, int i4) {
        super.postInvalidateDelayed(j, i, i2, i3, i4);
        o(j);
    }

    public void setElevationShadowColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        this.m = colorStateListValueOf;
        this.l = colorStateListValueOf;
        setElevation(this.h);
        setTranslationZ(this.i);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        n();
    }

    public void setStroke(int i) {
        setStroke(ColorStateList.valueOf(i));
    }

    public static class d extends FrameLayout.LayoutParams implements ag2.b {
        public ag2.a a;
        public int b;
        public int c;
        public RuntimeException d;

        public d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            if (((FrameLayout.LayoutParams) this).gravity <= 0) {
                ((FrameLayout.LayoutParams) this).gravity = 8388659;
            }
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h61.z);
            this.b = typedArrayObtainStyledAttributes.getResourceId(0, -1);
            this.c = typedArrayObtainStyledAttributes.getInt(1, -1);
            typedArrayObtainStyledAttributes.recycle();
            if (this.d != null) {
                ag2.a aVarB = ag2.b(context, attributeSet);
                this.a = aVarB;
                float f = aVarB.a;
                if (((f == -1.0f || aVarB.b == -1.0f) && aVarB.i == -1.0f) || (f == -1.0f && aVarB.b == -1.0f)) {
                    throw this.d;
                }
            }
        }

        @Override // ag2.b
        public final ag2.a a() {
            if (this.a == null) {
                this.a = new ag2.a();
            }
            return this.a;
        }

        @Override // android.view.ViewGroup.LayoutParams
        public final void setBaseAttributes(TypedArray typedArray, int i, int i2) {
            try {
                super.setBaseAttributes(typedArray, i, i2);
            } catch (RuntimeException e) {
                this.d = e;
            }
        }

        public d(int i, int i2) {
            super(i, i2);
            if (((FrameLayout.LayoutParams) this).gravity <= 0) {
                ((FrameLayout.LayoutParams) this).gravity = 8388659;
            }
        }

        public d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (((FrameLayout.LayoutParams) this).gravity == 0) {
                ((FrameLayout.LayoutParams) this).gravity = 8388659;
            }
        }

        public d(FrameLayout.LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            int i = layoutParams.gravity;
            ((FrameLayout.LayoutParams) this).gravity = i;
            if (i == 0) {
                ((FrameLayout.LayoutParams) this).gravity = 8388659;
            }
        }
    }

    public FrameLayout(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.y, R.attr.carbon_frameLayoutStyle, 30), attributeSet, R.attr.carbon_frameLayoutStyle);
        this.a = new ag2(this);
        this.c = new Paint(3);
        this.d = false;
        this.e = new Rect();
        this.f = new Path();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new h93();
        this.k = new a12(this.j);
        this.n = new Rect();
        this.o = new RectF();
        this.p = new se3(this);
        this.q = null;
        this.r = null;
        this.y = -1;
        this.z = -1;
        this.A = -1;
        this.B = -1;
        this.E = new ArrayList();
        this.I = Integer.MAX_VALUE;
        this.J = Integer.MAX_VALUE;
        this.K = new ArrayList();
        this.L = new ArrayList();
        m(attributeSet);
    }

    public FrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.y, i, 30), attributeSet, i);
        this.a = new ag2(this);
        this.c = new Paint(3);
        this.d = false;
        this.e = new Rect();
        this.f = new Path();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new h93();
        this.k = new a12(this.j);
        this.n = new Rect();
        this.o = new RectF();
        this.p = new se3(this);
        this.q = null;
        this.r = null;
        this.y = -1;
        this.z = -1;
        this.A = -1;
        this.B = -1;
        this.E = new ArrayList();
        this.I = Integer.MAX_VALUE;
        this.J = Integer.MAX_VALUE;
        this.K = new ArrayList();
        this.L = new ArrayList();
        m(attributeSet);
    }
}
