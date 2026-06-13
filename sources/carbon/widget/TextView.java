package carbon.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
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
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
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
import androidx.core.view.ViewCompat;
import carbon.animation.AnimatedColorStateList;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.a12;
import defpackage.a6;
import defpackage.b6;
import defpackage.bz2;
import defpackage.d5;
import defpackage.e8;
import defpackage.e93;
import defpackage.gc2;
import defpackage.gg3;
import defpackage.gv;
import defpackage.gw0;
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
import defpackage.nv;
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
import defpackage.zs3;
import ir.mservices.mybook.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class TextView extends android.widget.TextView implements e93, bz2, nm3, te3, e8, t93, nl3, gg3, j12, zs3, ig {
    public static int[] U = {36, 39, 37, 38};
    public static int[] V = {32, 35};
    public static int[] W = {45, 47, 49, 48, 46};
    public static int[] a0 = {43, 44, 12, 13, 7};
    public static int[] b0 = {40, 41};
    public static int[] c0 = {23, 22, 21, 20, 19, 18, 17, 16, 15, 14};
    public static int[] d0 = {34, 33};
    public static int[] e0 = {24, 26, 25, 27};
    public static int[] f0 = {11, 9, 8, 10};
    public static final int[] g0 = {R.attr.carbon_state_invalid};
    public boolean A;
    public ValueAnimator.AnimatorUpdateListener B;
    public ValueAnimator.AnimatorUpdateListener C;
    public ValueAnimator.AnimatorUpdateListener D;
    public ColorStateList E;
    public float F;
    public Paint G;
    public int H;
    public int I;
    public hg J;
    public float K;
    public float L;
    public float M;
    public float[] N;
    public RectF O;
    public RectF P;
    public float Q;
    public float R;
    public int S;
    public List<gc2> T;
    public TextPaint a;
    public boolean b;
    public Rect c;
    public Path d;
    public uy2 e;
    public float f;
    public float g;
    public h93 h;
    public a12 i;
    public ColorStateList j;
    public ColorStateList k;
    public Rect l;
    public final RectF m;
    public se3 n;
    public Animator o;
    public Animator p;
    public Animator q;
    public ColorStateList r;
    public PorterDuff.Mode s;
    public ColorStateList y;
    public PorterDuff.Mode z;

    public class a extends Paint {
        public a() {
        }

        @Override // android.graphics.Paint
        public final void setColor(int i) {
            if (TextView.this.getSelectionStart() != TextView.this.getSelectionEnd()) {
                super.setColor(i);
            } else {
                TextView.this.getClass();
                super.setColor(0);
            }
        }
    }

    public class b extends ResourcesCompat.FontCallback {
        public final /* synthetic */ AtomicBoolean a;
        public final /* synthetic */ WeakReference b;
        public final /* synthetic */ int c;

        public b(AtomicBoolean atomicBoolean, WeakReference weakReference, int i) {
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

    public class c extends ViewOutlineProvider {
        public c() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            if (hv.v(TextView.this.h)) {
                outline.setRect(0, 0, TextView.this.getWidth(), TextView.this.getHeight());
                return;
            }
            TextView textView = TextView.this;
            textView.i.setBounds(0, 0, textView.getWidth(), TextView.this.getHeight());
            TextView.this.i.getOutline(outline);
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            animator.removeListener(this);
            TextView.this.q = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            animator.removeListener(this);
            TextView.this.q = null;
        }
    }

    public class e extends AnimatorListenerAdapter {
        public final /* synthetic */ int a;

        public e(int i) {
            this.a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            animator.removeListener(this);
            TextView.this.q = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (((ValueAnimator) animator).getAnimatedFraction() == 1.0f) {
                TextView.this.setVisibility(this.a);
            }
            animator.removeListener(this);
            TextView.this.q = null;
        }
    }

    public TextView(Context context) {
        super(nv.a(context), null);
        this.a = new TextPaint(3);
        this.b = true;
        this.c = new Rect();
        this.d = new Path();
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = new h93();
        this.i = new a12(this.h);
        this.l = new Rect();
        this.m = new RectF();
        this.n = new se3(this);
        this.o = null;
        this.p = null;
        this.B = new n6(this, 5);
        this.C = new gw0(this, 2);
        this.D = new b6(this, 3);
        this.H = Integer.MAX_VALUE;
        this.I = Integer.MAX_VALUE;
        this.J = hg.None;
        this.O = new RectF();
        this.P = new RectF();
        this.Q = 1.0f;
        this.R = 0.0f;
        this.S = -1;
        this.T = new ArrayList();
        n(null, android.R.attr.textViewStyle);
    }

    public static /* synthetic */ void d(TextView textView) {
        textView.r();
        ViewCompat.postInvalidateOnAnimation(textView);
    }

    public static /* synthetic */ void e(TextView textView) {
        textView.t();
        ViewCompat.postInvalidateOnAnimation(textView);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void h() {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: carbon.widget.TextView.h():void");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<gc2>] */
    private void k() {
        ?? r0 = this.T;
        if (r0 == 0) {
            return;
        }
        Iterator it = r0.iterator();
        while (it.hasNext()) {
            ((gc2) it.next()).a();
        }
    }

    private void m(TypedArray typedArray, int i, int i2) {
        WeakReference weakReference = new WeakReference(this);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        b bVar = new b(atomicBoolean, weakReference, i);
        try {
            Typeface font = ResourcesCompat.getFont(getContext(), typedArray.getResourceId(i2, 0), new TypedValue(), i, bVar);
            if (font != null) {
                atomicBoolean.set(true);
                setTypeface(font, i);
            }
        } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
        }
    }

    private void o() {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.e;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).invalidate();
        }
        if (this.f > 0.0f || !hv.v(this.h)) {
            ((View) getParent()).invalidate();
        }
    }

    private void p(long j) {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.e;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
        if (this.f > 0.0f || !hv.v(this.h)) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
    }

    private void q(int i, boolean z) {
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
                    m(typedArrayObtainStyledAttributes, i2, index);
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
    private void r() {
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
        ColorStateList colorStateList = this.y;
        if (colorStateList == null || (mode = this.z) == null) {
            hv.w(background2, null);
        } else {
            hv.x(background2, colorStateList, mode);
        }
        if (background2.isStateful()) {
            background2.setState(getDrawableState());
        }
    }

    private void s() {
        if (hv.a) {
            setClipToOutline(true);
            setOutlineProvider(new c());
        }
        this.c.set(0, 0, getWidth(), getHeight());
        this.i.e(this.c, this.d);
    }

    private void t() {
        Drawable[] compoundDrawables = getCompoundDrawables();
        int i = 0;
        if (this.r == null || this.s == null) {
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
                hv.x(drawable2, this.r, this.s);
                if (drawable2.isStateful()) {
                    drawable2.setState(getDrawableState());
                }
            }
            i++;
        }
    }

    @Override // defpackage.zs3
    public final boolean a() {
        return this.b;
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
            this.i.setTintList(this.k);
            this.i.setAlpha(68);
            this.i.f(translationZ);
            float f = translationZ / 2.0f;
            this.i.setBounds(getLeft(), (int) (getTop() + f), getRight(), (int) (getBottom() + f));
            this.i.draw(canvas);
            if (iSaveLayer != 0) {
                canvas.translate(getLeft(), getTop());
                canvas.concat(matrix);
                this.a.setXfermode(hv.c);
            }
            if (z) {
                this.d.setFillType(Path.FillType.WINDING);
                canvas.drawPath(this.d, this.a);
            }
            if (iSaveLayer != 0) {
                canvas.restoreToCount(iSaveLayer);
                this.a.setXfermode(null);
                this.a.setAlpha(255);
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        if (this.e != null && motionEvent.getAction() == 0) {
            this.e.setHotspot(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(@NonNull Canvas canvas) {
        boolean z = !hv.v(this.h);
        if (hv.b) {
            ColorStateList colorStateList = this.k;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.k.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.j;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.j.getDefaultColor()));
            }
        }
        if (!isInEditMode()) {
            if (getWidth() <= 0 || getHeight() <= 0 || ((!z || hv.a) && this.h.a())) {
                j(canvas);
                return;
            }
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            j(canvas);
            this.a.setXfermode(hv.c);
            if (z) {
                this.d.setFillType(Path.FillType.INVERSE_WINDING);
                canvas.drawPath(this.d, this.a);
            }
            this.a.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
            this.a.setXfermode(null);
            return;
        }
        if (!z || getWidth() <= 0 || getHeight() <= 0) {
            j(canvas);
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        j(new Canvas(bitmapCreateBitmap));
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap2).drawPath(this.d, new Paint(-1));
        for (int i = 0; i < getWidth(); i++) {
            for (int i2 = 0; i2 < getHeight(); i2++) {
                bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
            }
        }
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.a);
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        uy2 uy2Var = this.e;
        if (uy2Var != null && uy2Var.c() != 2) {
            this.e.setState(getDrawableState());
        }
        se3 se3Var = this.n;
        if (se3Var != null) {
            se3Var.c(getDrawableState());
        }
        ColorStateList textColors = getTextColors();
        if (textColors instanceof AnimatedColorStateList) {
            ((AnimatedColorStateList) textColors).c(getDrawableState());
        }
        ColorStateList colorStateList = this.r;
        if (colorStateList != null && (colorStateList instanceof AnimatedColorStateList)) {
            ((AnimatedColorStateList) colorStateList).c(getDrawableState());
        }
        ColorStateList colorStateList2 = this.y;
        if (colorStateList2 == null || !(colorStateList2 instanceof AnimatedColorStateList)) {
            return;
        }
        ((AnimatedColorStateList) colorStateList2).c(getDrawableState());
    }

    @Override // defpackage.nm3
    public final void g(int i, int i2, int i3, int i4) {
        this.l.set(i, i2, i3, i4);
    }

    @Override // defpackage.e8
    public Animator getAnimator() {
        return this.q;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        return (int) this.M;
    }

    @NonNull
    public hg getAutoSizeText() {
        return this.J;
    }

    @Override // defpackage.nl3
    public ColorStateList getBackgroundTint() {
        return this.y;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.z;
    }

    @Override // android.view.View, defpackage.e93
    public float getElevation() {
        return this.f;
    }

    @Override // defpackage.e93
    public ColorStateList getElevationShadowColor() {
        return this.j;
    }

    @Override // android.view.View
    public final void getHitRect(@NonNull Rect rect) {
        Matrix matrix = getMatrix();
        if (matrix.isIdentity()) {
            rect.set(getLeft(), getTop(), getRight(), getBottom());
        } else {
            this.m.set(0.0f, 0.0f, getWidth(), getHeight());
            matrix.mapRect(this.m);
            rect.set(getLeft() + ((int) this.m.left), getTop() + ((int) this.m.top), getLeft() + ((int) this.m.right), getTop() + ((int) this.m.bottom));
        }
        int i = rect.left;
        Rect rect2 = this.l;
        rect.left = i - rect2.left;
        rect.top -= rect2.top;
        rect.right += rect2.right;
        rect.bottom += rect2.bottom;
    }

    public Animator getInAnimator() {
        return this.o;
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
        return this.L;
    }

    public int getMaximumHeight() {
        return this.I;
    }

    public int getMaximumWidth() {
        return this.H;
    }

    public float getMinTextSize() {
        return this.K;
    }

    public Animator getOutAnimator() {
        return this.p;
    }

    @Override // android.view.View
    public int getOutlineAmbientShadowColor() {
        return this.j.getDefaultColor();
    }

    @Override // android.view.View
    public int getOutlineSpotShadowColor() {
        return this.k.getDefaultColor();
    }

    @Override // defpackage.bz2
    public uy2 getRippleDrawable() {
        return this.e;
    }

    @Override // defpackage.t93
    public h93 getShapeModel() {
        return this.h;
    }

    @Override // defpackage.te3
    public se3 getStateAnimator() {
        return this.n;
    }

    public ColorStateList getStroke() {
        return this.E;
    }

    public float getStrokeWidth() {
        return this.F;
    }

    public ColorStateList getTint() {
        return this.r;
    }

    public PorterDuff.Mode getTintMode() {
        return this.s;
    }

    public Rect getTouchMargin() {
        return this.l;
    }

    @Override // android.view.View, defpackage.e93
    public float getTranslationZ() {
        return this.g;
    }

    public final Animator i(int i) {
        if (i == 0 && (getVisibility() != 0 || this.q != null)) {
            Animator animator = this.q;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = this.o;
            if (animator2 != null) {
                this.q = animator2;
                animator2.addListener(new d());
                this.q.start();
            }
            setVisibility(i);
        } else if (i == 0 || (getVisibility() != 0 && this.q == null)) {
            setVisibility(i);
        } else {
            Animator animator3 = this.q;
            if (animator3 != null) {
                animator3.cancel();
            }
            Animator animator4 = this.p;
            if (animator4 == null) {
                setVisibility(i);
                return null;
            }
            this.q = animator4;
            animator4.addListener(new e(i));
            this.q.start();
        }
        return this.q;
    }

    @Override // android.view.View
    public final void invalidate(@NonNull Rect rect) {
        super.invalidate(rect);
        o();
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        super.invalidateDrawable(drawable);
        o();
    }

    public final void j(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.E != null) {
            this.G.setStrokeWidth(this.F * 2.0f);
            this.G.setColor(this.E.getColorForState(getDrawableState(), this.E.getDefaultColor()));
            this.d.setFillType(Path.FillType.WINDING);
            canvas.drawPath(this.d, this.G);
        }
        uy2 uy2Var = this.e;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.e.draw(canvas);
    }

    public final void l() {
        int i = this.S;
        if (i <= 1 || i >= Integer.MAX_VALUE || getEllipsize() == null || !(getText() instanceof Spannable)) {
            return;
        }
        try {
            Field declaredField = DynamicLayout.class.getDeclaredField("sStaticLayout");
            declaredField.setAccessible(true);
            StaticLayout staticLayout = (StaticLayout) declaredField.get(DynamicLayout.class);
            if (staticLayout != null) {
                Field declaredField2 = StaticLayout.class.getDeclaredField("mMaximumVisibleLineCount");
                declaredField2.setAccessible(true);
                declaredField2.setInt(staticLayout, this.S);
            }
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (NoSuchFieldException e3) {
            e3.printStackTrace();
        }
    }

    public final void n(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.U, i, R.style.carbon_TextView);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        if (resourceId != -1) {
            q(resourceId, typedArrayObtainStyledAttributes.hasValue(2));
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
                m(typedArrayObtainStyledAttributes, i2, index);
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
        hv.r(this, typedArrayObtainStyledAttributes, U);
        hv.n(this, typedArrayObtainStyledAttributes, e0);
        hv.t(this, typedArrayObtainStyledAttributes, a0);
        hv.i(this, typedArrayObtainStyledAttributes, V);
        hv.u(this, typedArrayObtainStyledAttributes, W);
        hv.q(this, typedArrayObtainStyledAttributes, d0);
        hv.o(this, typedArrayObtainStyledAttributes, 31);
        hv.s(this, typedArrayObtainStyledAttributes, b0);
        hv.k(this, typedArrayObtainStyledAttributes, c0);
        hv.j(this, typedArrayObtainStyledAttributes, f0);
        typedArrayObtainStyledAttributes.recycle();
        try {
            Field declaredField = android.widget.TextView.class.getDeclaredField("mHighlightPaint");
            declaredField.setAccessible(true);
            declaredField.set(this, new a());
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (this.b) {
            return super.onCreateDrawableState(i);
        }
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        View.mergeDrawableStates(iArrOnCreateDrawableState, g0);
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        s();
        uy2 uy2Var = this.e;
        if (uy2Var != null) {
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getMeasuredWidth() > this.H || getMeasuredHeight() > this.I) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.H;
            int iMakeMeasureSpec = measuredWidth > i3 ? View.MeasureSpec.makeMeasureSpec(i3, 1073741824) : i;
            int measuredHeight = getMeasuredHeight();
            int i4 = this.I;
            super.onMeasure(iMakeMeasureSpec, measuredHeight > i4 ? View.MeasureSpec.makeMeasureSpec(i4, 1073741824) : i2);
        }
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE && getMeasuredWidth() == View.MeasureSpec.getSize(i) && getEllipsize() == null) {
            StaticLayout staticLayout = new StaticLayout(getText(), getPaint(), getMeasuredWidth(), Layout.Alignment.ALIGN_NORMAL, this.Q, this.R, true);
            int iMax = 0;
            for (int i5 = 0; i5 < staticLayout.getLineCount(); i5++) {
                iMax = (int) Math.max(iMax, staticLayout.getLineMax(i5));
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(getPaddingRight() + getPaddingLeft() + iMax, 1073741824), i2);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        h();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        h();
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j) {
        super.postInvalidateDelayed(j);
        p(j);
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
        o();
        k();
    }

    @Override // defpackage.nl3
    public void setAnimateColorChangesEnabled(boolean z) {
        this.A = z;
        ColorStateList colorStateList = this.r;
        if (colorStateList != null && !(colorStateList instanceof AnimatedColorStateList)) {
            setTintList(AnimatedColorStateList.a(colorStateList, this.B));
        }
        ColorStateList colorStateList2 = this.y;
        if (colorStateList2 != null && !(colorStateList2 instanceof AnimatedColorStateList)) {
            setBackgroundTintList(AnimatedColorStateList.a(colorStateList2, this.C));
        }
        if (getTextColors() instanceof AnimatedColorStateList) {
            return;
        }
        setTextColor(AnimatedColorStateList.a(getTextColors(), this.D));
    }

    public void setAutoSizeStepGranularity(int i) {
        setAutoSizeStepGranularity(i);
    }

    @Override // defpackage.ig
    public void setAutoSizeText(@NonNull hg hgVar) {
        this.J = hgVar;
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
        uy2 uy2Var = this.e;
        if (uy2Var != null && uy2Var.c() == 2) {
            this.e.setCallback(null);
            this.e = null;
        }
        super.setBackgroundDrawable(drawable);
        r();
    }

    public void setBackgroundTint(int i) {
        setBackgroundTintList(ColorStateList.valueOf(i));
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.A && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.C);
        }
        this.y = colorStateList;
        r();
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        this.z = mode;
        r();
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        t();
    }

    public void setCornerCut(float f) {
        this.h.b(new rc0(f));
        setShapeModel(this.h);
    }

    public void setCornerRadius(float f) {
        this.h.b(new mz2(f));
        setShapeModel(this.h);
    }

    @Override // android.view.View, defpackage.e93
    public void setElevation(float f) {
        if (hv.b) {
            super.setElevation(f);
            super.setTranslationZ(this.g);
        } else if (hv.a) {
            if (this.j == null || this.k == null) {
                super.setElevation(f);
                super.setTranslationZ(this.g);
            } else {
                super.setElevation(0.0f);
                super.setTranslationZ(0.0f);
            }
        } else if (f != this.f && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.f = f;
    }

    @Override // defpackage.e93
    public void setElevationShadowColor(ColorStateList colorStateList) {
        this.k = colorStateList;
        this.j = colorStateList;
        setElevation(this.f);
        setTranslationZ(this.g);
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        super.setEllipsize(truncateAt);
        l();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        super.setGravity(i);
        l();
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
        Animator animator2 = this.o;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.o = animator;
        if (animator != null) {
            animator.setTarget(this);
        }
    }

    @Override // android.widget.TextView
    public final void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.Q = f2;
        this.R = f;
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        super.setLines(i);
        h();
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        super.setMaxLines(i);
        l();
        this.S = i;
        h();
    }

    @Override // defpackage.ig
    public void setMaxTextSize(float f) {
        this.L = f;
        this.N = null;
        h();
    }

    @Override // defpackage.j12
    public void setMaximumHeight(int i) {
        this.I = i;
        requestLayout();
    }

    @Override // defpackage.j12
    public void setMaximumWidth(int i) {
        this.H = i;
        requestLayout();
    }

    @Override // defpackage.ig
    public void setMinTextSize(float f) {
        this.K = f;
        this.N = null;
        h();
    }

    @Override // defpackage.e8
    public void setOutAnimator(Animator animator) {
        Animator animator2 = this.p;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.p = animator;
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
        super.setOverScrollMode(i);
        l();
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        super.setPivotX(f);
        o();
        k();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        super.setPivotY(f);
        o();
        k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bz2
    public void setRippleDrawable(uy2 uy2Var) {
        uy2 uy2Var2 = this.e;
        if (uy2Var2 != null) {
            uy2Var2.setCallback(null);
            if (this.e.c() == 2) {
                super.setBackgroundDrawable(this.e.getBackground());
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
        this.e = uy2Var;
    }

    @Override // android.view.View
    public void setRotation(float f) {
        super.setRotation(f);
        o();
        k();
    }

    @Override // android.view.View
    public void setRotationX(float f) {
        super.setRotationX(f);
        o();
        k();
    }

    @Override // android.view.View
    public void setRotationY(float f) {
        super.setRotationY(f);
        o();
        k();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        o();
        k();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        o();
        k();
    }

    @Override // defpackage.t93
    public void setShapeModel(h93 h93Var) {
        if (!hv.a) {
            postInvalidate();
        }
        this.h = h93Var;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        s();
    }

    @Override // android.widget.TextView
    public final void setSingleLine() {
        super.setSingleLine();
        h();
    }

    @Override // defpackage.gg3
    public void setStroke(ColorStateList colorStateList) {
        this.E = colorStateList;
        if (colorStateList != null && this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
    }

    @Override // defpackage.gg3
    public void setStrokeWidth(float f) {
        this.F = f;
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        l();
        h();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(@NonNull Context context, int i) {
        super.setTextAppearance(context, i);
        q(i, false);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        if (this.A && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.D);
        }
        super.setTextColor(colorStateList);
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        h();
    }

    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    public void setTintList(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = null;
        } else if (this.A && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.B);
        }
        this.r = colorStateList;
        t();
    }

    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.s = mode;
        t();
    }

    public void setTouchMarginBottom(int i) {
        this.l.bottom = i;
    }

    public void setTouchMarginLeft(int i) {
        this.l.left = i;
    }

    public void setTouchMarginRight(int i) {
        this.l.right = i;
    }

    public void setTouchMarginTop(int i) {
        this.l.top = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        o();
        k();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        o();
        k();
    }

    @Override // android.view.View, defpackage.e93
    public void setTranslationZ(float f) {
        float f2 = this.g;
        if (f == f2) {
            return;
        }
        if (hv.b) {
            super.setTranslationZ(f);
        } else if (hv.a) {
            if (this.j == null || this.k == null) {
                super.setTranslationZ(f);
            } else {
                super.setTranslationZ(0.0f);
            }
        } else if (f != f2 && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.g = f;
    }

    public void setValid(boolean z) {
        if (this.b == z) {
            return;
        }
        this.b = z;
        refreshDrawableState();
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
    public boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || this.e == drawable;
    }

    @Override // defpackage.ig
    public void setAutoSizeStepGranularity(float f) {
        this.M = f;
        this.N = null;
        h();
    }

    @Override // defpackage.e93
    public void setOutlineAmbientShadowColor(ColorStateList colorStateList) {
        this.j = colorStateList;
        if (hv.b) {
            super.setOutlineAmbientShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.f);
            setTranslationZ(this.g);
        }
    }

    @Override // defpackage.e93
    public void setOutlineSpotShadowColor(ColorStateList colorStateList) {
        this.k = colorStateList;
        if (hv.b) {
            super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.f);
            setTranslationZ(this.g);
        }
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        o();
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j, int i, int i2, int i3, int i4) {
        super.postInvalidateDelayed(j, i, i2, i3, i4);
        p(j);
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
        if (!z) {
            super.setMaxLines(-1);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(getContext(), i);
        q(i, false);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        h();
    }

    public void setElevationShadowColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        this.k = colorStateListValueOf;
        this.j = colorStateListValueOf;
        setElevation(this.f);
        setTranslationZ(this.g);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        o();
    }

    public void setStroke(int i) {
        setStroke(ColorStateList.valueOf(i));
    }

    public TextView(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.U, android.R.attr.textViewStyle, 42), attributeSet);
        this.a = new TextPaint(3);
        this.b = true;
        this.c = new Rect();
        this.d = new Path();
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = new h93();
        this.i = new a12(this.h);
        this.l = new Rect();
        this.m = new RectF();
        this.n = new se3(this);
        this.o = null;
        this.p = null;
        this.B = new gv(this, 5);
        int i = 4;
        this.C = new qs(this, i);
        this.D = new z5(this, i);
        this.H = Integer.MAX_VALUE;
        this.I = Integer.MAX_VALUE;
        this.J = hg.None;
        this.O = new RectF();
        this.P = new RectF();
        this.Q = 1.0f;
        this.R = 0.0f;
        this.S = -1;
        this.T = new ArrayList();
        n(attributeSet, android.R.attr.textViewStyle);
    }

    public TextView(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.U, i, 42), attributeSet, i);
        int i2 = 3;
        this.a = new TextPaint(3);
        this.b = true;
        this.c = new Rect();
        this.d = new Path();
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = new h93();
        this.i = new a12(this.h);
        this.l = new Rect();
        this.m = new RectF();
        this.n = new se3(this);
        this.o = null;
        this.p = null;
        this.B = new ps(this, i2);
        this.C = new a6(this, 4);
        this.D = new rs(this, i2);
        this.H = Integer.MAX_VALUE;
        this.I = Integer.MAX_VALUE;
        this.J = hg.None;
        this.O = new RectF();
        this.P = new RectF();
        this.Q = 1.0f;
        this.R = 0.0f;
        this.S = -1;
        this.T = new ArrayList();
        n(attributeSet, i);
    }
}
