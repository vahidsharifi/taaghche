package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes.dex */
public final class ep0 {
    public static final float s = (float) Math.sin(0.5235987755982988d);
    public static final float t = (float) Math.cos(0.5235987755982988d);
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public long g;
    public float h;
    public final DecelerateInterpolator i;
    public float k;
    public final Paint m;
    public float n;
    public float o;
    public float p;
    public float q;
    public RectF r;
    public int j = 0;
    public final Rect l = new Rect();

    public ep0() {
        Paint paint = new Paint();
        this.m = paint;
        this.p = 0.5f;
        this.q = 0.5f;
        this.r = new RectF();
        paint.setAntiAlias(true);
        paint.setColor(872349696);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        this.i = new DecelerateInterpolator();
    }

    public final boolean a(Canvas canvas) {
        boolean z;
        float fMin = Math.min((AnimationUtils.currentAnimationTimeMillis() - this.g) / this.h, 1.0f);
        float interpolation = this.i.getInterpolation(fMin);
        float f = this.c;
        this.a = ad0.b(this.d, f, interpolation, f);
        float f2 = this.e;
        this.b = ad0.b(this.f, f2, interpolation, f2);
        this.p = (this.p + this.q) / 2.0f;
        if (fMin >= 0.999f) {
            int i = this.j;
            if (i == 1) {
                this.j = 4;
                this.g = AnimationUtils.currentAnimationTimeMillis();
                this.h = 2000.0f;
                this.c = this.a;
                this.e = this.b;
                this.d = 0.0f;
                this.f = 0.0f;
            } else if (i == 2) {
                this.j = 3;
                this.g = AnimationUtils.currentAnimationTimeMillis();
                this.h = 600.0f;
                this.c = this.a;
                this.e = this.b;
                this.d = 0.0f;
                this.f = 0.0f;
            } else if (i == 3) {
                this.j = 0;
            } else if (i == 4) {
                this.j = 3;
            }
        }
        int iSave = canvas.save();
        float fCenterX = this.l.centerX();
        float fHeight = this.l.height() - this.n;
        float fMin2 = Math.min(this.b, 1.0f) * this.o;
        canvas.scale(1.0f, fMin2, fCenterX, 0.0f);
        float fWidth = (this.l.width() * (Math.max(0.0f, Math.min(this.p, 1.0f)) - 0.5f)) / 2.0f;
        canvas.clipRect(this.l);
        canvas.translate(fWidth, 0.0f);
        this.m.setAlpha((int) (this.a * 255.0f));
        float f3 = (-fHeight) * fMin2;
        float f4 = this.n;
        double dAcos = ((float) Math.acos(f3 / ((float) Math.sqrt((f4 * f4) + ((((f3 * f3) * fMin2) * fMin2) + ((-f3) * f3)))))) * 180.0f;
        Double.isNaN(dAcos);
        Double.isNaN(dAcos);
        float f5 = (float) (dAcos / 3.141592653589793d);
        RectF rectF = this.r;
        float f6 = this.n;
        rectF.set(fCenterX - f6, fHeight - f6, fCenterX + f6, fHeight + f6);
        canvas.drawArc(this.r, 90.0f - f5, 2.0f * f5, false, this.m);
        canvas.restoreToCount(iSave);
        if (this.j == 3 && this.b == 0.0f) {
            this.j = 0;
            z = true;
        } else {
            z = false;
        }
        return this.j != 0 || z;
    }

    public final boolean b() {
        return this.j == 0;
    }

    public final void c(int i) {
        this.j = 2;
        int iMin = Math.min(Math.max(100, Math.abs(i)), 10000);
        this.g = AnimationUtils.currentAnimationTimeMillis();
        this.h = (iMin * 0.02f) + 0.15f;
        this.c = 0.3f;
        this.e = Math.max(this.b, 0.0f);
        this.f = Math.min(((((iMin / 100) * iMin) * 1.5E-4f) / 2.0f) + 0.025f, 1.0f);
        this.d = Math.max(this.c, Math.min(iMin * 6 * 1.0E-5f, 0.5f));
        this.q = 0.5f;
    }

    public final void d(float f, float f2) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        this.q = f2;
        int i = this.j;
        if (i != 4 || jCurrentAnimationTimeMillis - this.g >= this.h) {
            if (i != 1) {
                this.b = Math.max(0.0f, this.b);
            }
            this.j = 1;
            this.g = jCurrentAnimationTimeMillis;
            this.h = 167.0f;
            this.k += f;
            float fMin = Math.min(0.5f, (Math.abs(f) * 0.8f) + this.a);
            this.c = fMin;
            this.a = fMin;
            if (this.k == 0.0f) {
                this.e = 0.0f;
                this.b = 0.0f;
            } else {
                float fMax = (float) (Math.max(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (1.0d - (1.0d / Math.sqrt(Math.abs(r5) * this.l.height()))) - 0.30000001192092896d) / 0.699999988079071d);
                this.e = fMax;
                this.b = fMax;
            }
            this.d = this.a;
            this.f = this.b;
        }
    }

    public final void e() {
        this.k = 0.0f;
        int i = this.j;
        if (i == 1 || i == 4) {
            this.j = 3;
            this.c = this.a;
            this.e = this.b;
            this.d = 0.0f;
            this.f = 0.0f;
            this.g = AnimationUtils.currentAnimationTimeMillis();
            this.h = 600.0f;
        }
    }

    public final void f(int i) {
        this.m.setColor(i);
    }

    public final void g(int i, int i2) {
        float f = s;
        float f2 = (i * 0.75f) / f;
        float f3 = t;
        float f4 = f2 - (f3 * f2);
        float f5 = i2;
        float f6 = (0.75f * f5) / f;
        float f7 = f6 - (f3 * f6);
        this.n = f2;
        this.o = f4 > 0.0f ? Math.min(f7 / f4, 1.0f) : 1.0f;
        Rect rect = this.l;
        rect.set(rect.left, rect.top, i, (int) Math.min(f5, f4));
    }
}
