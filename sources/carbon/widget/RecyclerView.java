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
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import carbon.animation.AnimatedColorStateList;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.a12;
import defpackage.b6;
import defpackage.bz2;
import defpackage.c6;
import defpackage.cm0;
import defpackage.d6;
import defpackage.e6;
import defpackage.e8;
import defpackage.e93;
import defpackage.ep0;
import defpackage.gc2;
import defpackage.gg3;
import defpackage.gw0;
import defpackage.h61;
import defpackage.h93;
import defpackage.hv;
import defpackage.j12;
import defpackage.mz2;
import defpackage.nl3;
import defpackage.nm3;
import defpackage.nv;
import defpackage.op0;
import defpackage.rc0;
import defpackage.s6;
import defpackage.se3;
import defpackage.t93;
import defpackage.te3;
import defpackage.tt3;
import defpackage.uy2;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends androidx.recyclerview.widget.RecyclerView implements e93, bz2, nm3, te3, e8, t93, nl3, gg3, j12 {
    public static int[] W = {25, 28};
    public static int[] a0 = {33, 34, 6, 7, 5};
    public static int[] b0 = {30, 31};
    public static int[] c0 = {17, 16, 15, 14, 13, 12, 11, 10, 9, 8};
    public static int[] d0 = {27, 26};
    public static int[] e0 = {18, 20, 19, 21};
    public ColorStateList A;
    public ColorStateList B;
    public Rect C;
    public final RectF D;
    public se3 E;
    public Animator F;
    public Animator G;
    public Animator H;
    public List<View> I;
    public ColorStateList J;
    public PorterDuff.Mode K;
    public ColorStateList L;
    public PorterDuff.Mode M;
    public boolean N;
    public ValueAnimator.AnimatorUpdateListener O;
    public ValueAnimator.AnimatorUpdateListener P;
    public ColorStateList Q;
    public float R;
    public Paint S;
    public int T;
    public int U;
    public List<gc2> V;
    public ep0 a;
    public ep0 b;
    public float c;
    public float d;
    public boolean e;
    public float f;
    public int g;
    public long h;
    public boolean i;
    public int j;
    public int k;
    public View.OnTouchListener l;
    public Paint m;
    public boolean n;
    public Rect o;
    public Path p;
    public uy2 q;
    public float r;
    public float s;
    public h93 y;
    public a12 z;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            if (hv.v(RecyclerView.this.y)) {
                outline.setRect(0, 0, RecyclerView.this.getWidth(), RecyclerView.this.getHeight());
                return;
            }
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.z.setBounds(0, 0, recyclerView.getWidth(), RecyclerView.this.getHeight());
            RecyclerView.this.z.getOutline(outline);
        }
    }

    public interface b<Type> {
        void a(Object obj, int i);
    }

    public static abstract class c extends RecyclerView.OnScrollListener {
    }

    public RecyclerView(Context context) {
        super(nv.a(context), null, R.attr.carbon_recyclerViewStyle);
        this.e = true;
        this.h = 0L;
        this.i = false;
        this.j = 0;
        this.k = 0;
        this.m = new Paint(3);
        this.n = false;
        this.o = new Rect();
        this.p = new Path();
        this.r = 0.0f;
        this.s = 0.0f;
        this.y = new h93();
        this.z = new a12(this.y);
        this.C = new Rect();
        this.D = new RectF();
        this.E = new se3(this);
        this.F = null;
        this.G = null;
        this.I = new ArrayList();
        this.O = new d6(this, 2);
        this.P = new tt3(this, 1);
        this.T = Integer.MAX_VALUE;
        this.U = Integer.MAX_VALUE;
        this.V = new ArrayList();
        i(null, R.attr.carbon_recyclerViewStyle);
    }

    public static /* synthetic */ void a(RecyclerView recyclerView) {
        recyclerView.l();
        ViewCompat.postInvalidateOnAnimation(recyclerView);
    }

    public static /* synthetic */ void c(RecyclerView recyclerView) {
        recyclerView.n();
        ViewCompat.postInvalidateOnAnimation(recyclerView);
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
            this.m.setAlpha((int) (fA * 127.0f));
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), this.m, 31);
            Matrix matrix = getMatrix();
            this.z.setTintList(this.B);
            this.z.setAlpha(68);
            this.z.f(translationZ);
            float f = translationZ / 2.0f;
            this.z.setBounds(getLeft(), (int) (getTop() + f), getRight(), (int) (getBottom() + f));
            this.z.draw(canvas);
            if (iSaveLayer != 0) {
                canvas.translate(getLeft(), getTop());
                canvas.concat(matrix);
                this.m.setXfermode(hv.c);
            }
            if (z) {
                this.p.setFillType(Path.FillType.WINDING);
                canvas.drawPath(this.p, this.m);
            }
            if (iSaveLayer != 0) {
                canvas.restoreToCount(iSaveLayer);
                this.m.setXfermode(null);
                this.m.setAlpha(255);
            }
        }
    }

    public final void d(@NonNull Canvas canvas) {
        Collections.sort(getViews(), new op0());
        super.dispatchDraw(canvas);
        if (this.Q != null) {
            f(canvas);
        }
        uy2 uy2Var = this.q;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.q.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(@NonNull Canvas canvas) {
        boolean z = !hv.v(this.y);
        if (hv.b) {
            ColorStateList colorStateList = this.B;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.B.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.A;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.A.getDefaultColor()));
            }
        }
        if (isInEditMode() && !this.n && z && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            d(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.p, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.m);
        } else if (this.n || !z || getWidth() <= 0 || getHeight() <= 0 || hv.a) {
            d(canvas);
        } else {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            d(canvas);
            this.m.setXfermode(hv.c);
            if (z) {
                canvas.drawPath(this.p, this.m);
            }
            this.m.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
        }
        this.n = false;
        if (this.a != null) {
            int iComputeVerticalScrollOffset = computeVerticalScrollOffset();
            if (!this.a.b()) {
                int iSave = canvas.save();
                int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                canvas.translate(getPaddingLeft(), this.c + Math.min(0, iComputeVerticalScrollOffset));
                this.a.g(width, getHeight());
                if (this.a.a(canvas)) {
                    invalidate();
                }
                canvas.restoreToCount(iSave);
            }
            if (this.b.b()) {
                return;
            }
            int iSave2 = canvas.save();
            int width2 = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int height = getHeight();
            canvas.translate(getPaddingLeft() + (-width2), (-this.d) + height);
            canvas.rotate(180.0f, width2, 0.0f);
            this.b.g(width2, height);
            if (this.b.a(canvas)) {
                invalidate();
            }
            canvas.restoreToCount(iSave2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00df  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: carbon.widget.RecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(@NonNull Canvas canvas) {
        this.n = true;
        boolean zV = true ^ hv.v(this.y);
        if (hv.b) {
            ColorStateList colorStateList = this.B;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.B.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.A;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.A.getDefaultColor()));
            }
        }
        if (isInEditMode() && zV && getWidth() > 0 && getHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            e(new Canvas(bitmapCreateBitmap));
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
            new Canvas(bitmapCreateBitmap2).drawPath(this.p, new Paint(-1));
            for (int i = 0; i < getWidth(); i++) {
                for (int i2 = 0; i2 < getHeight(); i2++) {
                    bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
                }
            }
            canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.m);
            return;
        }
        if (getWidth() <= 0 || getHeight() <= 0 || ((!zV || hv.a) && this.y.a())) {
            e(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        e(canvas);
        this.m.setXfermode(hv.c);
        if (zV) {
            this.p.setFillType(Path.FillType.INVERSE_WINDING);
            canvas.drawPath(this.p, this.m);
        }
        this.m.setXfermode(null);
        canvas.restoreToCount(iSaveLayer);
        this.m.setXfermode(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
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
        uy2 uy2Var = this.q;
        if (uy2Var != null && uy2Var.c() != 2) {
            this.q.setState(getDrawableState());
        }
        se3 se3Var = this.E;
        if (se3Var != null) {
            se3Var.c(getDrawableState());
        }
        ColorStateList colorStateList = this.J;
        if (colorStateList != null && (colorStateList instanceof AnimatedColorStateList)) {
            ((AnimatedColorStateList) colorStateList).c(getDrawableState());
        }
        ColorStateList colorStateList2 = this.L;
        if (colorStateList2 == null || !(colorStateList2 instanceof AnimatedColorStateList)) {
            return;
        }
        ((AnimatedColorStateList) colorStateList2).c(getDrawableState());
    }

    public final void e(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.Q != null) {
            f(canvas);
        }
        uy2 uy2Var = this.q;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.q.draw(canvas);
    }

    public final void f(Canvas canvas) {
        this.S.setStrokeWidth(this.R * 2.0f);
        this.S.setColor(this.Q.getColorForState(getDrawableState(), this.Q.getDefaultColor()));
        this.p.setFillType(Path.FillType.WINDING);
        canvas.drawPath(this.p, this.S);
    }

    @Override // defpackage.nm3
    public final void g(int i, int i2, int i3, int i4) {
        this.C.set(i, i2, i3, i4);
    }

    @Override // defpackage.e8
    public Animator getAnimator() {
        return this.H;
    }

    @Override // defpackage.nl3
    public ColorStateList getBackgroundTint() {
        return this.L;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.M;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        if (this.i) {
            return super.getChildDrawingOrder(i, i2);
        }
        if (this.I.size() != i) {
            getViews();
        }
        return indexOfChild((View) this.I.get(i2));
    }

    @Override // android.view.View, defpackage.e93
    public float getElevation() {
        return this.r;
    }

    @Override // defpackage.e93
    public ColorStateList getElevationShadowColor() {
        return this.A;
    }

    @Override // android.view.View
    public final void getHitRect(@NonNull Rect rect) {
        Matrix matrix = getMatrix();
        if (matrix.isIdentity()) {
            rect.set(getLeft(), getTop(), getRight(), getBottom());
        } else {
            this.D.set(0.0f, 0.0f, getWidth(), getHeight());
            matrix.mapRect(this.D);
            rect.set(getLeft() + ((int) this.D.left), getTop() + ((int) this.D.top), getLeft() + ((int) this.D.right), getTop() + ((int) this.D.bottom));
        }
        int i = rect.left;
        Rect rect2 = this.C;
        rect.left = i - rect2.left;
        rect.top -= rect2.top;
        rect.right += rect2.right;
        rect.bottom += rect2.bottom;
    }

    public Animator getInAnimator() {
        return this.F;
    }

    public int getListScrollX() {
        return this.j;
    }

    public int getListScrollY() {
        return this.k;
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

    public int getMaxScrollX() {
        RecyclerView.Adapter adapter = getAdapter();
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (adapter == null || layoutManager == null || getChildCount() == 0 || adapter.getItemCount() == 0) {
            return 0;
        }
        View childAt = getChildAt(getChildCount() - 1);
        if (getChildAdapterPosition(childAt) == adapter.getItemCount()) {
            return Math.max(0, childAt.getRight() - getWidth());
        }
        return Integer.MAX_VALUE;
    }

    public int getMaxScrollY() {
        RecyclerView.Adapter adapter = getAdapter();
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (adapter == null || layoutManager == null || getChildCount() == 0 || adapter.getItemCount() == 0) {
            return 0;
        }
        View childAt = getChildAt(getChildCount() - 1);
        if (getChildAdapterPosition(childAt) == adapter.getItemCount()) {
            return Math.max(0, childAt.getBottom() - getHeight());
        }
        return Integer.MAX_VALUE;
    }

    public int getMaximumHeight() {
        return this.U;
    }

    public int getMaximumWidth() {
        return this.T;
    }

    public Animator getOutAnimator() {
        return this.G;
    }

    @Override // android.view.View
    public int getOutlineAmbientShadowColor() {
        return this.A.getDefaultColor();
    }

    @Override // android.view.View
    public int getOutlineSpotShadowColor() {
        return this.B.getDefaultColor();
    }

    @Override // defpackage.bz2
    public uy2 getRippleDrawable() {
        return this.q;
    }

    @Override // defpackage.t93
    public h93 getShapeModel() {
        return this.y;
    }

    @Override // defpackage.te3
    public se3 getStateAnimator() {
        return this.E;
    }

    public ColorStateList getStroke() {
        return this.Q;
    }

    public float getStrokeWidth() {
        return this.R;
    }

    public ColorStateList getTint() {
        return this.J;
    }

    public PorterDuff.Mode getTintMode() {
        return this.K;
    }

    public Rect getTouchMargin() {
        return this.C;
    }

    @Override // android.view.View, defpackage.e93
    public float getTranslationZ() {
        return this.s;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<android.view.View>] */
    public List<View> getViews() {
        this.I.clear();
        for (int i = 0; i < getChildCount(); i++) {
            this.I.add(getChildAt(i));
        }
        return this.I;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<gc2>] */
    public final void h() {
        ?? r0 = this.V;
        if (r0 == 0) {
            return;
        }
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            ((gc2) it.next()).a();
        }
    }

    public final void i(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.M, i, R.style.carbon_RecyclerView);
        for (int i2 = 0; i2 < typedArrayObtainStyledAttributes.getIndexCount(); i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == 29) {
                setOverScrollMode(typedArrayObtainStyledAttributes.getInt(index, 0));
            } else if (index == 3) {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(index);
                float dimension = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
                if (drawable != null && dimension > 0.0f) {
                    cm0 cm0Var = new cm0(drawable, (int) dimension);
                    cm0Var.c = s6.c;
                    addItemDecoration(cm0Var);
                }
            } else if (index == 36) {
                setEdgeEffectOffsetTop(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
            } else if (index == 35) {
                setEdgeEffectOffsetBottom(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
            }
        }
        hv.n(this, typedArrayObtainStyledAttributes, e0);
        hv.i(this, typedArrayObtainStyledAttributes, W);
        hv.q(this, typedArrayObtainStyledAttributes, d0);
        hv.t(this, typedArrayObtainStyledAttributes, a0);
        hv.s(this, typedArrayObtainStyledAttributes, b0);
        hv.k(this, typedArrayObtainStyledAttributes, c0);
        typedArrayObtainStyledAttributes.recycle();
        setClipToPadding(false);
        setWillNotDraw(false);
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
        uy2 uy2Var = this.q;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).invalidate();
        }
        if (this.r > 0.0f || !hv.v(this.y)) {
            ((View) getParent()).invalidate();
        }
    }

    public final void k(long j) {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.q;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
        if (this.r > 0.0f || !hv.v(this.y)) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final void l() {
        Object background = getBackground();
        boolean z = background instanceof uy2;
        ?? background2 = background;
        if (z) {
            background2 = ((uy2) background).getBackground();
        }
        if (background2 == 0) {
            return;
        }
        hv.w(background2, this.L);
        hv.y(background2, this.M);
    }

    public final void m() {
        if (hv.a) {
            setClipToOutline(true);
            setOutlineProvider(new a());
        }
        this.o.set(0, 0, getWidth(), getHeight());
        this.z.e(this.o, this.p);
    }

    public final void n() {
        ColorStateList colorStateList = this.J;
        if (colorStateList == null) {
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), this.J.getDefaultColor());
        ep0 ep0Var = this.a;
        if (ep0Var != null) {
            ep0Var.f(colorForState);
        }
        ep0 ep0Var2 = this.b;
        if (ep0Var2 != null) {
            ep0Var2.f(colorForState);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void offsetChildrenHorizontal(int i) {
        super.offsetChildrenHorizontal(i);
        this.j -= i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void offsetChildrenVertical(int i) {
        super.offsetChildrenVertical(i);
        this.k -= i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        m();
        uy2 uy2Var = this.q;
        if (uy2Var != null) {
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > this.T || getMeasuredHeight() > this.U) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.T;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            }
            int measuredHeight = getMeasuredHeight();
            int i4 = this.U;
            if (measuredHeight > i4) {
                i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            }
            super.onMeasure(i, i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onScrolled(int i, int i2) {
        super.onScrolled(i, i2);
        if (this.e || this.a == null) {
            return;
        }
        int iComputeVerticalScrollRange = computeVerticalScrollRange() - getHeight();
        int i3 = this.g;
        boolean z = true;
        if (i3 != 0 && (i3 != 1 || iComputeVerticalScrollRange <= 0)) {
            z = false;
        }
        if (z) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i4 = (int) ((i2 * 1000.0f) / (jCurrentTimeMillis - this.h));
            if (computeVerticalScrollOffset() == 0 && i2 < 0) {
                this.a.c(-i4);
            } else if (computeVerticalScrollOffset() == iComputeVerticalScrollRange && i2 > 0) {
                this.b.c(i4);
            }
            this.h = jCurrentTimeMillis;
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

    @Override // defpackage.nl3
    public void setAnimateColorChangesEnabled(boolean z) {
        this.N = z;
        ColorStateList colorStateList = this.J;
        if (colorStateList != null && !(colorStateList instanceof AnimatedColorStateList)) {
            setTintList(AnimatedColorStateList.a(colorStateList, this.O));
        }
        ColorStateList colorStateList2 = this.L;
        if (colorStateList2 == null || (colorStateList2 instanceof AnimatedColorStateList)) {
            return;
        }
        setBackgroundTintList(AnimatedColorStateList.a(colorStateList2, this.P));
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
        uy2 uy2Var = this.q;
        if (uy2Var != null && uy2Var.c() == 2) {
            this.q.setCallback(null);
            this.q = null;
        }
        super.setBackgroundDrawable(drawable);
        l();
    }

    public void setBackgroundTint(int i) {
        setBackgroundTintList(ColorStateList.valueOf(i));
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.N && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.P);
        }
        this.L = colorStateList;
        l();
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        this.M = mode;
        l();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setChildDrawingOrderCallback(RecyclerView.ChildDrawingOrderCallback childDrawingOrderCallback) {
        super.setChildDrawingOrderCallback(childDrawingOrderCallback);
        this.i = childDrawingOrderCallback != null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        super.setClipToPadding(z);
    }

    public void setCornerCut(float f) {
        this.y.b(new rc0(f));
        setShapeModel(this.y);
    }

    public void setCornerRadius(float f) {
        this.y.b(new mz2(f));
        setShapeModel(this.y);
    }

    public void setEdgeEffectOffsetBottom(float f) {
        this.d = f;
    }

    public void setEdgeEffectOffsetTop(float f) {
        this.c = f;
    }

    @Override // android.view.View, defpackage.e93
    public void setElevation(float f) {
        if (hv.b) {
            super.setElevation(f);
            super.setTranslationZ(this.s);
        } else if (hv.a) {
            if (this.A == null || this.B == null) {
                super.setElevation(f);
                super.setTranslationZ(this.s);
            } else {
                super.setElevation(0.0f);
                super.setTranslationZ(0.0f);
            }
        } else if (f != this.r && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.r = f;
    }

    @Override // defpackage.e93
    public void setElevationShadowColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        this.A = colorStateList;
        setElevation(this.r);
        setTranslationZ(this.s);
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
        Animator animator2 = this.F;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.F = animator;
        if (animator != null) {
            animator.setTarget(this);
        }
    }

    @Override // defpackage.j12
    public void setMaximumHeight(int i) {
        this.U = i;
        requestLayout();
    }

    @Override // defpackage.j12
    public void setMaximumWidth(int i) {
        this.T = i;
        requestLayout();
    }

    public void setOnDispatchTouchListener(View.OnTouchListener onTouchListener) {
        this.l = onTouchListener;
    }

    @Override // defpackage.e8
    public void setOutAnimator(Animator animator) {
        Animator animator2 = this.G;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.G = animator;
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
    public void setOverScrollMode(int i) {
        if (i == 2) {
            this.a = null;
            this.b = null;
        } else if (this.a == null) {
            getContext();
            this.a = new ep0();
            this.b = new ep0();
            n();
        }
        super.setOverScrollMode(2);
        this.g = i;
    }

    public void setPagination(c cVar) {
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
        uy2 uy2Var2 = this.q;
        if (uy2Var2 != null) {
            uy2Var2.setCallback(null);
            if (this.q.c() == 2) {
                super.setBackgroundDrawable(this.q.getBackground());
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
        this.q = uy2Var;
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
        this.y = h93Var;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        m();
    }

    @Override // defpackage.gg3
    public void setStroke(ColorStateList colorStateList) {
        this.Q = colorStateList;
        if (colorStateList != null && this.S == null) {
            Paint paint = new Paint(1);
            this.S = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
    }

    @Override // defpackage.gg3
    public void setStrokeWidth(float f) {
        this.R = f;
    }

    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // defpackage.nl3
    public void setTintList(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = null;
        } else if (this.N && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.O);
        }
        this.J = colorStateList;
        n();
    }

    @Override // defpackage.nl3
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.K = mode;
        n();
    }

    public void setTouchMarginBottom(int i) {
        this.C.bottom = i;
    }

    public void setTouchMarginLeft(int i) {
        this.C.left = i;
    }

    public void setTouchMarginRight(int i) {
        this.C.right = i;
    }

    public void setTouchMarginTop(int i) {
        this.C.top = i;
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
        float f2 = this.s;
        if (f == f2) {
            return;
        }
        if (hv.b) {
            super.setTranslationZ(f);
        } else if (hv.a) {
            if (this.A == null || this.B == null) {
                super.setTranslationZ(f);
            } else {
                super.setTranslationZ(0.0f);
            }
        } else if (f != f2 && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.s = f;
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
        return super.verifyDrawable(drawable) || this.q == drawable;
    }

    @Override // defpackage.e93
    public void setOutlineAmbientShadowColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        if (hv.b) {
            super.setOutlineAmbientShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.r);
            setTranslationZ(this.s);
        }
    }

    @Override // defpackage.e93
    public void setOutlineSpotShadowColor(ColorStateList colorStateList) {
        this.B = colorStateList;
        if (hv.b) {
            super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.r);
            setTranslationZ(this.s);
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
        this.B = colorStateListValueOf;
        this.A = colorStateListValueOf;
        setElevation(this.r);
        setTranslationZ(this.s);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        j();
    }

    public void setStroke(int i) {
        setStroke(ColorStateList.valueOf(i));
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.M, R.attr.carbon_recyclerViewStyle, 32), attributeSet, R.attr.carbon_recyclerViewStyle);
        this.e = true;
        this.h = 0L;
        this.i = false;
        this.j = 0;
        this.k = 0;
        this.m = new Paint(3);
        this.n = false;
        this.o = new Rect();
        this.p = new Path();
        this.r = 0.0f;
        this.s = 0.0f;
        this.y = new h93();
        this.z = new a12(this.y);
        this.C = new Rect();
        this.D = new RectF();
        this.E = new se3(this);
        this.F = null;
        this.G = null;
        this.I = new ArrayList();
        this.O = new e6(this, 1);
        this.P = new c6(this, 3);
        this.T = Integer.MAX_VALUE;
        this.U = Integer.MAX_VALUE;
        this.V = new ArrayList();
        i(attributeSet, R.attr.carbon_recyclerViewStyle);
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.M, i, 32), attributeSet, i);
        this.e = true;
        this.h = 0L;
        this.i = false;
        this.j = 0;
        this.k = 0;
        this.m = new Paint(3);
        this.n = false;
        this.o = new Rect();
        this.p = new Path();
        this.r = 0.0f;
        this.s = 0.0f;
        this.y = new h93();
        this.z = new a12(this.y);
        this.C = new Rect();
        this.D = new RectF();
        this.E = new se3(this);
        this.F = null;
        this.G = null;
        this.I = new ArrayList();
        this.O = new gw0(this, 1);
        this.P = new b6(this, 2);
        this.T = Integer.MAX_VALUE;
        this.U = Integer.MAX_VALUE;
        this.V = new ArrayList();
        i(attributeSet, i);
    }
}
