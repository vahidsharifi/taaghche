package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.text.DynamicLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ViewCompat;
import defpackage.jz0;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public final class kj3 extends View {
    public final Paint A;
    public final Paint B;
    public final Paint C;
    public CharSequence D;

    @Nullable
    public StaticLayout E;

    @Nullable
    public CharSequence F;

    @Nullable
    public StaticLayout G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;

    @Nullable
    public SpannableStringBuilder N;

    @Nullable
    public DynamicLayout O;

    @Nullable
    public TextPaint P;

    @Nullable
    public Paint Q;
    public Rect R;
    public Rect S;
    public Path T;
    public float U;
    public int V;
    public int[] W;
    public boolean a;
    public int a0;
    public boolean b;
    public float b0;
    public boolean c;
    public int c0;
    public final int d;
    public float d0;
    public final int e;
    public int e0;
    public final int f;
    public int f0;
    public final int g;
    public int g0;
    public final int h;
    public float h0;
    public final int i;
    public float i0;
    public final int j;
    public int j0;
    public final int k;
    public int k0;
    public final int l;
    public Bitmap l0;
    public final int m;
    public l m0;
    public final int n;

    @Nullable
    public lj3 n0;

    @Nullable
    public final ViewGroup o;
    public final c o0;
    public final ViewManager p;
    public final ValueAnimator p0;
    public final jj3 q;
    public final ValueAnimator q0;
    public final Rect r;
    public final ValueAnimator r0;
    public final TextPaint s;
    public final ValueAnimator s0;
    public ValueAnimator[] t0;
    public final k u0;
    public final TextPaint y;
    public final Paint z;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            kj3 kj3Var = kj3.this;
            if (kj3Var.m0 == null || kj3Var.W == null || !kj3Var.c) {
                return;
            }
            int iCenterX = kj3Var.r.centerX();
            int iCenterY = kj3.this.r.centerY();
            kj3 kj3Var2 = kj3.this;
            double dC = kj3Var.c(iCenterX, iCenterY, (int) kj3Var2.h0, (int) kj3Var2.i0);
            kj3 kj3Var3 = kj3.this;
            boolean z = dC <= ((double) kj3Var3.d0);
            int[] iArr = kj3Var3.W;
            double dC2 = kj3Var3.c(iArr[0], iArr[1], (int) kj3Var3.h0, (int) kj3Var3.i0);
            kj3 kj3Var4 = kj3.this;
            boolean z2 = dC2 <= ((double) kj3Var4.U);
            if (z) {
                kj3Var4.c = false;
                kj3Var4.m0.c(kj3Var4);
            } else if (z2) {
                kj3Var4.m0.a(kj3Var4);
            } else if (kj3Var4.L) {
                kj3Var4.c = false;
                kj3Var4.m0.b(kj3Var4);
            }
        }
    }

    public class b implements View.OnLongClickListener {
        public b() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            kj3 kj3Var = kj3.this;
            if (kj3Var.m0 == null || !kj3Var.r.contains((int) kj3Var.h0, (int) kj3Var.i0)) {
                return false;
            }
            kj3 kj3Var2 = kj3.this;
            kj3Var2.m0.c(kj3Var2);
            return true;
        }
    }

    public class c implements jz0.d {
        public c() {
        }

        @Override // jz0.d
        public final void a(float f) {
            kj3 kj3Var = kj3.this;
            float f2 = kj3Var.V * f;
            boolean z = f2 > kj3Var.U;
            if (!z) {
                kj3Var.a();
            }
            kj3 kj3Var2 = kj3.this;
            float f3 = kj3Var2.q.c * 255.0f;
            kj3Var2.U = f2;
            float f4 = 1.5f * f;
            kj3Var2.a0 = (int) Math.min(f3, f4 * f3);
            kj3.this.T.reset();
            kj3 kj3Var3 = kj3.this;
            Path path = kj3Var3.T;
            int[] iArr = kj3Var3.W;
            path.addCircle(iArr[0], iArr[1], kj3Var3.U, Path.Direction.CW);
            kj3.this.e0 = (int) Math.min(255.0f, f4 * 255.0f);
            if (z) {
                kj3.this.d0 = Math.min(1.0f, f4) * r0.e;
            } else {
                kj3 kj3Var4 = kj3.this;
                kj3Var4.d0 = kj3Var4.e * f;
                kj3Var4.b0 *= f;
            }
            kj3 kj3Var5 = kj3.this;
            kj3Var5.getClass();
            kj3Var5.f0 = (int) ((f < 0.7f ? 0.0f : (f - 0.7f) / 0.3f) * 255.0f);
            if (z) {
                kj3.this.a();
            }
            kj3 kj3Var6 = kj3.this;
            kj3Var6.d(kj3Var6.R);
        }
    }

    public class d implements jz0.c {
        public d() {
        }

        @Override // jz0.c
        public final void a() {
            kj3.this.q0.start();
            kj3.this.c = true;
        }
    }

    public class e implements jz0.d {
        public e() {
        }

        @Override // jz0.d
        public final void a(float f) {
            kj3.this.o0.a(f);
        }
    }

    public class f implements jz0.d {
        public f() {
        }

        @Override // jz0.d
        public final void a(float f) {
            kj3.this.getClass();
            float f2 = f < 0.5f ? 0.0f : (f - 0.5f) / 0.5f;
            kj3 kj3Var = kj3.this;
            int i = kj3Var.e;
            kj3Var.b0 = (f2 + 1.0f) * i;
            kj3Var.c0 = (int) ((1.0f - f2) * 255.0f);
            float f3 = i;
            kj3Var.getClass();
            float f4 = f < 0.5f ? f / 0.5f : (1.0f - f) / 0.5f;
            kj3 kj3Var2 = kj3.this;
            kj3Var.d0 = (f4 * kj3Var2.f) + f3;
            float f5 = kj3Var2.U;
            int i2 = kj3Var2.V;
            if (f5 != i2) {
                kj3Var2.U = i2;
            }
            kj3Var2.a();
            kj3 kj3Var3 = kj3.this;
            kj3Var3.d(kj3Var3.R);
        }
    }

    public class g implements jz0.c {
        public g() {
        }

        @Override // jz0.c
        public final void a() {
            kj3 kj3Var = kj3.this;
            kj3Var.f();
            ViewManager viewManager = kj3Var.p;
            if (viewManager != null) {
                try {
                    viewManager.removeView(kj3Var);
                } catch (Exception unused) {
                }
            }
        }
    }

    public class h implements jz0.d {
        public h() {
        }

        @Override // jz0.d
        public final void a(float f) {
            kj3.this.o0.a(f);
        }
    }

    public class i implements jz0.c {
        public i() {
        }

        @Override // jz0.c
        public final void a() {
            kj3 kj3Var = kj3.this;
            kj3Var.f();
            ViewManager viewManager = kj3Var.p;
            if (viewManager != null) {
                try {
                    viewManager.removeView(kj3Var);
                } catch (Exception unused) {
                }
            }
        }
    }

    public class j implements jz0.d {
        public j() {
        }

        @Override // jz0.d
        public final void a(float f) {
            float fMin = Math.min(1.0f, 2.0f * f);
            kj3 kj3Var = kj3.this;
            kj3Var.U = ((0.2f * fMin) + 1.0f) * kj3Var.V;
            float f2 = 1.0f - fMin;
            kj3Var.a0 = (int) (kj3Var.q.c * f2 * 255.0f);
            kj3Var.T.reset();
            kj3 kj3Var2 = kj3.this;
            Path path = kj3Var2.T;
            int[] iArr = kj3Var2.W;
            path.addCircle(iArr[0], iArr[1], kj3Var2.U, Path.Direction.CW);
            kj3 kj3Var3 = kj3.this;
            float f3 = 1.0f - f;
            int i = kj3Var3.e;
            kj3Var3.d0 = i * f3;
            kj3Var3.e0 = (int) (f3 * 255.0f);
            kj3Var3.b0 = (f + 1.0f) * i;
            kj3Var3.c0 = (int) (f3 * kj3Var3.c0);
            kj3Var3.f0 = (int) (f2 * 255.0f);
            kj3Var3.a();
            kj3 kj3Var4 = kj3.this;
            kj3Var4.d(kj3Var4.R);
        }
    }

    public class k implements ViewTreeObserver.OnGlobalLayoutListener {
        public final /* synthetic */ jj3 a;
        public final /* synthetic */ ViewGroup b;
        public final /* synthetic */ Context c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ boolean f;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = new int[2];
                k kVar = k.this;
                Rect rect = kj3.this.r;
                Rect rect2 = kVar.a.e;
                if (rect2 == null) {
                    throw new IllegalStateException("Requesting bounds that are not set! Make sure your target is ready");
                }
                rect.set(rect2);
                kj3.this.getLocationOnScreen(iArr);
                kj3.this.r.offset(-iArr[0], -iArr[1]);
                k kVar2 = k.this;
                if (kVar2.b != null) {
                    WindowManager windowManager = (WindowManager) kVar2.c.getSystemService("window");
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    windowManager.getDefaultDisplay().getMetrics(displayMetrics);
                    Rect rect3 = new Rect();
                    k.this.b.getWindowVisibleDisplayFrame(rect3);
                    int[] iArr2 = new int[2];
                    k.this.b.getLocationInWindow(iArr2);
                    k kVar3 = k.this;
                    if (kVar3.d) {
                        rect3.top = iArr2[1];
                    }
                    if (kVar3.e) {
                        rect3.bottom = kVar3.b.getHeight() + iArr2[1];
                    }
                    k kVar4 = k.this;
                    if (kVar4.f) {
                        kj3.this.j0 = Math.max(0, rect3.top);
                        kj3.this.k0 = Math.min(rect3.bottom, displayMetrics.heightPixels);
                    } else {
                        kj3 kj3Var = kj3.this;
                        kj3Var.j0 = rect3.top;
                        kj3Var.k0 = rect3.bottom;
                    }
                }
                kj3 kj3Var2 = kj3.this;
                BitmapDrawable bitmapDrawable = kj3Var2.q.f;
                if (!kj3Var2.J || bitmapDrawable == null) {
                    kj3Var2.l0 = null;
                } else if (kj3Var2.l0 == null) {
                    kj3Var2.l0 = Bitmap.createBitmap(bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(kj3Var2.l0);
                    bitmapDrawable.setColorFilter(new PorterDuffColorFilter(kj3Var2.z.getColor(), PorterDuff.Mode.SRC_ATOP));
                    bitmapDrawable.draw(canvas);
                    bitmapDrawable.setColorFilter(null);
                }
                kj3.this.requestFocus();
                kj3 kj3Var3 = kj3.this;
                kj3Var3.S = kj3Var3.getTextBounds();
                int[] outerCircleCenterPoint = kj3Var3.getOuterCircleCenterPoint();
                kj3Var3.W = outerCircleCenterPoint;
                int i = outerCircleCenterPoint[0];
                int i2 = outerCircleCenterPoint[1];
                Rect rect4 = kj3Var3.S;
                Rect rect5 = kj3Var3.r;
                int iCenterX = rect5.centerX();
                int iCenterY = rect5.centerY();
                Rect rect6 = new Rect(iCenterX, iCenterY, iCenterX, iCenterY);
                int i3 = -((int) (kj3Var3.e * 1.1f));
                rect6.inset(i3, i3);
                kj3Var3.V = Math.max(kj3Var3.e(i, i2, rect4), kj3Var3.e(i, i2, rect6)) + kj3Var3.k;
                kj3 kj3Var4 = kj3.this;
                if (kj3Var4.M) {
                    return;
                }
                kj3Var4.c = false;
                kj3Var4.p0.start();
                kj3Var4.M = true;
            }
        }

        public k(jj3 jj3Var, ViewGroup viewGroup, Context context, boolean z, boolean z2, boolean z3) {
            this.a = jj3Var;
            this.b = viewGroup;
            this.c = context;
            this.d = z;
            this.e = z2;
            this.f = z3;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            kj3 kj3Var = kj3.this;
            if (kj3Var.b) {
                return;
            }
            int iMin = Math.min(kj3Var.getWidth(), kj3Var.i) - (kj3Var.g * 2);
            if (iMin > 0) {
                kj3Var.E = new StaticLayout(kj3Var.D, kj3Var.s, iMin, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                if (kj3Var.F != null) {
                    kj3Var.G = new StaticLayout(kj3Var.F, kj3Var.y, iMin, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                } else {
                    kj3Var.G = null;
                }
            }
            jj3 jj3Var = this.a;
            a aVar = new a();
            ev3 ev3Var = (ev3) jj3Var;
            View view = ev3Var.t;
            qw3 qw3Var = new qw3(ev3Var, aVar, 1);
            if (((!ViewCompat.isLaidOut(view) || view.getWidth() <= 0 || view.getHeight() <= 0) ? 0 : 1) != 0) {
                qw3Var.run();
            } else {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                viewTreeObserver.addOnGlobalLayoutListener(new hv3(viewTreeObserver, view, qw3Var));
            }
        }
    }

    public static class l {
        public void a(kj3 kj3Var) {
            throw null;
        }

        public void b(kj3 kj3Var) {
            throw null;
        }

        public void c(kj3 kj3Var) {
            throw null;
        }
    }

    public kj3(Context context, ViewManager viewManager, @Nullable ViewGroup viewGroup, jj3 jj3Var, @Nullable l lVar) {
        boolean z;
        boolean z2;
        boolean z3;
        super(context);
        this.a = false;
        this.b = false;
        this.c = true;
        this.o0 = new c();
        jz0 jz0Var = new jz0(false);
        jz0Var.a.setDuration(250L);
        jz0Var.a.setStartDelay(250L);
        jz0Var.a.setInterpolator(new AccelerateDecelerateInterpolator());
        jz0Var.b(new e());
        jz0Var.b = new d();
        ValueAnimator valueAnimatorA = jz0Var.a();
        this.p0 = valueAnimatorA;
        jz0 jz0Var2 = new jz0(false);
        jz0Var2.a.setDuration(1000L);
        jz0Var2.a.setRepeatCount(-1);
        jz0Var2.a.setInterpolator(new AccelerateDecelerateInterpolator());
        jz0Var2.b(new f());
        ValueAnimator valueAnimatorA2 = jz0Var2.a();
        this.q0 = valueAnimatorA2;
        jz0 jz0Var3 = new jz0(true);
        jz0Var3.a.setDuration(250L);
        jz0Var3.a.setInterpolator(new AccelerateDecelerateInterpolator());
        jz0Var3.b(new h());
        jz0Var3.b = new g();
        ValueAnimator valueAnimatorA3 = jz0Var3.a();
        this.r0 = valueAnimatorA3;
        jz0 jz0Var4 = new jz0(false);
        jz0Var4.a.setDuration(250L);
        jz0Var4.a.setInterpolator(new AccelerateDecelerateInterpolator());
        jz0Var4.b(new j());
        jz0Var4.b = new i();
        ValueAnimator valueAnimatorA4 = jz0Var4.a();
        this.s0 = valueAnimatorA4;
        this.t0 = new ValueAnimator[]{valueAnimatorA, valueAnimatorA2, valueAnimatorA4, valueAnimatorA3};
        if (jj3Var == null) {
            throw new IllegalArgumentException("Target cannot be null");
        }
        this.q = jj3Var;
        this.p = viewManager;
        this.o = viewGroup;
        this.m0 = lVar;
        this.D = jj3Var.a;
        this.F = jj3Var.b;
        this.d = aq3.a(context, 20);
        this.k = aq3.a(context, 40);
        int iA = aq3.a(context, jj3Var.d);
        this.e = iA;
        this.g = aq3.a(context, 40);
        this.h = aq3.a(context, 8);
        this.i = aq3.a(context, 360);
        this.j = aq3.a(context, 20);
        this.l = aq3.a(context, 88);
        int iA2 = aq3.a(context, 8);
        this.m = iA2;
        int iA3 = aq3.a(context, 1);
        this.n = iA3;
        this.f = (int) (iA * 0.1f);
        this.T = new Path();
        this.r = new Rect();
        this.R = new Rect();
        TextPaint textPaint = new TextPaint();
        this.s = textPaint;
        textPaint.setTextSize(jj3Var.b(context, jj3Var.n));
        textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
        textPaint.setAntiAlias(true);
        TextPaint textPaint2 = new TextPaint();
        this.y = textPaint2;
        textPaint2.setTextSize(jj3Var.b(context, jj3Var.o));
        textPaint2.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
        textPaint2.setAntiAlias(true);
        textPaint2.setAlpha(137);
        Paint paint = new Paint();
        this.z = paint;
        paint.setAntiAlias(true);
        paint.setAlpha((int) (jj3Var.c * 255.0f));
        Paint paint2 = new Paint();
        this.A = paint2;
        paint2.setAntiAlias(true);
        paint2.setAlpha(50);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(iA3);
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        Paint paint3 = new Paint();
        this.B = paint3;
        paint3.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.C = paint4;
        paint4.setAntiAlias(true);
        boolean z4 = jj3Var.s;
        this.J = !z4 && jj3Var.r;
        boolean z5 = jj3Var.p;
        this.K = z5;
        this.L = jj3Var.q;
        if (z5 && Build.VERSION.SDK_INT >= 21 && !z4) {
            lj3 lj3Var = new lj3(this);
            this.n0 = lj3Var;
            setOutlineProvider(lj3Var);
            setElevation(iA2);
        }
        if (this.K && this.n0 == null && Build.VERSION.SDK_INT < 18) {
            setLayerType(1, null);
        } else {
            setLayerType(2, null);
        }
        Resources.Theme theme = context.getTheme();
        this.H = aq3.b(context, "isLightTheme") == 0;
        Integer numA = jj3Var.a(context, jj3Var.i);
        if (numA != null) {
            paint.setColor(numA.intValue());
        } else if (theme != null) {
            paint.setColor(aq3.b(context, "colorPrimary"));
        } else {
            paint.setColor(-1);
        }
        Integer numA2 = jj3Var.a(context, jj3Var.j);
        if (numA2 != null) {
            paint3.setColor(numA2.intValue());
        } else {
            paint3.setColor(this.H ? ViewCompat.MEASURED_STATE_MASK : -1);
        }
        if (jj3Var.s) {
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        }
        paint4.setColor(paint3.getColor());
        Integer numA3 = jj3Var.a(context, jj3Var.k);
        if (numA3 != null) {
            this.g0 = (numA3.intValue() & ViewCompat.MEASURED_SIZE_MASK) | (((int) ((r0 >>> 24) * 0.3f)) << 24);
        } else {
            this.g0 = -1;
        }
        Integer numA4 = jj3Var.a(context, jj3Var.l);
        if (numA4 != null) {
            textPaint.setColor(numA4.intValue());
        } else {
            textPaint.setColor(this.H ? ViewCompat.MEASURED_STATE_MASK : -1);
        }
        Integer numA5 = jj3Var.a(context, jj3Var.m);
        if (numA5 != null) {
            textPaint2.setColor(numA5.intValue());
        } else {
            textPaint2.setColor(textPaint.getColor());
        }
        Typeface typeface = jj3Var.g;
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
        Typeface typeface2 = jj3Var.h;
        if (typeface2 != null) {
            textPaint2.setTypeface(typeface2);
        }
        boolean z6 = Build.VERSION.SDK_INT >= 19;
        if (context instanceof Activity) {
            int i2 = ((Activity) context).getWindow().getAttributes().flags;
            z = z6 && (67108864 & i2) != 0;
            z2 = z6 && (134217728 & i2) != 0;
            z3 = (i2 & 512) != 0;
        } else {
            z = false;
            z2 = false;
            z3 = false;
        }
        k kVar = new k(jj3Var, viewGroup, context, z, z2, z3);
        this.u0 = kVar;
        getViewTreeObserver().addOnGlobalLayoutListener(kVar);
        setFocusableInTouchMode(true);
        setClickable(true);
        setOnClickListener(new a());
        setOnLongClickListener(new b());
    }

    public static kj3 g(Activity activity, jj3 jj3Var, l lVar) {
        if (activity == null) {
            throw new IllegalArgumentException("Activity is null");
        }
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        kj3 kj3Var = new kj3(activity, viewGroup, (ViewGroup) viewGroup.findViewById(R.id.content), jj3Var, lVar);
        viewGroup.addView(kj3Var, layoutParams);
        return kj3Var;
    }

    public static kj3 h(Dialog dialog, jj3 jj3Var, l lVar) {
        if (dialog == null) {
            throw new IllegalArgumentException("Dialog is null");
        }
        Context context = dialog.getContext();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.type = 2;
        layoutParams.format = 1;
        layoutParams.flags = 0;
        layoutParams.gravity = 8388659;
        layoutParams.x = 0;
        layoutParams.y = 0;
        layoutParams.width = -1;
        layoutParams.height = -1;
        kj3 kj3Var = new kj3(context, windowManager, null, jj3Var, lVar);
        windowManager.addView(kj3Var, layoutParams);
        return kj3Var;
    }

    public final void a() {
        if (this.W == null) {
            return;
        }
        this.R.left = (int) Math.max(0.0f, r0[0] - this.U);
        this.R.top = (int) Math.min(0.0f, this.W[1] - this.U);
        this.R.right = (int) Math.min(getWidth(), this.W[0] + this.U + this.k);
        this.R.bottom = (int) Math.min(getHeight(), this.W[1] + this.U + this.k);
    }

    public final void b(boolean z) {
        this.b = true;
        this.q0.cancel();
        this.p0.cancel();
        if (this.M && this.W != null) {
            if (z) {
                this.s0.start();
                return;
            } else {
                this.r0.start();
                return;
            }
        }
        f();
        ViewManager viewManager = this.p;
        if (viewManager != null) {
            try {
                viewManager.removeView(this);
            } catch (Exception unused) {
            }
        }
    }

    public final double c(int i2, int i3, int i4, int i5) {
        return Math.sqrt(Math.pow(i5 - i3, 2.0d) + Math.pow(i4 - i2, 2.0d));
    }

    public final void d(Rect rect) {
        invalidate(rect);
        if (this.n0 == null || Build.VERSION.SDK_INT < 21) {
            return;
        }
        invalidateOutline();
    }

    public final int e(int i2, int i3, Rect rect) {
        return (int) Math.max(c(i2, i3, rect.left, rect.top), Math.max(c(i2, i3, rect.right, rect.top), Math.max(c(i2, i3, rect.left, rect.bottom), c(i2, i3, rect.right, rect.bottom))));
    }

    public final void f() {
        if (this.a) {
            return;
        }
        this.b = false;
        this.a = true;
        for (ValueAnimator valueAnimator : this.t0) {
            valueAnimator.cancel();
            valueAnimator.removeAllUpdateListeners();
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.u0);
        this.M = false;
    }

    public int[] getOuterCircleCenterPoint() {
        int i2;
        int iCenterY = this.r.centerY();
        int i3 = this.k0;
        if (i3 <= 0 ? iCenterY < this.l || iCenterY > getHeight() - this.l : iCenterY < (i2 = this.l) || iCenterY > i3 - i2) {
            return new int[]{this.r.centerX(), this.r.centerY()};
        }
        int iMax = (Math.max(this.r.width(), this.r.height()) / 2) + this.d;
        int totalTextHeight = getTotalTextHeight();
        boolean z = ((this.r.centerY() - this.e) - this.d) - totalTextHeight > 0;
        int iMin = Math.min(this.S.left, this.r.left - iMax);
        int iMax2 = Math.max(this.S.right, this.r.right + iMax);
        StaticLayout staticLayout = this.E;
        int height = staticLayout == null ? 0 : staticLayout.getHeight();
        return new int[]{(iMin + iMax2) / 2, z ? (((this.r.centerY() - this.e) - this.d) - totalTextHeight) + height : this.r.centerY() + this.e + this.d + height};
    }

    public Rect getTextBounds() {
        int totalTextHeight = getTotalTextHeight();
        int totalTextWidth = getTotalTextWidth();
        int iCenterY = ((this.r.centerY() - this.e) - this.d) - totalTextHeight;
        if (iCenterY <= this.j0) {
            iCenterY = this.r.centerY() + this.e + this.d;
        }
        int iMax = Math.max(this.g, (this.r.centerX() - ((getWidth() / 2) - this.r.centerX() < 0 ? -this.j : this.j)) - totalTextWidth);
        return new Rect(iMax, iCenterY, Math.min(getWidth() - this.g, totalTextWidth + iMax), totalTextHeight + iCenterY);
    }

    public int getTotalTextHeight() {
        StaticLayout staticLayout = this.E;
        if (staticLayout == null) {
            return 0;
        }
        if (this.G == null) {
            return staticLayout.getHeight() + this.h;
        }
        return this.G.getHeight() + staticLayout.getHeight() + this.h;
    }

    public int getTotalTextWidth() {
        StaticLayout staticLayout = this.E;
        if (staticLayout == null) {
            return 0;
        }
        return this.G == null ? staticLayout.getWidth() : Math.max(staticLayout.getWidth(), this.G.getWidth());
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        StaticLayout staticLayout;
        if (this.a || this.W == null) {
            return;
        }
        int i2 = this.j0;
        if (i2 > 0 && this.k0 > 0) {
            canvas.clipRect(0, i2, getWidth(), this.k0);
        }
        int i3 = this.g0;
        if (i3 != -1) {
            canvas.drawColor(i3);
        }
        this.z.setAlpha(this.a0);
        if (this.K && this.n0 == null) {
            int iSave = canvas.save();
            canvas.clipPath(this.T, Region.Op.DIFFERENCE);
            float f2 = this.a0 * 0.2f;
            this.A.setStyle(Paint.Style.FILL_AND_STROKE);
            this.A.setAlpha((int) f2);
            int[] iArr = this.W;
            canvas.drawCircle(iArr[0], iArr[1] + this.m, this.U, this.A);
            this.A.setStyle(Paint.Style.STROKE);
            for (int i4 = 6; i4 > 0; i4--) {
                this.A.setAlpha((int) ((i4 / 7.0f) * f2));
                int[] iArr2 = this.W;
                canvas.drawCircle(iArr2[0], iArr2[1] + this.m, this.U + ((7 - i4) * this.n), this.A);
            }
            canvas.restoreToCount(iSave);
        }
        int[] iArr3 = this.W;
        canvas.drawCircle(iArr3[0], iArr3[1], this.U, this.z);
        this.B.setAlpha(this.e0);
        int i5 = this.c0;
        if (i5 > 0) {
            this.C.setAlpha(i5);
            canvas.drawCircle(this.r.centerX(), this.r.centerY(), this.b0, this.C);
        }
        canvas.drawCircle(this.r.centerX(), this.r.centerY(), this.d0, this.B);
        int iSave2 = canvas.save();
        Rect rect = this.S;
        canvas.translate(rect.left, rect.top);
        this.s.setAlpha(this.f0);
        StaticLayout staticLayout2 = this.E;
        if (staticLayout2 != null) {
            staticLayout2.draw(canvas);
        }
        if (this.G != null && (staticLayout = this.E) != null) {
            canvas.translate(0.0f, staticLayout.getHeight() + this.h);
            TextPaint textPaint = this.y;
            this.q.getClass();
            textPaint.setAlpha((int) (this.f0 * 0.54f));
            this.G.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        if (this.l0 != null) {
            canvas.translate(this.r.centerX() - (this.l0.getWidth() / 2), this.r.centerY() - (this.l0.getHeight() / 2));
            canvas.drawBitmap(this.l0, 0.0f, 0.0f, this.B);
        } else if (this.q.f != null) {
            canvas.translate(this.r.centerX() - (this.q.f.getBounds().width() / 2), this.r.centerY() - (this.q.f.getBounds().height() / 2));
            this.q.f.setAlpha(this.B.getAlpha());
            this.q.f.draw(canvas);
        }
        canvas.restoreToCount(iSave3);
        if (this.I) {
            if (this.Q == null) {
                Paint paint = new Paint();
                this.Q = paint;
                paint.setARGB(255, 255, 0, 0);
                this.Q.setStyle(Paint.Style.STROKE);
                this.Q.setStrokeWidth(aq3.a(getContext(), 1));
            }
            if (this.P == null) {
                TextPaint textPaint2 = new TextPaint();
                this.P = textPaint2;
                textPaint2.setColor(SupportMenu.CATEGORY_MASK);
                this.P.setTextSize((int) TypedValue.applyDimension(2, 16, getContext().getResources().getDisplayMetrics()));
            }
            this.Q.setStyle(Paint.Style.STROKE);
            canvas.drawRect(this.S, this.Q);
            canvas.drawRect(this.r, this.Q);
            int[] iArr4 = this.W;
            canvas.drawCircle(iArr4[0], iArr4[1], 10.0f, this.Q);
            int[] iArr5 = this.W;
            canvas.drawCircle(iArr5[0], iArr5[1], this.V - this.k, this.Q);
            canvas.drawCircle(this.r.centerX(), this.r.centerY(), this.e + this.d, this.Q);
            this.Q.setStyle(Paint.Style.FILL);
            String str = "Text bounds: " + this.S.toShortString() + "\nTarget bounds: " + this.r.toShortString() + "\nCenter: " + this.W[0] + " " + this.W[1] + "\nView size: " + getWidth() + " " + getHeight() + "\nTarget bounds: " + this.r.toShortString();
            SpannableStringBuilder spannableStringBuilder = this.N;
            if (spannableStringBuilder == null) {
                this.N = new SpannableStringBuilder(str);
            } else {
                spannableStringBuilder.clear();
                this.N.append((CharSequence) str);
            }
            if (this.O == null) {
                this.O = new DynamicLayout(str, this.P, getWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            }
            int iSave4 = canvas.save();
            this.Q.setARGB(220, 0, 0, 0);
            canvas.translate(0.0f, this.j0);
            canvas.drawRect(0.0f, 0.0f, this.O.getWidth(), this.O.getHeight(), this.Q);
            this.Q.setARGB(255, 255, 0, 0);
            this.O.draw(canvas);
            canvas.restoreToCount(iSave4);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (!(!this.a && this.M) || !this.L || i2 != 4) {
            return false;
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        if (!(!this.a && this.M) || !this.c || !this.L || i2 != 4 || !keyEvent.isTracking() || keyEvent.isCanceled()) {
            return false;
        }
        this.c = false;
        l lVar = this.m0;
        if (lVar != null) {
            lVar.b(this);
        } else {
            b(false);
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.h0 = motionEvent.getX();
        this.i0 = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    public void setDrawDebug(boolean z) {
        if (this.I != z) {
            this.I = z;
            postInvalidate();
        }
    }
}
