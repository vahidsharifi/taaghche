package carbon.widget;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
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
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import carbon.animation.AnimatedColorStateList;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.a12;
import defpackage.a6;
import defpackage.bz2;
import defpackage.d5;
import defpackage.e8;
import defpackage.e93;
import defpackage.gc2;
import defpackage.gg3;
import defpackage.h61;
import defpackage.h93;
import defpackage.hg;
import defpackage.hv;
import defpackage.ig;
import defpackage.j12;
import defpackage.mz2;
import defpackage.n6;
import defpackage.nl3;
import defpackage.nm3;
import defpackage.ps;
import defpackage.qs;
import defpackage.rc0;
import defpackage.rs;
import defpackage.se3;
import defpackage.t93;
import defpackage.te3;
import defpackage.uy2;
import defpackage.wp3;
import defpackage.z5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class Button extends android.widget.Button implements e93, bz2, nm3, te3, e8, t93, nl3, gg3, j12, ig {
    public static int[] S = {36, 39, 37, 38};
    public static int[] T = {32, 35};
    public static int[] U = {45, 47, 49, 48, 46};
    public static int[] V = {43, 44, 12, 13, 7};
    public static int[] W = {40, 41};
    public static int[] a0 = {23, 22, 21, 20, 19, 18, 17, 16, 15, 14};
    public static int[] b0 = {34, 33};
    public static int[] c0 = {24, 26, 25, 27};
    public static int[] d0 = {11, 9, 8, 10};
    public ValueAnimator.AnimatorUpdateListener A;
    public ValueAnimator.AnimatorUpdateListener B;
    public ColorStateList C;
    public float D;
    public Paint E;
    public int F;
    public int G;
    public hg H;
    public float I;
    public float J;
    public float K;
    public float[] L;
    public RectF M;
    public RectF N;
    public float O;
    public float P;
    public int Q;
    public List<gc2> R;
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

    public class a extends ResourcesCompat.FontCallback {
        public final /* synthetic */ AtomicBoolean a;
        public final /* synthetic */ WeakReference b;
        public final /* synthetic */ int c;

        public a(AtomicBoolean atomicBoolean, WeakReference weakReference, int i) {
            this.a = atomicBoolean;
            this.b = weakReference;
            this.c = i;
        }

        @Override // androidx.core.content.res.ResourcesCompat.FontCallback
        /* JADX INFO: renamed from: onFontRetrievalFailed */
        public final void lambda$callbackFailAsync$1(int i) {
        }

        @Override // androidx.core.content.res.ResourcesCompat.FontCallback
        /* JADX INFO: renamed from: onFontRetrieved */
        public final void lambda$callbackSuccessAsync$0(@NonNull Typeface typeface) {
            android.widget.TextView textView;
            if (!this.a.get() || (textView = (android.widget.TextView) this.b.get()) == null) {
                return;
            }
            textView.setTypeface(typeface, this.c);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            if (hv.v(Button.this.g)) {
                outline.setRect(0, 0, Button.this.getWidth(), Button.this.getHeight());
                return;
            }
            Button button = Button.this;
            button.h.setBounds(0, 0, button.getWidth(), Button.this.getHeight());
            Button.this.h.getOutline(outline);
        }
    }

    public Button(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.f, R.attr.buttonStyle, 42), attributeSet, R.attr.buttonStyle);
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
        int i = 1;
        this.z = new a6(this, i);
        this.A = new rs(this, 0);
        this.B = new n6(this, i);
        this.F = Integer.MAX_VALUE;
        this.G = Integer.MAX_VALUE;
        this.H = hg.None;
        this.M = new RectF();
        this.N = new RectF();
        this.O = 1.0f;
        this.P = 0.0f;
        this.Q = -1;
        this.R = new ArrayList();
        f(attributeSet, R.attr.buttonStyle);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: carbon.widget.Button.a():void");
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

    public final void c(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.C != null) {
            this.E.setStrokeWidth(this.D * 2.0f);
            this.E.setColor(this.C.getColorForState(getDrawableState(), this.C.getDefaultColor()));
            this.c.setFillType(Path.FillType.WINDING);
            canvas.drawPath(this.c, this.E);
        }
        uy2 uy2Var = this.d;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.d.draw(canvas);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<gc2>] */
    public final void d() {
        ?? r0 = this.R;
        if (r0 == 0) {
            return;
        }
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            ((gc2) it.next()).a();
        }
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
        if (!isInEditMode()) {
            if (getWidth() <= 0 || getHeight() <= 0 || ((!z || hv.a) && this.g.a())) {
                c(canvas);
                return;
            }
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            c(canvas);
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
            c(canvas);
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        c(new Canvas(bitmapCreateBitmap));
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap2).drawPath(this.c, new Paint(-1));
        for (int i = 0; i < getWidth(); i++) {
            for (int i2 = 0; i2 < getHeight(); i2++) {
                bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
            }
        }
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.a);
    }

    @Override // android.widget.TextView, android.view.View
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
        ColorStateList textColors = getTextColors();
        if (textColors instanceof AnimatedColorStateList) {
            ((AnimatedColorStateList) textColors).c(getDrawableState());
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

    public final void e(TypedArray typedArray, int i, int i2) {
        WeakReference weakReference = new WeakReference(this);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        a aVar = new a(atomicBoolean, weakReference, i);
        try {
            Typeface font = ResourcesCompat.getFont(getContext(), typedArray.getResourceId(i2, 0), new TypedValue(), i, aVar);
            if (font != null) {
                atomicBoolean.set(true);
                setTypeface(font, i);
            }
        } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
        }
    }

    public final void f(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.f, i, ir.mservices.mybook.R.style.carbon_Button);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        if (resourceId != -1) {
            j(resourceId, typedArrayObtainStyledAttributes.hasValue(2));
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(1, 0);
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & 2) != 0;
        for (int i3 = 0; i3 < typedArrayObtainStyledAttributes.getIndexCount(); i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (!isInEditMode() && index == 30) {
                setTypeface(wp3.a(getContext(), typedArrayObtainStyledAttributes.getString(index)));
            } else if (index == 29) {
                setTypeface(wp3.b(getContext(), typedArrayObtainStyledAttributes.getString(index), i2));
                z = false;
                z2 = false;
            } else if (index == 28) {
                e(typedArrayObtainStyledAttributes, i2, index);
            } else if (index == 6) {
                setAllCaps(typedArrayObtainStyledAttributes.getBoolean(index, true));
            } else if (index == 5) {
                setSingleLine(typedArrayObtainStyledAttributes.getBoolean(index, false));
            } else if (index == 4) {
                setMaxLines(typedArrayObtainStyledAttributes.getInt(index, Integer.MAX_VALUE));
            }
        }
        TextPaint paint = getPaint();
        if (z) {
            paint.setFakeBoldText(true);
        }
        if (z2) {
            paint.setTextSkewX(-0.25f);
        }
        hv.l(this, typedArrayObtainStyledAttributes, 3);
        hv.m(this, typedArrayObtainStyledAttributes, 2);
        hv.r(this, typedArrayObtainStyledAttributes, S);
        hv.n(this, typedArrayObtainStyledAttributes, c0);
        hv.t(this, typedArrayObtainStyledAttributes, V);
        hv.i(this, typedArrayObtainStyledAttributes, T);
        hv.u(this, typedArrayObtainStyledAttributes, U);
        hv.q(this, typedArrayObtainStyledAttributes, b0);
        hv.o(this, typedArrayObtainStyledAttributes, 31);
        hv.s(this, typedArrayObtainStyledAttributes, W);
        hv.k(this, typedArrayObtainStyledAttributes, a0);
        hv.j(this, typedArrayObtainStyledAttributes, d0);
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

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        return (int) this.K;
    }

    @NonNull
    public hg getAutoSizeText() {
        return this.H;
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

    public float getMaxTextSize() {
        return this.J;
    }

    public int getMaximumHeight() {
        return this.G;
    }

    public int getMaximumWidth() {
        return this.F;
    }

    public float getMinTextSize() {
        return this.I;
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
        return this.C;
    }

    public float getStrokeWidth() {
        return this.D;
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

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        super.invalidateDrawable(drawable);
        h();
    }

    public final void j(int i, boolean z) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(i, h61.S);
        if (typedArrayObtainStyledAttributes != null) {
            int i2 = typedArrayObtainStyledAttributes.getInt(2, 0);
            boolean z2 = (i2 & 1) != 0;
            boolean z3 = (i2 & 2) != 0;
            for (int i3 = 0; i3 < typedArrayObtainStyledAttributes.getIndexCount(); i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (!isInEditMode() && index == 15) {
                    setTypeface(wp3.a(getContext(), typedArrayObtainStyledAttributes.getString(index)));
                } else if (index == 14) {
                    setTypeface(wp3.b(getContext(), typedArrayObtainStyledAttributes.getString(index), i2));
                    z2 = false;
                    z3 = false;
                } else if (index == 13) {
                    e(typedArrayObtainStyledAttributes, i2, index);
                } else if (index == 10) {
                    setAllCaps(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (!z && index == 3) {
                    hv.m(this, typedArrayObtainStyledAttributes, index);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            TextPaint paint = getPaint();
            if (z2) {
                paint.setFakeBoldText(true);
            }
            if (z3) {
                paint.setTextSkewX(-0.25f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final void k() {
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

    public final void l() {
        if (hv.a) {
            setClipToOutline(true);
            setOutlineProvider(new b());
        }
        this.b.set(0, 0, getWidth(), getHeight());
        this.h.e(this.b, this.c);
    }

    public final void m() {
        Drawable[] compoundDrawables = getCompoundDrawables();
        int i = 0;
        if (this.p == null || this.q == null) {
            int length = compoundDrawables.length;
            while (i < length) {
                Drawable drawable = compoundDrawables[i];
                if (drawable != null) {
                    hv.w(drawable, null);
                    if (drawable.isStateful()) {
                        drawable.setState(getDrawableState());
                    }
                }
                i++;
            }
            return;
        }
        int length2 = compoundDrawables.length;
        while (i < length2) {
            Drawable drawable2 = compoundDrawables[i];
            if (drawable2 != null) {
                hv.x(drawable2, this.p, this.q);
                if (drawable2.isStateful()) {
                    drawable2.setState(getDrawableState());
                }
            }
            i++;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        l();
        uy2 uy2Var = this.d;
        if (uy2Var != null) {
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > this.F || getMeasuredHeight() > this.G) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.F;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            }
            int measuredHeight = getMeasuredHeight();
            int i4 = this.G;
            if (measuredHeight > i4) {
                i2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
            }
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        a();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        a();
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j) {
        super.postInvalidateDelayed(j);
        i(j);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        if (z) {
            setTransformationMethod(new d5(getContext()));
        } else {
            setTransformationMethod(null);
        }
    }

    @Override // android.view.View
    public void setAlpha(@FloatRange(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = 1.0d) float f) {
        super.setAlpha(f);
        h();
        d();
    }

    @Override // defpackage.nl3
    public void setAnimateColorChangesEnabled(boolean z) {
        this.y = z;
        ColorStateList colorStateList = this.p;
        if (colorStateList != null && !(colorStateList instanceof AnimatedColorStateList)) {
            setTintList(AnimatedColorStateList.a(colorStateList, this.z));
        }
        ColorStateList colorStateList2 = this.r;
        if (colorStateList2 != null && !(colorStateList2 instanceof AnimatedColorStateList)) {
            setBackgroundTintList(AnimatedColorStateList.a(colorStateList2, this.A));
        }
        if (getTextColors() instanceof AnimatedColorStateList) {
            return;
        }
        setTextColor(AnimatedColorStateList.a(getTextColors(), this.B));
    }

    public void setAutoSizeStepGranularity(int i) {
        setAutoSizeStepGranularity(i);
    }

    @Override // defpackage.ig
    public void setAutoSizeText(@NonNull hg hgVar) {
        this.H = hgVar;
        a();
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
        k();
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
        k();
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        this.s = mode;
        k();
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        m();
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

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    @Override // android.widget.TextView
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

    @Override // android.widget.TextView
    public final void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.O = f2;
        this.P = f;
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        super.setLines(i);
        a();
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        super.setMaxLines(i);
        this.Q = i;
        a();
    }

    @Override // defpackage.ig
    public void setMaxTextSize(float f) {
        this.J = f;
        this.L = null;
        a();
    }

    @Override // defpackage.j12
    public void setMaximumHeight(int i) {
        this.G = i;
        requestLayout();
    }

    @Override // defpackage.j12
    public void setMaximumWidth(int i) {
        this.F = i;
        requestLayout();
    }

    @Override // defpackage.ig
    public void setMinTextSize(float f) {
        this.I = f;
        this.L = null;
        a();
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
        d();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        super.setPivotY(f);
        h();
        d();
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
        d();
    }

    @Override // android.view.View
    public void setRotationX(float f) {
        super.setRotationX(f);
        h();
        d();
    }

    @Override // android.view.View
    public void setRotationY(float f) {
        super.setRotationY(f);
        h();
        d();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        h();
        d();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        h();
        d();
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
        l();
    }

    @Override // android.widget.TextView
    public final void setSingleLine() {
        super.setSingleLine();
        a();
    }

    @Override // defpackage.gg3
    public void setStroke(ColorStateList colorStateList) {
        this.C = colorStateList;
        if (colorStateList != null && this.E == null) {
            Paint paint = new Paint(1);
            this.E = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
    }

    @Override // defpackage.gg3
    public void setStrokeWidth(float f) {
        this.D = f;
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        a();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(@NonNull Context context, int i) {
        super.setTextAppearance(context, i);
        j(i, false);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        if (this.y && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.B);
        }
        super.setTextColor(colorStateList);
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        a();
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
        m();
    }

    @Override // defpackage.nl3
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.q = mode;
        m();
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
        d();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        h();
        d();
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

    @Override // android.widget.TextView
    public void setWidth(int i) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            setLayoutParams(new ViewGroup.LayoutParams(i, -2));
        } else {
            layoutParams.width = i;
            setLayoutParams(layoutParams);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || this.d == drawable;
    }

    @Override // defpackage.ig
    public void setAutoSizeStepGranularity(float f) {
        this.K = f;
        this.L = null;
        a();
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

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
        if (!z) {
            super.setMaxLines(-1);
        }
        a();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(getContext(), i);
        j(i, false);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        a();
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

    public Button(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.f, i, 42), attributeSet, i);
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
        int i2 = 0;
        this.z = new qs(this, i2);
        this.A = new z5(this, 1);
        this.B = new ps(this, i2);
        this.F = Integer.MAX_VALUE;
        this.G = Integer.MAX_VALUE;
        this.H = hg.None;
        this.M = new RectF();
        this.N = new RectF();
        this.O = 1.0f;
        this.P = 0.0f;
        this.Q = -1;
        this.R = new ArrayList();
        f(attributeSet, i);
    }
}
