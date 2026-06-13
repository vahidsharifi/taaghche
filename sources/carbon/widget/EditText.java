package carbon.widget;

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
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import carbon.animation.AnimatedColorStateList;
import carbon.widget.EditText;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.a12;
import defpackage.bz2;
import defpackage.cv;
import defpackage.d5;
import defpackage.dt3;
import defpackage.dv;
import defpackage.e8;
import defpackage.e93;
import defpackage.eq3;
import defpackage.ev;
import defpackage.fv;
import defpackage.gc2;
import defpackage.gg3;
import defpackage.gv;
import defpackage.h61;
import defpackage.h93;
import defpackage.hg;
import defpackage.hv;
import defpackage.ic2;
import defpackage.ig;
import defpackage.j12;
import defpackage.mz2;
import defpackage.nb3;
import defpackage.nl3;
import defpackage.nm3;
import defpackage.qs;
import defpackage.rc0;
import defpackage.ri1;
import defpackage.se3;
import defpackage.t93;
import defpackage.te3;
import defpackage.uy2;
import defpackage.wp3;
import defpackage.zs3;
import ir.mservices.mybook.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class EditText extends android.widget.EditText implements e93, bz2, nm3, te3, e8, t93, nl3, ri1, gg3, j12, zs3, ig {
    public static int[] o0 = {43, 46, 44, 45};
    public static int[] p0 = {33, 39};
    public static int[] q0 = {53, 55, 57, 56, 54};
    public static int[] r0 = {51, 52, 12, 13, 7};
    public static int[] s0 = {47, 48};
    public static int[] t0 = {23, 22, 21, 20, 19, 18, 17, 16, 15, 14};
    public static int[] u0 = {37, 36};
    public static int[] v0 = {25, 27, 26, 28};
    public static int[] w0 = {11, 9, 8, 10};
    public static final int[] x0 = {R.attr.carbon_state_invalid};
    public Path A;
    public uy2 B;
    public float C;
    public float D;
    public h93 E;
    public a12 F;
    public ColorStateList G;
    public ColorStateList H;
    public Rect I;
    public final RectF J;
    public se3 K;
    public Animator L;
    public Animator M;
    public ColorStateList N;
    public PorterDuff.Mode O;
    public ColorStateList P;
    public PorterDuff.Mode Q;
    public boolean R;
    public ValueAnimator.AnimatorUpdateListener S;
    public ValueAnimator.AnimatorUpdateListener T;
    public ValueAnimator.AnimatorUpdateListener U;
    public ColorStateList V;
    public float W;
    public Object a;
    public Paint a0;
    public boolean b;
    public int b0;
    public int c;
    public int c0;
    public int d;
    public hg d0;
    public TextPaint e;
    public float e0;
    public int f;
    public float f0;
    public Pattern g;
    public float g0;
    public int h;
    public float[] h0;
    public boolean i;
    public RectF i0;
    public boolean j;
    public RectF j0;
    public CharSequence k;
    public float k0;
    public CharSequence l;
    public float l0;
    public StaticLayout m;
    public int m0;
    public StaticLayout n;
    public List<gc2> n0;
    public int o;
    public int p;
    public int q;
    public int r;
    public List<ic2> s;
    public boolean y;
    public Rect z;

    public class a extends nb3 {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            EditText editText = EditText.this;
            if (editText.j) {
                return;
            }
            editText.p();
        }
    }

    public class b extends Paint {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // android.graphics.Paint
        public final void setColor(int i) {
            if (EditText.this.getSelectionStart() == EditText.this.getSelectionEnd()) {
                super.setColor(this.a);
            } else {
                super.setColor(i);
            }
        }
    }

    public class c extends ResourcesCompat.FontCallback {
        public final /* synthetic */ AtomicBoolean a;
        public final /* synthetic */ WeakReference b;
        public final /* synthetic */ int c;

        public c(AtomicBoolean atomicBoolean, WeakReference weakReference, int i) {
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

    public class d extends ViewOutlineProvider {
        public d() {
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            if (hv.v(EditText.this.E)) {
                outline.setRect(0, 0, EditText.this.getWidth(), EditText.this.getHeight());
                return;
            }
            EditText editText = EditText.this;
            editText.F.setBounds(0, 0, editText.getWidth(), EditText.this.getHeight());
            EditText.this.F.getOutline(outline);
        }
    }

    public EditText(Context context, AttributeSet attributeSet) {
        super(hv.h(context, attributeSet, h61.q, android.R.attr.editTextStyle, 50), attributeSet);
        this.b = false;
        this.d = Integer.MAX_VALUE;
        int i = 3;
        this.e = new TextPaint(3);
        this.i = true;
        this.j = false;
        this.s = new ArrayList();
        this.y = false;
        this.z = new Rect();
        this.A = new Path();
        this.C = 0.0f;
        this.D = 0.0f;
        this.E = new h93();
        this.F = new a12(this.E);
        this.I = new Rect();
        this.J = new RectF();
        this.K = new se3(this);
        this.L = null;
        this.M = null;
        this.S = new cv(this, i);
        this.T = new ev(this, i);
        this.U = new dv(this, 4);
        this.b0 = Integer.MAX_VALUE;
        this.c0 = Integer.MAX_VALUE;
        this.d0 = hg.None;
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = 1.0f;
        this.l0 = 0.0f;
        this.m0 = -1;
        this.n0 = new ArrayList();
        i(attributeSet, android.R.attr.editTextStyle);
    }

    @Override // defpackage.zs3
    public final boolean a() {
        return this.i;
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
            this.F.setTintList(this.H);
            this.F.setAlpha(68);
            this.F.f(translationZ);
            float f = translationZ / 2.0f;
            this.F.setBounds(getLeft(), (int) (getTop() + f), getRight(), (int) (getBottom() + f));
            this.F.draw(canvas);
            if (iSaveLayer != 0) {
                canvas.translate(getLeft(), getTop());
                canvas.concat(matrix);
                this.e.setXfermode(hv.c);
            }
            if (z) {
                this.A.setFillType(Path.FillType.WINDING);
                canvas.drawPath(this.A, this.e);
            }
            if (iSaveLayer != 0) {
                canvas.restoreToCount(iSaveLayer);
                this.e.setXfermode(null);
                this.e.setAlpha(255);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ic2>] */
    @Override // defpackage.ri1
    public final void c(@NonNull ic2 ic2Var) {
        this.s.add(ic2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: carbon.widget.EditText.d():void");
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(@NonNull MotionEvent motionEvent) {
        if (this.B != null && motionEvent.getAction() == 0) {
            this.B.setHotspot(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public final void draw(@NonNull Canvas canvas) {
        boolean z = !hv.v(this.E);
        if (hv.b) {
            ColorStateList colorStateList = this.H;
            if (colorStateList != null) {
                super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), this.H.getDefaultColor()));
            }
            ColorStateList colorStateList2 = this.G;
            if (colorStateList2 != null) {
                super.setOutlineAmbientShadowColor(colorStateList2.getColorForState(getDrawableState(), this.G.getDefaultColor()));
            }
        }
        if (!isInEditMode()) {
            if (getWidth() <= 0 || getHeight() <= 0 || ((!z || hv.a) && this.E.a())) {
                e(canvas);
                return;
            }
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            e(canvas);
            this.e.setXfermode(hv.c);
            if (z) {
                this.A.setFillType(Path.FillType.INVERSE_WINDING);
                canvas.drawPath(this.A, this.e);
            }
            this.e.setXfermode(null);
            canvas.restoreToCount(iSaveLayer);
            this.e.setXfermode(null);
            return;
        }
        if (!z || getWidth() <= 0 || getHeight() <= 0) {
            e(canvas);
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        e(new Canvas(bitmapCreateBitmap));
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCreateBitmap2).drawPath(this.A, new Paint(-1));
        for (int i = 0; i < getWidth(); i++) {
            for (int i2 = 0; i2 < getHeight(); i2++) {
                bitmapCreateBitmap.setPixel(i, i2, Color.alpha(bitmapCreateBitmap2.getPixel(i, i2)) > 0 ? bitmapCreateBitmap.getPixel(i, i2) : 0);
            }
        }
        canvas.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, this.e);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        uy2 uy2Var = this.B;
        if (uy2Var != null && uy2Var.c() != 2) {
            this.B.setState(getDrawableState());
        }
        se3 se3Var = this.K;
        if (se3Var != null) {
            se3Var.c(getDrawableState());
        }
        ColorStateList textColors = getTextColors();
        if (textColors instanceof AnimatedColorStateList) {
            ((AnimatedColorStateList) textColors).c(getDrawableState());
        }
        ColorStateList colorStateList = this.N;
        if (colorStateList != null && (colorStateList instanceof AnimatedColorStateList)) {
            ((AnimatedColorStateList) colorStateList).c(getDrawableState());
        }
        ColorStateList colorStateList2 = this.P;
        if (colorStateList2 == null || !(colorStateList2 instanceof AnimatedColorStateList)) {
            return;
        }
        ((AnimatedColorStateList) colorStateList2).c(getDrawableState());
    }

    public final void e(@NonNull Canvas canvas) {
        super.draw(canvas);
        if (this.m != null) {
            canvas.translate((getPaddingLeft() - this.o) - this.p, 0.0f);
            this.m.draw(canvas);
            canvas.translate((-getPaddingLeft()) + this.o + this.p, 0.0f);
        }
        if (this.n != null) {
            canvas.translate(((getWidth() - getPaddingLeft()) - getPaddingRight()) + this.q + this.r, 0.0f);
            this.n.draw(canvas);
            canvas.translate(((getPaddingRight() + (getPaddingLeft() + (-getWidth()))) - this.q) - this.r, 0.0f);
        }
        if (isFocused() && isEnabled()) {
            this.e.setStrokeWidth(getResources().getDimension(R.dimen.carbon_1dip) * 2.0f);
        } else {
            this.e.setStrokeWidth(getResources().getDimension(R.dimen.carbon_1dip));
        }
        if (this.V != null) {
            this.a0.setStrokeWidth(this.W * 2.0f);
            this.a0.setColor(this.V.getColorForState(getDrawableState(), this.V.getDefaultColor()));
            this.A.setFillType(Path.FillType.WINDING);
            canvas.drawPath(this.A, this.a0);
        }
        uy2 uy2Var = this.B;
        if (uy2Var == null || uy2Var.c() != 1) {
            return;
        }
        this.B.draw(canvas);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<gc2>] */
    public final void f() {
        ?? r02 = this.n0;
        if (r02 == 0) {
            return;
        }
        Iterator it = r02.iterator();
        while (it.hasNext()) {
            ((gc2) it.next()).a();
        }
    }

    @Override // defpackage.nm3
    public final void g(int i, int i2, int i3, int i4) {
        this.I.set(i, i2, i3, i4);
    }

    @Override // defpackage.e8
    public Animator getAnimator() {
        return null;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        return (int) this.g0;
    }

    @NonNull
    public hg getAutoSizeText() {
        return this.d0;
    }

    @Override // defpackage.nl3
    public ColorStateList getBackgroundTint() {
        return this.P;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.Q;
    }

    public int getCursorColor() {
        return this.f;
    }

    @Override // android.view.View, defpackage.e93
    public float getElevation() {
        return this.C;
    }

    @Override // defpackage.e93
    public ColorStateList getElevationShadowColor() {
        return this.G;
    }

    @Override // android.view.View
    public final void getHitRect(@NonNull Rect rect) {
        Matrix matrix = getMatrix();
        if (matrix.isIdentity()) {
            rect.set(getLeft(), getTop(), getRight(), getBottom());
        } else {
            this.J.set(0.0f, 0.0f, getWidth(), getHeight());
            matrix.mapRect(this.J);
            rect.set(getLeft() + ((int) this.J.left), getTop() + ((int) this.J.top), getLeft() + ((int) this.J.right), getTop() + ((int) this.J.bottom));
        }
        int i = rect.left;
        Rect rect2 = this.I;
        rect.left = i - rect2.left;
        rect.top -= rect2.top;
        rect.right += rect2.right;
        rect.bottom += rect2.bottom;
    }

    public Animator getInAnimator() {
        return this.L;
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

    public int getMaxCharacters() {
        return this.d;
    }

    public float getMaxTextSize() {
        return this.f0;
    }

    public int getMaximumHeight() {
        return this.c0;
    }

    public int getMaximumWidth() {
        return this.b0;
    }

    public int getMinCharacters() {
        return this.c;
    }

    public float getMinTextSize() {
        return this.e0;
    }

    public Animator getOutAnimator() {
        return this.M;
    }

    @Override // android.view.View
    public int getOutlineAmbientShadowColor() {
        return this.G.getDefaultColor();
    }

    @Override // android.view.View
    public int getOutlineSpotShadowColor() {
        return this.H.getDefaultColor();
    }

    public String getPattern() {
        return this.g.pattern();
    }

    public CharSequence getPrefix() {
        return this.k;
    }

    @Override // defpackage.bz2
    public uy2 getRippleDrawable() {
        return this.B;
    }

    @Override // defpackage.t93
    public h93 getShapeModel() {
        return this.E;
    }

    @Override // defpackage.te3
    public se3 getStateAnimator() {
        return this.K;
    }

    public ColorStateList getStroke() {
        return this.V;
    }

    public float getStrokeWidth() {
        return this.W;
    }

    public CharSequence getSuffix() {
        return this.l;
    }

    public ColorStateList getTint() {
        return this.N;
    }

    public PorterDuff.Mode getTintMode() {
        return this.O;
    }

    public Rect getTouchMargin() {
        return this.I;
    }

    @Override // android.view.View, defpackage.e93
    public float getTranslationZ() {
        return this.D;
    }

    public final void h(TypedArray typedArray, int i, int i2) {
        WeakReference weakReference = new WeakReference(this);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        c cVar = new c(atomicBoolean, weakReference, i);
        try {
            Typeface font = ResourcesCompat.getFont(getContext(), typedArray.getResourceId(i2, 0), new TypedValue(), i, cVar);
            if (font != null) {
                atomicBoolean.set(true);
                setTypeface(font, i);
            }
        } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
        }
    }

    public final void i(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, h61.q, i, R.style.carbon_EditText);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        if (resourceId != -1) {
            l(resourceId, typedArrayObtainStyledAttributes.hasValue(2));
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(1, 0);
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & 2) != 0;
        for (int i3 = 0; i3 < typedArrayObtainStyledAttributes.getIndexCount(); i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (!isInEditMode() && index == 31) {
                setTypeface(wp3.a(getContext(), typedArrayObtainStyledAttributes.getString(index)));
            } else if (index == 30) {
                setTypeface(wp3.b(getContext(), typedArrayObtainStyledAttributes.getString(index), i2));
                z = false;
                z2 = false;
            } else if (index == 29) {
                h(typedArrayObtainStyledAttributes, i2, index);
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
        setCursorColor(typedArrayObtainStyledAttributes.getColor(24, 0));
        setPattern(typedArrayObtainStyledAttributes.getString(40));
        setMinCharacters(typedArrayObtainStyledAttributes.getInt(38, 0));
        setMaxCharacters(typedArrayObtainStyledAttributes.getInt(35, Integer.MAX_VALUE));
        setRequired(typedArrayObtainStyledAttributes.getBoolean(42, false));
        setPrefix(typedArrayObtainStyledAttributes.getString(41));
        setSuffix(typedArrayObtainStyledAttributes.getString(49));
        setMatchingView(typedArrayObtainStyledAttributes.getResourceId(34, 0));
        hv.m(this, typedArrayObtainStyledAttributes, 2);
        hv.r(this, typedArrayObtainStyledAttributes, o0);
        hv.n(this, typedArrayObtainStyledAttributes, v0);
        hv.t(this, typedArrayObtainStyledAttributes, r0);
        hv.i(this, typedArrayObtainStyledAttributes, p0);
        hv.u(this, typedArrayObtainStyledAttributes, q0);
        hv.q(this, typedArrayObtainStyledAttributes, u0);
        hv.o(this, typedArrayObtainStyledAttributes, 32);
        hv.s(this, typedArrayObtainStyledAttributes, s0);
        hv.k(this, typedArrayObtainStyledAttributes, t0);
        hv.j(this, typedArrayObtainStyledAttributes, w0);
        if (typedArrayObtainStyledAttributes.getResourceId(3, 0) == R.color.carbon_defaultColor) {
            float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.carbon_1dip);
            eq3 eq3Var = new eq3();
            eq3Var.b = dimensionPixelSize;
            eq3Var.c = (dimensionPixelSize / 2.0f) + (getPaddingBottom() - getResources().getDimensionPixelSize(R.dimen.carbon_paddingHalf));
            setBackgroundDrawable(eq3Var);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!isInEditMode()) {
            try {
                Field declaredField = android.widget.TextView.class.getDeclaredField("mEditor");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(this);
                this.a = obj;
                obj.getClass().getDeclaredField("mIgnoreActionUpEvent").setAccessible(true);
                Field declaredField2 = this.a.getClass().getDeclaredField("mSelectHandleLeft");
                Field declaredField3 = this.a.getClass().getDeclaredField("mSelectHandleRight");
                Field declaredField4 = this.a.getClass().getDeclaredField("mSelectHandleCenter");
                declaredField2.setAccessible(true);
                declaredField3.setAccessible(true);
                declaredField4.setAccessible(true);
                dt3 dt3Var = new dt3(getResources(), R.raw.carbon_selecthandle_left);
                dt3Var.setColorFilter(hv.g(getContext(), R.attr.colorAccent), PorterDuff.Mode.SRC_IN);
                declaredField2.set(this.a, dt3Var);
                dt3 dt3Var2 = new dt3(getResources(), R.raw.carbon_selecthandle_right);
                dt3Var2.setColorFilter(hv.g(getContext(), R.attr.colorAccent), PorterDuff.Mode.SRC_IN);
                declaredField3.set(this.a, dt3Var2);
                dt3 dt3Var3 = new dt3(getResources(), R.raw.carbon_selecthandle_middle);
                dt3Var3.setColorFilter(hv.g(getContext(), R.attr.colorAccent), PorterDuff.Mode.SRC_IN);
                declaredField4.set(this.a, dt3Var3);
            } catch (Exception unused) {
            }
        }
        addTextChangedListener(new a());
        setSelection(length());
    }

    @Override // android.view.View
    public final void invalidate(@NonNull Rect rect) {
        super.invalidate(rect);
        j();
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        super.invalidateDrawable(drawable);
        j();
    }

    public final void j() {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.B;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).invalidate();
        }
        if (this.C > 0.0f || !hv.v(this.E)) {
            ((View) getParent()).invalidate();
        }
    }

    public final void k(long j) {
        if (getParent() == null || !(getParent() instanceof View)) {
            return;
        }
        uy2 uy2Var = this.B;
        if (uy2Var != null && uy2Var.c() == 3) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
        if (this.C > 0.0f || !hv.v(this.E)) {
            ((View) getParent()).postInvalidateDelayed(j);
        }
    }

    public final void l(int i, boolean z) {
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
                    h(typedArrayObtainStyledAttributes, i2, index);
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
    public final void m() {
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
        ColorStateList colorStateList = this.P;
        if (colorStateList == null || (mode = this.Q) == null) {
            hv.w(background2, null);
        } else {
            hv.x(background2, colorStateList, mode);
        }
        if (background2.isStateful()) {
            background2.setState(getDrawableState());
        }
    }

    public final void n() {
        if (hv.a) {
            setClipToOutline(true);
            setOutlineProvider(new d());
        }
        this.z.set(0, 0, getWidth(), getHeight());
        this.F.e(this.z, this.A);
    }

    public final void o() {
        Drawable[] compoundDrawables = getCompoundDrawables();
        int i = 0;
        if (this.N == null || this.O == null) {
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
                hv.x(drawable2, this.N, this.O);
                if (drawable2.isStateful()) {
                    drawable2.setState(getDrawableState());
                }
            }
            i++;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        if (this.i) {
            return super.onCreateDrawableState(i);
        }
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        View.mergeDrawableStates(iArrOnCreateDrawableState, x0);
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z && this.y) {
            final PopupWindow popupWindow = new PopupWindow(getContext());
            popupWindow.setBackgroundDrawable(new ColorDrawable(2147418112));
            popupWindow.setTouchable(true);
            popupWindow.setAnimationStyle(0);
            View view = new View(getContext());
            view.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -1));
            popupWindow.setContentView(view);
            popupWindow.setTouchInterceptor(new View.OnTouchListener() { // from class: hp0
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    EditText editText = this.a;
                    PopupWindow popupWindow2 = popupWindow;
                    int[] iArr = EditText.o0;
                    editText.getClass();
                    popupWindow2.dismiss();
                    ViewGroup viewGroup = (ViewGroup) editText.getRootView();
                    viewGroup.isFocusable();
                    viewGroup.isFocusableInTouchMode();
                    int descendantFocusability = viewGroup.getDescendantFocusability();
                    viewGroup.setFocusable(true);
                    viewGroup.setFocusableInTouchMode(true);
                    viewGroup.setDescendantFocusability(393216);
                    viewGroup.requestFocus();
                    viewGroup.setDescendantFocusability(descendantFocusability);
                    viewGroup.dispatchTouchEvent(motionEvent);
                    return true;
                }
            });
            popupWindow.setWidth(getRootView().getWidth());
            popupWindow.setHeight(getRootView().getHeight());
            popupWindow.showAtLocation(getRootView(), 8388659, 0, 0);
        }
        if (z) {
            return;
        }
        p();
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        n();
        uy2 uy2Var = this.B;
        if (uy2Var != null) {
            uy2Var.setBounds(0, 0, getWidth(), getHeight());
        }
    }

    @Override // android.widget.TextView, android.view.View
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

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        d();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList, java.util.List<ic2>] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void p() {
        /*
            r7 = this;
            android.text.Editable r0 = r7.getText()
            java.lang.String r0 = r0.toString()
            boolean r1 = r7.b
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L17
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L15
            goto L17
        L15:
            r1 = 0
            goto L18
        L17:
            r1 = 1
        L18:
            int r4 = r7.c
            if (r4 <= 0) goto L24
            int r4 = r0.length()
            int r5 = r7.c
            if (r4 < r5) goto L33
        L24:
            int r4 = r7.d
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 >= r5) goto L35
            int r4 = r0.length()
            int r5 = r7.d
            if (r4 <= r5) goto L35
        L33:
            r4 = 1
            goto L36
        L35:
            r4 = 0
        L36:
            java.util.regex.Pattern r5 = r7.g
            if (r5 == 0) goto L43
            java.util.regex.Matcher r0 = r5.matcher(r0)
            boolean r0 = r0.matches()
            goto L44
        L43:
            r0 = 1
        L44:
            int r5 = r7.h
            if (r5 == 0) goto L70
            android.view.View r5 = r7.getRootView()
            int r6 = r7.h
            android.view.View r5 = r5.findViewById(r6)
            boolean r6 = r5 instanceof android.widget.TextView
            if (r6 == 0) goto L70
            android.widget.TextView r5 = (android.widget.TextView) r5
            java.lang.CharSequence r5 = r5.getText()
            java.lang.String r5 = r5.toString()
            android.text.Editable r6 = r7.getText()
            java.lang.String r6 = r6.toString()
            boolean r5 = r5.equals(r6)
            if (r5 != 0) goto L70
            r5 = 1
            goto L71
        L70:
            r5 = 0
        L71:
            if (r1 == 0) goto L7a
            if (r5 != 0) goto L7a
            if (r0 == 0) goto L7a
            if (r4 != 0) goto L7a
            r2 = 1
        L7a:
            r7.i = r2
            r7.refreshDrawableState()
            java.util.List<ic2> r0 = r7.s
            java.util.Iterator r0 = r0.iterator()
        L85:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L97
            java.lang.Object r1 = r0.next()
            ic2 r1 = (defpackage.ic2) r1
            boolean r2 = r7.i
            r1.a(r2)
            goto L85
        L97:
            r7.postInvalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: carbon.widget.EditText.p():void");
    }

    @Override // android.view.View
    public final void postInvalidateDelayed(long j) {
        super.postInvalidateDelayed(j);
        k(j);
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
        j();
        f();
    }

    @Override // defpackage.nl3
    public void setAnimateColorChangesEnabled(boolean z) {
        this.R = z;
        ColorStateList colorStateList = this.N;
        if (colorStateList != null && !(colorStateList instanceof AnimatedColorStateList)) {
            setTintList(AnimatedColorStateList.a(colorStateList, this.S));
        }
        ColorStateList colorStateList2 = this.P;
        if (colorStateList2 != null && !(colorStateList2 instanceof AnimatedColorStateList)) {
            setBackgroundTintList(AnimatedColorStateList.a(colorStateList2, this.T));
        }
        if (getTextColors() instanceof AnimatedColorStateList) {
            return;
        }
        setTextColor(AnimatedColorStateList.a(getTextColors(), this.U));
    }

    public void setAutoSizeStepGranularity(int i) {
        setAutoSizeStepGranularity(i);
    }

    @Override // defpackage.ig
    public void setAutoSizeText(@NonNull hg hgVar) {
        this.d0 = hgVar;
        d();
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
        uy2 uy2Var = this.B;
        if (uy2Var != null && uy2Var.c() == 2) {
            this.B.setCallback(null);
            this.B = null;
        }
        super.setBackgroundDrawable(drawable);
        m();
    }

    public void setBackgroundTint(int i) {
        setBackgroundTintList(ColorStateList.valueOf(i));
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.R && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.T);
        }
        this.P = colorStateList;
        m();
    }

    @Override // android.view.View, defpackage.nl3
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        this.Q = mode;
        m();
    }

    public void setClearFocusOnTouchOutside(boolean z) {
        this.y = z;
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(@Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable Drawable drawable3, @Nullable Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        o();
    }

    public void setCornerCut(float f) {
        this.E.b(new rc0(f));
        setShapeModel(this.E);
    }

    public void setCornerRadius(float f) {
        this.E.b(new mz2(f));
        setShapeModel(this.E);
    }

    public void setCursorColor(int i) {
        this.f = i;
        try {
            Field declaredField = android.widget.TextView.class.getDeclaredField("mHighlightPaint");
            declaredField.setAccessible(true);
            declaredField.set(this, new b(i));
            Field declaredField2 = android.widget.TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(this);
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            Drawable[] drawableArr = (Drawable[]) declaredField3.get(obj);
            Drawable drawable = getResources().getDrawable(R.drawable.carbon_textcursor);
            drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            drawableArr[0] = drawable;
            Drawable drawable2 = getResources().getDrawable(R.drawable.carbon_textcursor);
            drawable2.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            drawableArr[1] = drawable2;
        } catch (Exception e) {
            boolean z = hv.a;
            StackTraceElement stackTraceElement = e.getStackTrace()[0];
            StackTraceElement stackTraceElement2 = Thread.currentThread().getStackTrace()[3];
            String str = Build.MANUFACTURER;
            String str2 = Build.MODEL;
            stackTraceElement2.getClassName();
            stackTraceElement2.getMethodName();
            e.getMessage();
            stackTraceElement.getMethodName();
            stackTraceElement.getFileName();
            stackTraceElement.getLineNumber();
        }
    }

    @Override // android.view.View, defpackage.e93
    public void setElevation(float f) {
        if (hv.b) {
            super.setElevation(f);
            super.setTranslationZ(this.D);
        } else if (hv.a) {
            if (this.G == null || this.H == null) {
                super.setElevation(f);
                super.setTranslationZ(this.D);
            } else {
                super.setElevation(0.0f);
                super.setTranslationZ(0.0f);
            }
        } else if (f != this.C && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.C = f;
    }

    @Override // defpackage.e93
    public void setElevationShadowColor(ColorStateList colorStateList) {
        this.H = colorStateList;
        this.G = colorStateList;
        setElevation(this.C);
        setTranslationZ(this.D);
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
        Animator animator2 = this.L;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.L = animator;
        if (animator != null) {
            animator.setTarget(this);
        }
    }

    @Override // android.widget.TextView
    public final void setLineSpacing(float f, float f2) {
        super.setLineSpacing(f, f2);
        this.k0 = f2;
        this.l0 = f;
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        super.setLines(i);
        d();
    }

    public void setMatchingView(int i) {
        this.h = i;
    }

    public void setMaxCharacters(int i) {
        this.d = i;
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        super.setMaxLines(i);
        this.m0 = i;
        d();
    }

    @Override // defpackage.ig
    public void setMaxTextSize(float f) {
        this.f0 = f;
        this.h0 = null;
        d();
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

    public void setMinCharacters(int i) {
        this.c = i;
    }

    @Override // defpackage.ig
    public void setMinTextSize(float f) {
        this.e0 = f;
        this.h0 = null;
        d();
    }

    @Override // defpackage.e8
    public void setOutAnimator(Animator animator) {
        Animator animator2 = this.M;
        if (animator2 != null) {
            animator2.setTarget(null);
        }
        this.M = animator;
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

    public void setPattern(String str) {
        if (str == null) {
            this.g = null;
        } else {
            this.g = Pattern.compile(str);
        }
    }

    @Override // android.view.View
    public void setPivotX(float f) {
        super.setPivotX(f);
        j();
        f();
    }

    @Override // android.view.View
    public void setPivotY(float f) {
        super.setPivotY(f);
        j();
        f();
    }

    public void setPrefix(CharSequence charSequence) {
        this.k = charSequence;
        if (TextUtils.isEmpty(charSequence)) {
            this.m = null;
            return;
        }
        TextPaint textPaint = new TextPaint(getPaint());
        textPaint.setColor(getHintTextColors().getDefaultColor());
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        this.m = staticLayout;
        this.o = (int) staticLayout.getLineWidth(0);
        this.p = getResources().getDimensionPixelSize(R.dimen.carbon_paddingHalf);
        super.setPadding(getPaddingLeft() + this.o + this.p, getPaddingTop(), getPaddingRight() + this.q + this.r, getPaddingBottom());
    }

    public void setRequired(boolean z) {
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bz2
    public void setRippleDrawable(uy2 uy2Var) {
        uy2 uy2Var2 = this.B;
        if (uy2Var2 != null) {
            uy2Var2.setCallback(null);
            if (this.B.c() == 2) {
                super.setBackgroundDrawable(this.B.getBackground());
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
        this.B = uy2Var;
    }

    @Override // android.view.View
    public void setRotation(float f) {
        super.setRotation(f);
        j();
        f();
    }

    @Override // android.view.View
    public void setRotationX(float f) {
        super.setRotationX(f);
        j();
        f();
    }

    @Override // android.view.View
    public void setRotationY(float f) {
        super.setRotationY(f);
        j();
        f();
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        j();
        f();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        j();
        f();
    }

    @Override // defpackage.t93
    public void setShapeModel(h93 h93Var) {
        if (!hv.a) {
            postInvalidate();
        }
        this.E = h93Var;
        if (getWidth() <= 0 || getHeight() <= 0) {
            return;
        }
        n();
    }

    @Override // android.widget.TextView
    public final void setSingleLine() {
        super.setSingleLine();
        d();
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

    public void setSuffix(CharSequence charSequence) {
        this.l = charSequence;
        if (TextUtils.isEmpty(charSequence)) {
            this.n = null;
            return;
        }
        int paddingLeft = (getPaddingLeft() - this.o) - this.p;
        int paddingRight = (getPaddingRight() - this.q) - this.r;
        TextPaint textPaint = new TextPaint(getPaint());
        textPaint.setColor(getHintTextColors().getDefaultColor());
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, Integer.MAX_VALUE, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        this.n = staticLayout;
        this.q = (int) staticLayout.getLineWidth(0);
        this.r = getResources().getDimensionPixelSize(R.dimen.carbon_paddingHalf);
        super.setPadding(paddingLeft + this.o + this.p, getPaddingTop(), paddingRight + this.q + this.r, getPaddingBottom());
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.j = true;
        super.setText(charSequence, bufferType);
        this.j = false;
        d();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(@NonNull Context context, int i) {
        super.setTextAppearance(context, i);
        l(i, false);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        if (this.R && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.U);
        }
        super.setTextColor(colorStateList);
    }

    @Override // android.widget.TextView
    public void setTextSize(float f) {
        super.setTextSize(f);
        d();
    }

    public void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // defpackage.nl3
    public void setTintList(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = null;
        } else if (this.R && !(colorStateList instanceof AnimatedColorStateList)) {
            colorStateList = AnimatedColorStateList.a(colorStateList, this.S);
        }
        this.N = colorStateList;
        o();
    }

    @Override // defpackage.nl3
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        this.O = mode;
        o();
    }

    public void setTouchMarginBottom(int i) {
        this.I.bottom = i;
    }

    public void setTouchMarginLeft(int i) {
        this.I.left = i;
    }

    public void setTouchMarginRight(int i) {
        this.I.right = i;
    }

    public void setTouchMarginTop(int i) {
        this.I.top = i;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        j();
        f();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        j();
        f();
    }

    @Override // android.view.View, defpackage.e93
    public void setTranslationZ(float f) {
        float f2 = this.D;
        if (f == f2) {
            return;
        }
        if (hv.b) {
            super.setTranslationZ(f);
        } else if (hv.a) {
            if (this.G == null || this.H == null) {
                super.setTranslationZ(f);
            } else {
                super.setTranslationZ(0.0f);
            }
        } else if (f != f2 && getParent() != null) {
            ((View) getParent()).postInvalidate();
        }
        this.D = f;
    }

    public void setValid(boolean z) {
        if (this.i == z) {
            return;
        }
        this.i = z;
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
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        return super.verifyDrawable(drawable) || this.B == drawable;
    }

    @Override // defpackage.ig
    public void setAutoSizeStepGranularity(float f) {
        this.g0 = f;
        this.h0 = null;
        d();
    }

    @Override // defpackage.e93
    public void setOutlineAmbientShadowColor(ColorStateList colorStateList) {
        this.G = colorStateList;
        if (hv.b) {
            super.setOutlineAmbientShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.C);
            setTranslationZ(this.D);
        }
    }

    @Override // defpackage.e93
    public void setOutlineSpotShadowColor(ColorStateList colorStateList) {
        this.H = colorStateList;
        if (hv.b) {
            super.setOutlineSpotShadowColor(colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor()));
        } else {
            setElevation(this.C);
            setTranslationZ(this.D);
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

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
        if (!z) {
            super.setMaxLines(-1);
        }
        d();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(getContext(), i);
        l(i, false);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        d();
    }

    public void setElevationShadowColor(int i) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        this.H = colorStateListValueOf;
        this.G = colorStateListValueOf;
        setElevation(this.C);
        setTranslationZ(this.D);
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        j();
    }

    public void setStroke(int i) {
        setStroke(ColorStateList.valueOf(i));
    }

    public EditText(Context context, AttributeSet attributeSet, int i) {
        super(hv.h(context, attributeSet, h61.q, i, 50), attributeSet, i);
        this.b = false;
        this.d = Integer.MAX_VALUE;
        this.e = new TextPaint(3);
        this.i = true;
        this.j = false;
        this.s = new ArrayList();
        this.y = false;
        this.z = new Rect();
        this.A = new Path();
        this.C = 0.0f;
        this.D = 0.0f;
        this.E = new h93();
        this.F = new a12(this.E);
        this.I = new Rect();
        this.J = new RectF();
        this.K = new se3(this);
        this.L = null;
        this.M = null;
        this.S = new fv(this, 3);
        this.T = new gv(this, 2);
        this.U = new qs(this, 1);
        this.b0 = Integer.MAX_VALUE;
        this.c0 = Integer.MAX_VALUE;
        this.d0 = hg.None;
        this.i0 = new RectF();
        this.j0 = new RectF();
        this.k0 = 1.0f;
        this.l0 = 0.0f;
        this.m0 = -1;
        this.n0 = new ArrayList();
        i(attributeSet, i);
    }
}
