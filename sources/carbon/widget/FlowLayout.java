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
public class FlowLayout extends android.widget.FrameLayout implements e93, bz2, nm3, te3, e8, t93, ti1, gg3, j12 {
    public static int[] M = {25, 28, 26, 27};
    public static int[] N = {15, 24};
    public static int[] O = {32, 34, 36, 35, 33};
    public static int[] P = {16, 19, 21, 20, 17, 18};
    public static int[] Q = {29, 30};
    public static int[] R = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
    public static int[] S = {23, 22};
    public static int[] T = {11, 13, 12, 14};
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
    public int e;
    public Rect f;
    public Path g;
    public uy2 h;
    public float i;
    public float j;
    public h93 k;
    public a12 l;
    public ColorStateList m;
    public ColorStateList n;
    public Rect o;
    public final RectF p;
    public se3 q;
    public Animator r;
    public Animator s;
    public int y;
    public int z;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            if (hv.v(FlowLayout.this.k)) {
                outline.setRect(0, 0, FlowLayout.this.getWidth(), FlowLayout.this.getHeight());
                return;
            }
            FlowLayout flowLayout = FlowLayout.this;
            flowLayout.l.setBounds(0, 0, flowLayout.getWidth(), FlowLayout.this.getHeight());
            FlowLayout.this.l.getOutline(outline);
        }
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.s, R.attr.carbon_flowLayoutStyle, 31), attributeSet, R.attr.carbon_flowLayoutStyle);
        this.a = new ag2(this);
        this.c = new Paint(3);
        this.d = false;
        this.f = new Rect();
        this.g = new Path();
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = new h93();
        this.l = new a12(this.k);
        this.o = new Rect();
        this.p = new RectF();
        this.q = new se3(this);
        this.r = null;
        this.s = null;
        this.y = -1;
        this.z = -1;
        this.A = -1;
        this.B = -1;
        this.E = new ArrayList();
        this.I = Integer.MAX_VALUE;
        this.J = Integer.MAX_VALUE;
        this.K = new ArrayList();
        this.L = new ArrayList();
        h(attributeSet, R.attr.carbon_flowLayoutStyle);
    }

    public final void a(@NonNull Canvas canvas) {
        Collections.sort(getViews(), new op0());
        super.dispatchDraw(canvas);
        if (this.F != null) {
            d(canvas);
        }
        uy2 uy2Var = this.h;
        if (uy2Var != null && uy2Var.c() == 1) {
            this.h.draw(canvas);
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
            this.l.setTintList(this.n);
            this.l.setAlpha(68);
            this.l.f(translationZ);
            float f = translationZ / 2.0f;
            this.l.setBounds(getLeft(), (int) (getTop() + f), getRight(), (int) (getBottom() + f));
            this.l.draw(canvas);
            if (iSaveLayer != 0) {
                canvas.translate(getLeft(), getTop());
                canvas.concat(matrix);
                this.c.setXfermode(hv.c);
            }
            if (z) {
                this.g.setFillType(Path.FillType.WINDING);
                canvas.drawPath(this.g, this.c);
            }
            if (iSaveLayer != 0) {
                canvas.restoreToCount(iSaveLayer);
                this.c.setXfermode(null);
                this.c.setAlpha(255);
            }
        }
    }

    public final void c(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.F != null) {
            d(canvas);
        }
        uy2 uy2Var = this.h;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.h.draw(canvas);
    }

    public final void d(Canvas canvas) {
        this.H.setStrokeWidth(this.G * 2.0f);
        this.H.setColor(this.F.getColorForState(getDrawableState(), this.F.getDefaultColor()));
        this.g.setFillType(Path.FillType.WINDING);
        canvas.drawPath(this.g, this.H);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(@NonNull Canvas canvas) {
        boolean z = !hv.v(this.k);
        if (hv.b) {
            ColorStateList colorStateList = this.n;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.n.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.m;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.m.getDefaultColor()));
            }
        }
        if (isInEditMode() && !this.d && z && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            a(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.g, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.c);
        } else if (this.d || !z || getWidth() <= 0 || getHeight() <= 0 || hv.a) {
            a(canvas);
        } else {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            a(canvas);
            this.c.setXfermode(hv.c);
            if (z) {
                canvas.drawPath(this.g, this.c);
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
        if (this.h != null && motionEvent.getAction() == 0) {
            this.h.setHotspot(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(@NonNull Canvas canvas) {
        this.d = true;
        boolean zV = true ^ hv.v(this.k);
        if (hv.b) {
            ColorStateList colorStateList = this.n;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.n.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.m;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.m.getDefaultColor()));
            }
        }
        if (isInEditMode() && zV && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            c(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.g, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.c);
            return;
        }
        if (getWidth() <= 0 || getHeight() <= 0 || ((!zV || hv.a) && this.k.a())) {
            c(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        c(canvas);
        this.c.setXfermode(hv.c);
        if (zV) {
            this.g.setFillType(Path.FillType.INVERSE_WINDING);
            canvas.drawPath(this.g, this.c);
        }
        this.c.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        this.c.setXfermode(null);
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
        uy2 uy2Var = this.h;
        if (uy2Var != null && uy2Var.c() != 2) {
            this.h.setState(getDrawableState());
        }
        se3 se3Var = this.q;
        if (se3Var != null) {
            se3Var.c(getDrawableState());
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<gc2>] */
    public final void e() {
        ?? r0 = this.K;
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
        this.o.set(i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new b(super.generateDefaultLayoutParams());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // defpackage.e8
    public Animator getAnimator() {
        return null;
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
        return this.i;
    }

    @Override // defpackage.e93
    public ColorStateList getElevationShadowColor() {
        return this.m;
    }

    public int getGravity() {
        return this.e;
    }

    @Override // android.view.View
    public final void getHitRect(@NonNull Rect rect) {
        Matrix matrix = getMatrix();
        if (matrix.isIdentity()) {
            rect.set(getLeft(), getTop(), getRight(), getBottom());
        } else {
            this.p.set(0.0f, 0.0f, getWidth(), getHeight());
            matrix.mapRect(this.p);
            rect.set(getLeft() + ((int) this.p.left), getTop() + ((int) this.p.top), getLeft() + ((int) this.p.right), getTop() + ((int) this.p.bottom));
        }
        int i = rect.left;
        Rect rect2 = this.o;
        rect.left = i - rect2.left;
        rect.top -= rect2.top;
        rect.right += rect2.right;
        rect.bottom += rect2.bottom;
    }

    public Animator getInAnimator() {
        return this.r;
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
        return this.s;
    }

    @Override // android.view.View
    public int getOutlineAmbientShadowColor() {
        return this.m.getDefaultColor();
    }

    @Override // android.view.View
    public int getOutlineSpotShadowColor() {
        return this.n.getDefaultColor();
    }

    @Override // defpackage.bz2
    public uy2 getRippleDrawable() {
        return this.h;
    }

    @Override // defpackage.t93
    public h93 getShapeModel() {
        return this.k;
    }

    @Override // defpackage.te3
    public se3 getStateAnimator() {
        return this.q;
    }

    public ColorStateList getStroke() {
        return this.F;
    }

    public float getStrokeWidth() {
        return this.G;
    }

    public Rect getTouchMargin() {
        return this.o;
    }

    @Override // android.view.View, defpackage.e93
    public float getTranslationZ() {
        return this.j;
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

    public final void h(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.s, i, R.style.carbon_FlowLayout);
        hv.r(this, typedArrayObtainStyledAttributes, M);
        hv.n(this, typedArrayObtainStyledAttributes, T);
        hv.i(this, typedArrayObtainStyledAttributes, N);
        hv.u(this, typedArrayObtainStyledAttributes, O);
        hv.p(this, typedArrayObtainStyledAttributes, P);
        hv.q(this, typedArrayObtainStyledAttributes, S);
        hv.s(this, typedArrayObtainStyledAttributes, Q);
        hv.k(this, typedArrayObtainStyledAttributes, R);
        this.e = typedArrayObtainStyledAttributes.getInt(0, GravityCompat.START);
        typedArrayObtainStyledAttributes.recycle();
        setChildrenDrawingOrderEnabled(true);
        setClipToPadding(false);
    }

    public final void i() {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.h;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).invalidate();
        }
        if (this.i > 0.0f || !hv.v(this.k)) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.view.View
    public final void invalidate(@NonNull Rect rect) {
        super.invalidate(rect);
        i();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        super.invalidateDrawable(drawable);
        i();
    }

    public final int j(int i) {
        if ((GravityCompat.getAbsoluteGravity(this.e, ViewCompat.getLayoutDirection(this)) & 5) == 5) {
            int paddingRight = i - getPaddingRight();
            int paddingTop = getPaddingTop();
            int paddingTop2 = getPaddingTop();
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                b bVar = (b) childAt.getLayoutParams();
                if (childAt.getVisibility() != 8) {
                    if (paddingRight != i - getPaddingRight() && ((paddingRight - ((FrameLayout.LayoutParams) bVar).leftMargin) - childAt.getMeasuredWidth()) - ((FrameLayout.LayoutParams) bVar).rightMargin < getPaddingLeft()) {
                        paddingRight = i - getPaddingRight();
                        l(arrayList);
                        arrayList.clear();
                        paddingTop = paddingTop2;
                    }
                    arrayList.add(0, childAt);
                    int measuredWidth = (paddingRight - ((FrameLayout.LayoutParams) bVar).rightMargin) - childAt.getMeasuredWidth();
                    int i3 = ((FrameLayout.LayoutParams) bVar).topMargin + paddingTop;
                    childAt.layout(measuredWidth, i3, paddingRight - ((FrameLayout.LayoutParams) bVar).rightMargin, childAt.getMeasuredHeight() + i3);
                    paddingRight -= (childAt.getMeasuredWidth() + ((FrameLayout.LayoutParams) bVar).leftMargin) + ((FrameLayout.LayoutParams) bVar).rightMargin;
                    paddingTop2 = Math.max(paddingTop2, childAt.getMeasuredHeight() + ((FrameLayout.LayoutParams) bVar).topMargin + paddingTop + ((FrameLayout.LayoutParams) bVar).bottomMargin);
                }
            }
            l(arrayList);
            return getPaddingBottom() + paddingTop2;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop3 = getPaddingTop();
        int paddingTop4 = getPaddingTop();
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt2 = getChildAt(i4);
            b bVar2 = (b) childAt2.getLayoutParams();
            if (childAt2.getVisibility() != 8) {
                if (paddingLeft != getPaddingLeft()) {
                    if (childAt2.getMeasuredWidth() + ((FrameLayout.LayoutParams) bVar2).leftMargin + paddingLeft + ((FrameLayout.LayoutParams) bVar2).rightMargin > i - getPaddingRight()) {
                        paddingLeft = getPaddingLeft();
                        l(arrayList2);
                        arrayList2.clear();
                        paddingTop3 = paddingTop4;
                    }
                }
                arrayList2.add(childAt2);
                int i5 = ((FrameLayout.LayoutParams) bVar2).leftMargin + paddingLeft;
                childAt2.layout(i5, ((FrameLayout.LayoutParams) bVar2).topMargin + paddingTop3, childAt2.getMeasuredWidth() + i5, childAt2.getMeasuredHeight() + ((FrameLayout.LayoutParams) bVar2).topMargin + paddingTop3);
                int measuredWidth2 = childAt2.getMeasuredWidth() + ((FrameLayout.LayoutParams) bVar2).leftMargin + ((FrameLayout.LayoutParams) bVar2).rightMargin + paddingLeft;
                paddingTop4 = Math.max(paddingTop4, childAt2.getMeasuredHeight() + ((FrameLayout.LayoutParams) bVar2).topMargin + paddingTop3 + ((FrameLayout.LayoutParams) bVar2).bottomMargin);
                paddingLeft = measuredWidth2;
            }
        }
        l(arrayList2);
        return getPaddingBottom() + paddingTop4;
    }

    public final void k(long j) {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.h;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
        if (this.i > 0.0f || !hv.v(this.k)) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
    }

    public final void l(List<View> list) {
        if (list.size() < 2) {
            return;
        }
        int iMax = Integer.MIN_VALUE;
        int top = list.get(0).getTop() - ((FrameLayout.LayoutParams) ((b) list.get(0).getLayoutParams())).topMargin;
        for (View view : list) {
            iMax = Math.max(iMax, view.getBottom() + ((FrameLayout.LayoutParams) ((b) view.getLayoutParams())).bottomMargin);
        }
        for (View view2 : list) {
            b bVar = (b) view2.getLayoutParams();
            int i = ((FrameLayout.LayoutParams) bVar).gravity;
            if ((i & 48) == 48) {
                view2.layout(view2.getLeft(), ((FrameLayout.LayoutParams) bVar).topMargin + top, view2.getRight(), view2.getHeight() + top + ((FrameLayout.LayoutParams) bVar).topMargin);
            } else if ((i & 80) == 80) {
                view2.layout(view2.getLeft(), (iMax - view2.getHeight()) - ((FrameLayout.LayoutParams) bVar).bottomMargin, view2.getRight(), iMax - ((FrameLayout.LayoutParams) bVar).bottomMargin);
            } else if ((i & 16) == 16) {
                int iMax2 = Math.max(((iMax + top) / 2) - (view2.getHeight() / 2), ((FrameLayout.LayoutParams) bVar).topMargin + top);
                view2.layout(view2.getLeft(), iMax2, view2.getRight(), view2.getHeight() + iMax2);
            }
        }
    }

    public final void m() {
        if (hv.a) {
            setClipToOutline(true);
            setOutlineProvider(new a());
        }
        this.f.set(0, 0, getWidth(), getHeight());
        this.l.e(this.f, this.g);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hf3 hf3VarB = hf3.b(this.L);
        while (hf3VarB.a.hasNext()) {
            ((dl) hf3VarB.a.next()).getClass();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hf3 hf3VarB = hf3.b(this.L);
        while (hf3VarB.a.hasNext()) {
            ((dl) hf3VarB.a.next()).getClass();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j(getWidth());
        if (!z || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        m();
        uy2 uy2Var = this.h;
        if (uy2Var != null) {
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
        }
        this.a.d();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.a.a(i, i2);
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i2) != 1073741824) {
            setMeasuredDimension(getMeasuredWidth(), j(getMeasuredWidth()));
        }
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
        k(j);
    }

    @Override // android.view.View
    public void setAlpha(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        super.setAlpha(f);
        i();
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
        uy2 uy2Var = this.h;
        if (uy2Var != null && uy2Var.c() == 2) {
            this.h.setCallback(null);
            this.h = null;
        }
        super.setBackgroundDrawable(drawable);
    }

    public void setCornerCut(float f) {
        this.k.b(new rc0(f));
        setShapeModel(this.k);
    }

    public void setCornerRadius(float f) {
        this.k.b(new mz2(f));
        setShapeModel(this.k);
    }

    @Override // android.view.View, defpackage.e93
    public void setElevation(float f) {
        if (hv.b) {
            super.setElevation(f);
            super.setTranslationZ(this.j);
        } else if (hv.a) {
            if (this.m == null || this.n == null) {
                super.setElevation(f);
                super.setTranslationZ(this.j);
            } else {
                super.setElevation(0.0f);
                super.setTranslationZ(0.0f);
            }
        } else if (f != this.i && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.i = f;
    }

    @Override // defpackage.e93
    public void setElevationShadowColor(ColorStateList colorStateList) {
        this.n = colorStateList;
        this.m = colorStateList;
        setElevation(this.i);
        setTranslationZ(this.j);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    public void setGravity(int i) {
        if (this.e != i) {
            this.e = i;
            requestLayout();
        }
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
        Animator animator2 = this.r;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.r = animator;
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
        Animator animator2 = this.s;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.s = animator;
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
        i();
        e();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        super.setPivotY(f);
        i();
        e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bz2
    public void setRippleDrawable(uy2 uy2Var) {
        uy2 uy2Var2 = this.h;
        if (uy2Var2 != null) {
            uy2Var2.setCallback(null);
            if (this.h.c() == 2) {
                super.setBackgroundDrawable(this.h.getBackground());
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
        this.h = uy2Var;
    }

    @Override // android.view.View
    public void setRotation(float f) {
        super.setRotation(f);
        i();
        e();
    }

    @Override // android.view.View
    public void setRotationX(float f) {
        super.setRotationX(f);
        i();
        e();
    }

    @Override // android.view.View
    public void setRotationY(float f) {
        super.setRotationY(f);
        i();
        e();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        i();
        e();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        i();
        e();
    }

    @Override // defpackage.t93
    public void setShapeModel(h93 h93Var) {
        if (!hv.a) {
            postInvalidate();
        }
        this.k = h93Var;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        m();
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
        this.o.bottom = i;
    }

    public void setTouchMarginLeft(int i) {
        this.o.left = i;
    }

    public void setTouchMarginRight(int i) {
        this.o.right = i;
    }

    public void setTouchMarginTop(int i) {
        this.o.top = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        i();
        e();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        i();
        e();
    }

    @Override // android.view.View, defpackage.e93
    public void setTranslationZ(float f) {
        float f2 = this.j;
        if (f == f2) {
            return;
        }
        if (hv.b) {
            super.setTranslationZ(f);
        } else if (hv.a) {
            if (this.m == null || this.n == null) {
                super.setTranslationZ(f);
            } else {
                super.setTranslationZ(0.0f);
            }
        } else if (f != f2 && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.j = f;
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
        return super.verifyDrawable(drawable) || this.h == drawable;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new b(super.generateDefaultLayoutParams());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new b(getContext(), attributeSet);
    }

    @Override // defpackage.e93
    public void setOutlineAmbientShadowColor(ColorStateList colorStateList) {
        this.m = colorStateList;
        if (hv.b) {
            super.setOutlineAmbientShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.i);
            setTranslationZ(this.j);
        }
    }

    @Override // defpackage.e93
    public void setOutlineSpotShadowColor(ColorStateList colorStateList) {
        this.n = colorStateList;
        if (hv.b) {
            super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.i);
            setTranslationZ(this.j);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new b(layoutParams);
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        i();
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j, int i, int i2, int i3, int i4) {
        super.postInvalidateDelayed(j, i, i2, i3, i4);
        k(j);
    }

    public void setElevationShadowColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        this.n = colorStateListValueOf;
        this.m = colorStateListValueOf;
        setElevation(this.i);
        setTranslationZ(this.j);
    }

    public static class b extends FrameLayout.LayoutParams implements ag2.b {
        public ag2.a a;
        public RuntimeException b;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            if (this.b != null) {
                ag2.a aVarB = ag2.b(context, attributeSet);
                this.a = aVarB;
                float f = aVarB.a;
                if (((f == -1.0f || aVarB.b == -1.0f) && aVarB.i == -1.0f) || (f == -1.0f && aVarB.b == -1.0f)) {
                    throw this.b;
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
                this.b = e;
            }
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public b(FrameLayout.LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            ((FrameLayout.LayoutParams) this).gravity = layoutParams.gravity;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        i();
    }

    public void setStroke(int i) {
        setStroke(ColorStateList.valueOf(i));
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.s, i, 31), attributeSet, i);
        this.a = new ag2(this);
        this.c = new Paint(3);
        this.d = false;
        this.f = new Rect();
        this.g = new Path();
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = new h93();
        this.l = new a12(this.k);
        this.o = new Rect();
        this.p = new RectF();
        this.q = new se3(this);
        this.r = null;
        this.s = null;
        this.y = -1;
        this.z = -1;
        this.A = -1;
        this.B = -1;
        this.E = new ArrayList();
        this.I = Integer.MAX_VALUE;
        this.J = Integer.MAX_VALUE;
        this.K = new ArrayList();
        this.L = new ArrayList();
        h(attributeSet, i);
    }
}
