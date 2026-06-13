package defpackage;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class oo1<T> {

    @Nullable
    public final cx1 a;

    @Nullable
    public final T b;

    @Nullable
    public T c;

    @Nullable
    public final Interpolator d;
    public final float e;

    @Nullable
    public Float f;
    public float g;
    public float h;
    public int i;
    public int j;
    public float k;
    public float l;
    public PointF m;
    public PointF n;

    public oo1(cx1 cx1Var, @Nullable T t, @Nullable T t2, @Nullable Interpolator interpolator, float f, @Nullable Float f2) {
        this.g = -3987645.8f;
        this.h = -3987645.8f;
        this.i = 784923401;
        this.j = 784923401;
        this.k = Float.MIN_VALUE;
        this.l = Float.MIN_VALUE;
        this.m = null;
        this.n = null;
        this.a = cx1Var;
        this.b = t;
        this.c = t2;
        this.d = interpolator;
        this.e = f;
        this.f = f2;
    }

    public final float a() {
        if (this.a == null) {
            return 1.0f;
        }
        if (this.l == Float.MIN_VALUE) {
            if (this.f == null) {
                this.l = 1.0f;
            } else {
                float fB = b();
                float fFloatValue = this.f.floatValue() - this.e;
                cx1 cx1Var = this.a;
                this.l = (fFloatValue / (cx1Var.l - cx1Var.k)) + fB;
            }
        }
        return this.l;
    }

    public final float b() {
        cx1 cx1Var = this.a;
        if (cx1Var == null) {
            return 0.0f;
        }
        if (this.k == Float.MIN_VALUE) {
            float f = this.e;
            float f2 = cx1Var.k;
            this.k = (f - f2) / (cx1Var.l - f2);
        }
        return this.k;
    }

    public final boolean c() {
        return this.d == null;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Keyframe{startValue=");
        sbA.append(this.b);
        sbA.append(", endValue=");
        sbA.append(this.c);
        sbA.append(", startFrame=");
        sbA.append(this.e);
        sbA.append(", endFrame=");
        sbA.append(this.f);
        sbA.append(", interpolator=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }

    public oo1(T t) {
        this.g = -3987645.8f;
        this.h = -3987645.8f;
        this.i = 784923401;
        this.j = 784923401;
        this.k = Float.MIN_VALUE;
        this.l = Float.MIN_VALUE;
        this.m = null;
        this.n = null;
        this.a = null;
        this.b = t;
        this.c = t;
        this.d = null;
        this.e = Float.MIN_VALUE;
        this.f = Float.valueOf(Float.MAX_VALUE);
    }
}
