package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.constraintlayout.motion.widget.Key;

/* JADX INFO: loaded from: classes3.dex */
public abstract class yd3 extends Drawable implements ValueAnimator.AnimatorUpdateListener, Animatable, Drawable.Callback {
    public static final Property<yd3, Float> B;
    public static final Property<yd3, Float> C;
    public static final Property<yd3, Float> D;
    public static final Property<yd3, Float> E;
    public static final Property<yd3, Integer> F;
    public float d;
    public float e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public float l;
    public float m;
    public ValueAnimator n;
    public static final Rect s = new Rect();
    public static final Property<yd3, Integer> y = new c();
    public static final Property<yd3, Integer> z = new d();
    public static final Property<yd3, Integer> A = new e();
    public float a = 1.0f;
    public float b = 1.0f;
    public float c = 1.0f;
    public int o = 255;
    public Rect p = s;
    public Camera q = new Camera();
    public Matrix r = new Matrix();

    public class a extends iz0 {
        public a() {
            super("scale", 1);
        }

        @Override // defpackage.iz0
        public final void b(Object obj, float f) {
            ((yd3) obj).g(f);
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Float.valueOf(((yd3) obj).a);
        }
    }

    public class b extends iz0 {
        public b() {
            super(Key.ALPHA, 2);
        }

        @Override // defpackage.iz0
        public final void c(Object obj, int i) {
            ((yd3) obj).setAlpha(i);
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Integer.valueOf(((yd3) obj).o);
        }
    }

    public class c extends iz0 {
        public c() {
            super("rotateX", 2);
        }

        @Override // defpackage.iz0
        public final void c(Object obj, int i) {
            ((yd3) obj).g = i;
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Integer.valueOf(((yd3) obj).g);
        }
    }

    public class d extends iz0 {
        public d() {
            super("rotate", 2);
        }

        @Override // defpackage.iz0
        public final void c(Object obj, int i) {
            ((yd3) obj).k = i;
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Integer.valueOf(((yd3) obj).k);
        }
    }

    public class e extends iz0 {
        public e() {
            super("rotateY", 2);
        }

        @Override // defpackage.iz0
        public final void c(Object obj, int i) {
            ((yd3) obj).h = i;
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Integer.valueOf(((yd3) obj).h);
        }
    }

    public class f extends iz0 {
        public f() {
            super("translateX", 2);
        }

        @Override // defpackage.iz0
        public final void c(Object obj, int i) {
            ((yd3) obj).i = i;
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Integer.valueOf(((yd3) obj).i);
        }
    }

    public class g extends iz0 {
        public g() {
            super("translateY", 2);
        }

        @Override // defpackage.iz0
        public final void c(Object obj, int i) {
            ((yd3) obj).j = i;
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Integer.valueOf(((yd3) obj).j);
        }
    }

    public class h extends iz0 {
        public h() {
            super("translateXPercentage", 1);
        }

        @Override // defpackage.iz0
        public final void b(Object obj, float f) {
            ((yd3) obj).l = f;
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Float.valueOf(((yd3) obj).l);
        }
    }

    public class i extends iz0 {
        public i() {
            super("translateYPercentage", 1);
        }

        @Override // defpackage.iz0
        public final void b(Object obj, float f) {
            ((yd3) obj).m = f;
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Float.valueOf(((yd3) obj).m);
        }
    }

    public class j extends iz0 {
        public j() {
            super(Key.SCALE_X, 1);
        }

        @Override // defpackage.iz0
        public final void b(Object obj, float f) {
            ((yd3) obj).b = f;
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Float.valueOf(((yd3) obj).b);
        }
    }

    public class k extends iz0 {
        public k() {
            super(Key.SCALE_Y, 1);
        }

        @Override // defpackage.iz0
        public final void b(Object obj, float f) {
            ((yd3) obj).c = f;
        }

        @Override // android.util.Property
        public final Object get(Object obj) {
            return Float.valueOf(((yd3) obj).c);
        }
    }

    static {
        new f();
        new g();
        B = new h();
        C = new i();
        new j();
        D = new k();
        E = new a();
        F = new b();
    }

    public final Rect a(Rect rect) {
        int iMin = Math.min(rect.width(), rect.height());
        int iCenterX = rect.centerX();
        int iCenterY = rect.centerY();
        int i2 = iMin / 2;
        return new Rect(iCenterX - i2, iCenterY - i2, iCenterX + i2, iCenterY + i2);
    }

    public abstract void b(Canvas canvas);

    public abstract int c();

    public abstract ValueAnimator d();

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iWidth = this.i;
        if (iWidth == 0) {
            iWidth = (int) (getBounds().width() * this.l);
        }
        int iHeight = this.j;
        if (iHeight == 0) {
            iHeight = (int) (getBounds().height() * this.m);
        }
        canvas.translate(iWidth, iHeight);
        canvas.scale(this.b, this.c, this.d, this.e);
        canvas.rotate(this.k, this.d, this.e);
        if (this.g != 0 || this.h != 0) {
            this.q.save();
            this.q.rotateX(this.g);
            this.q.rotateY(this.h);
            this.q.getMatrix(this.r);
            this.r.preTranslate(-this.d, -this.e);
            this.r.postTranslate(this.d, this.e);
            this.q.restore();
            canvas.concat(this.r);
        }
        b(canvas);
    }

    public abstract void e(int i2);

    public final void f(int i2, int i3, int i4, int i5) {
        this.p = new Rect(i2, i3, i4, i5);
        this.d = r0.centerX();
        this.e = this.p.centerY();
    }

    public final void g(float f2) {
        this.a = f2;
        this.b = f2;
        this.c = f2;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    public boolean isRunning() {
        ValueAnimator valueAnimator = this.n;
        return valueAnimator != null && valueAnimator.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i2) {
        this.o = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void start() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            return;
        }
        if (this.n == null) {
            this.n = d();
        }
        ValueAnimator valueAnimator2 = this.n;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(this);
            this.n.setStartDelay(this.f);
        }
        ValueAnimator valueAnimator3 = this.n;
        this.n = valueAnimator3;
        if (valueAnimator3 == null) {
            return;
        }
        if (valueAnimator3 != null && !valueAnimator3.isStarted()) {
            valueAnimator3.start();
        }
        invalidateSelf();
    }

    public void stop() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            this.n.removeAllUpdateListeners();
            this.n.end();
            this.a = 1.0f;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = 0;
            this.k = 0;
            this.l = 0.0f;
            this.m = 0.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
    }
}
