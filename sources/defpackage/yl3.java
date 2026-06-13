package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.motion.widget.Key;
import ir.mservices.mybook.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yl3 {
    public static boolean a = false;

    public static final class a {
        public CharSequence a;
        public Rect b;
        public b c;
        public long e;
        public boolean g;
        public int n;
        public boolean o;
        public Typeface q;
        public int d = 0;
        public float f = 0.0f;
        public int h = -1;
        public int i = -1;
        public int j = 15;
        public int k = R.style.ToolTipLayoutDefaultStyle;
        public int l = R.attr.ttlm_defaultStyle;
        public long m = 200;
        public boolean p = true;

        public final void a() {
            if (this.o) {
                throw new IllegalStateException("Builder cannot be modified");
            }
        }
    }

    public enum b {
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        CENTER
    }

    public interface c {
        boolean isShown();
    }

    @SuppressLint({"ViewConstructor"})
    public static class d extends ViewGroup implements c {
        public static final List<b> W = new ArrayList(Arrays.asList(b.BOTTOM, b.TOP));
        public b A;
        public Animator B;
        public boolean C;
        public boolean D;
        public final a E;
        public b F;
        public boolean G;
        public boolean H;
        public c I;
        public int J;
        public int K;
        public CharSequence L;
        public Rect M;
        public View N;
        public dm3 O;
        public final ViewTreeObserverOnPreDrawListenerC0205d P;
        public TextView Q;
        public Typeface R;
        public float S;
        public int T;
        public boolean U;
        public final e V;
        public final List<b> a;
        public final int b;
        public final int c;
        public final Rect d;
        public final long e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final boolean j;
        public final boolean k;
        public final long l;
        public final gm3 m;
        public final Rect n;
        public final int o;
        public final int[] p;
        public final Handler q;
        public final Rect r;
        public final Point s;
        public final Rect y;
        public final float z;

        public class a implements View.OnAttachStateChangeListener {
            public a() {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            @TargetApi(17)
            public final void onViewDetachedFromWindow(View view) {
                Activity activity;
                d dVar = d.this;
                int i = dVar.c;
                dVar.i(view);
                d dVar2 = d.this;
                if (dVar2.D && (activity = (Activity) dVar2.getContext()) != null) {
                    if (activity.isFinishing()) {
                        int i2 = d.this.c;
                    } else if (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed()) {
                        d.this.e(true);
                    }
                }
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                d.this.e(false);
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                d.this.H = true;
            }
        }

        /* JADX INFO: renamed from: yl3$d$d, reason: collision with other inner class name */
        public class ViewTreeObserverOnPreDrawListenerC0205d implements ViewTreeObserver.OnPreDrawListener {
            public ViewTreeObserverOnPreDrawListenerC0205d() {
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            @TargetApi(11)
            public final boolean onPreDraw() {
                d dVar = d.this;
                if (!dVar.D) {
                    dVar.h(null);
                }
                return true;
            }
        }

        public class e implements ViewTreeObserver.OnGlobalLayoutListener {
            public e() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                d dVar = d.this;
                if (dVar.D) {
                    dVar.getClass();
                } else {
                    dVar.g(null);
                }
            }
        }

        public d(Context context, a aVar) {
            super(context);
            this.a = new ArrayList(W);
            this.n = new Rect();
            this.p = new int[2];
            this.q = new Handler();
            this.r = new Rect();
            this.s = new Point();
            this.y = new Rect();
            this.E = new a();
            this.F = new b();
            this.I = new c();
            this.P = new ViewTreeObserverOnPreDrawListenerC0205d();
            this.S = 0.0f;
            this.V = new e();
            Typeface typeface = null;
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, g61.d, aVar.l, aVar.k);
            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 30);
            this.b = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            this.z = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(7, R.style.ToolTipOverlayDefaultStyle);
            String string = typedArrayObtainStyledAttributes.getString(6);
            typedArrayObtainStyledAttributes.recycle();
            this.c = 101;
            this.L = aVar.a;
            this.S = aVar.f;
            this.A = aVar.c;
            this.g = R.layout.textview_scrollable;
            this.h = aVar.h;
            this.i = aVar.i;
            this.J = aVar.j;
            this.f = aVar.d;
            this.e = aVar.e;
            this.j = aVar.g;
            this.o = aVar.n;
            this.k = true;
            this.l = aVar.m;
            this.T = (int) (context.getResources().getDisplayMetrics().density * 10.0f);
            Typeface typeface2 = aVar.q;
            if (typeface2 != null) {
                this.R = typeface2;
            } else if (!TextUtils.isEmpty(string)) {
                Hashtable<String, Typeface> hashtable = xp3.a;
                synchronized (hashtable) {
                    if (hashtable.containsKey(string)) {
                        typeface = hashtable.get(string);
                    } else {
                        try {
                            hashtable.put(string, Typeface.createFromAsset(context.getAssets(), string));
                            typeface = hashtable.get(string);
                        } catch (Exception e2) {
                            e2.getMessage();
                        }
                    }
                }
                this.R = typeface;
            }
            setClipChildren(false);
            setClipToPadding(false);
            this.d = new Rect();
            Rect rect = aVar.b;
            if (rect != null) {
                this.M = rect;
            }
            if (aVar.p) {
                dm3 dm3Var = new dm3(getContext(), resourceId);
                this.O = dm3Var;
                dm3Var.setAdjustViewBounds(true);
                this.O.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            this.m = new gm3(context, aVar);
            setVisibility(4);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public final void a() {
            boolean z = this.k;
            this.a.clear();
            this.a.addAll(W);
            this.a.remove(this.A);
            this.a.add(0, this.A);
            b(this.a, z);
        }

        /* JADX WARN: Removed duplicated region for block: B:107:0x0249  */
        /* JADX WARN: Removed duplicated region for block: B:129:0x02ba  */
        /* JADX WARN: Removed duplicated region for block: B:136:0x02cc  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x030c  */
        /* JADX WARN: Removed duplicated region for block: B:178:0x03b6  */
        /* JADX WARN: Removed duplicated region for block: B:187:0x03e6  */
        /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00d7  */
        /* JADX WARN: Removed duplicated region for block: B:61:0x0154  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x01ce  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void b(java.util.List<yl3.b> r17, boolean r18) {
            /*
                Method dump skipped, instruction units count: 1011
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: yl3.d.b(java.util.List, boolean):void");
        }

        public final void c() {
            d(this.l);
        }

        public final void d(long j) {
            boolean z = this.D;
            if (z && z && this.C) {
                Animator animator = this.B;
                if (animator != null) {
                    animator.cancel();
                }
                this.C = false;
                if (j <= 0) {
                    setVisibility(4);
                    f();
                    return;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, Key.ALPHA, getAlpha(), 0.0f);
                this.B = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(j);
                this.B.addListener(new zl3(this));
                this.B.start();
            }
        }

        public final void e(boolean z) {
            if (this.D) {
                d(z ? 0L : this.l);
                yl3.a = true;
            }
        }

        public final void f() {
            if (this.D) {
                ViewParent parent = getParent();
                this.q.removeCallbacks(this.F);
                this.q.removeCallbacks(this.I);
                if (parent != null) {
                    ((ViewGroup) parent).removeView(this);
                    Animator animator = this.B;
                    if (animator == null || !animator.isStarted()) {
                        return;
                    }
                    this.B.cancel();
                }
            }
        }

        public final void g(@Nullable View view) {
            if (view == null || !view.getViewTreeObserver().isAlive()) {
                return;
            }
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }

        public final void h(@Nullable View view) {
            if (view == null || !view.getViewTreeObserver().isAlive()) {
                return;
            }
            view.getViewTreeObserver().removeOnPreDrawListener(this.P);
        }

        public final void i(View view) {
            g(view);
            h(view);
            if (view != null) {
                view.removeOnAttachStateChangeListener(this.E);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onAttachedToWindow() {
            super.onAttachedToWindow();
            this.D = true;
            Display defaultDisplay = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
            int i = Build.VERSION.SDK_INT;
            defaultDisplay.getRectSize(this.r);
            Rect rect = this.r;
            rect.left = qk2.c(32.0f, getContext()) + rect.left;
            this.r.right -= qk2.c(32.0f, getContext());
            int i2 = this.o;
            if (i2 > 0) {
                this.r.bottom -= i2;
            }
            if (this.D && !this.G) {
                this.G = true;
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
                View viewInflate = LayoutInflater.from(getContext()).inflate(this.g, (ViewGroup) this, false);
                this.N = viewInflate;
                viewInflate.setLayoutParams(layoutParams);
                TextView textView = (TextView) this.N.findViewById(R.id.text1);
                this.Q = textView;
                textView.setText(this.L);
                int i3 = this.h;
                if (i3 > -1) {
                    this.Q.setMaxWidth(i3);
                }
                int i4 = this.i;
                if (i4 > -1) {
                    this.Q.setMaxHeight(i4);
                    this.Q.setMovementMethod(new ScrollingMovementMethod());
                }
                if (this.b != 0) {
                    this.Q.setTextAppearance(getContext(), this.b);
                }
                Typeface typeface = this.R;
                if (typeface != null) {
                    this.Q.setTypeface(typeface);
                }
                float f = this.S;
                if (f != 0.0f) {
                    this.Q.setTextSize(f);
                }
                gm3 gm3Var = this.m;
                if (gm3Var != null) {
                    this.Q.setBackgroundDrawable(gm3Var);
                    if (this.j) {
                        TextView textView2 = this.Q;
                        int i5 = this.K;
                        textView2.setPadding(i5, i5, i5, i5);
                    } else {
                        TextView textView3 = this.Q;
                        int i6 = this.K;
                        int i7 = (this.J / 2) + i6;
                        textView3.setPadding(i6, i7, i6, i7);
                    }
                }
                addView(this.N);
                dm3 dm3Var = this.O;
                if (dm3Var != null) {
                    addView(dm3Var);
                }
                float f2 = this.z;
                if (f2 > 0.0f && i >= 21) {
                    this.Q.setElevation(f2);
                    this.Q.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                }
            }
            if (this.D) {
                long j = this.l;
                if (this.C) {
                    return;
                }
                Animator animator = this.B;
                if (animator != null) {
                    animator.cancel();
                }
                this.C = true;
                if (j > 0) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, Key.ALPHA, 0.0f, 1.0f);
                    this.B = objectAnimatorOfFloat;
                    objectAnimatorOfFloat.setDuration(j);
                    this.B.addListener(new am3(this));
                    this.B.start();
                } else {
                    setVisibility(0);
                    if (!this.H) {
                        this.H = true;
                    }
                }
                if (this.e > 0) {
                    this.q.removeCallbacks(this.F);
                    this.q.postDelayed(this.F, this.e);
                }
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onDetachedFromWindow() {
            this.D = false;
            super.onDetachedFromWindow();
        }

        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            if (this.D) {
                super.onDraw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
            View view = this.N;
            if (view != null) {
                view.layout(view.getLeft(), this.N.getTop(), this.N.getMeasuredWidth(), this.N.getMeasuredHeight());
            }
            dm3 dm3Var = this.O;
            if (dm3Var != null) {
                dm3Var.layout(dm3Var.getLeft(), this.O.getTop(), this.O.getMeasuredWidth(), this.O.getMeasuredHeight());
            }
            if (z) {
                a();
            }
        }

        @Override // android.view.View
        public final void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            int i3 = 0;
            int i4 = mode != 0 ? size : 0;
            int i5 = mode2 != 0 ? size2 : 0;
            View view = this.N;
            if (view == null) {
                i3 = i4;
            } else if (view.getVisibility() != 8) {
                this.N.measure(View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE));
                i3 = i4;
            } else {
                i5 = 0;
            }
            dm3 dm3Var = this.O;
            if (dm3Var != null && dm3Var.getVisibility() != 8) {
                this.O.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
            }
            setMeasuredDimension(i3, i5);
        }

        @Override // android.view.View
        public final boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
            if (!this.D || !this.C || !isShown() || this.f == 0) {
                return false;
            }
            int actionMasked = motionEvent.getActionMasked();
            if (!this.H || actionMasked != 0) {
                return false;
            }
            Rect rect = new Rect();
            this.N.getGlobalVisibleRect(rect);
            boolean zContains = rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
            dm3 dm3Var = this.O;
            if (dm3Var != null) {
                dm3Var.getGlobalVisibleRect(rect);
                zContains |= rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
            }
            if (zContains) {
                int i = this.f;
                if (!((i & 2) == 2)) {
                    return (i & 8) == 8;
                }
                e(false);
                return false;
            }
            int i2 = this.f;
            if (!((i2 & 4) == 4)) {
                return (i2 & 16) == 16;
            }
            e(false);
            return false;
        }

        @Override // android.view.View
        public final void onVisibilityChanged(@NonNull View view, int i) {
            super.onVisibilityChanged(view, i);
        }
    }

    public static boolean a() {
        if (!a) {
            return false;
        }
        a = false;
        return true;
    }
}
