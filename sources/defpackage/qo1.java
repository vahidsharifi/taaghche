package defpackage;

import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.airbnb.lottie.parser.moshi.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class qo1 {
    public static SparseArrayCompat<WeakReference<Interpolator>> b;
    public static final LinearInterpolator a = new LinearInterpolator();
    public static a.C0060a c = a.C0060a.a("t", "s", "e", "o", "i", "h", "to", "ti");

    public static <T> oo1<T> a(a aVar, cx1 cx1Var, float f, ct3<T> ct3Var, boolean z) {
        Interpolator interpolator;
        T t;
        WeakReference<Interpolator> weakReference;
        Interpolator interpolatorCreate;
        if (!z) {
            return new oo1<>(ct3Var.c(aVar, f));
        }
        aVar.b();
        int i = 1;
        PointF pointFB = null;
        PointF pointFB2 = null;
        T tC = null;
        T tC2 = null;
        PointF pointFB3 = null;
        PointF pointFB4 = null;
        boolean z2 = false;
        float fI = 0.0f;
        while (aVar.y()) {
            switch (aVar.a0(c)) {
                case 0:
                    fI = (float) aVar.I();
                    break;
                case 1:
                    tC2 = ct3Var.c(aVar, f);
                    continue;
                case 2:
                    tC = ct3Var.c(aVar, f);
                    continue;
                case 3:
                    pointFB = qn1.b(aVar, f);
                    continue;
                case 4:
                    pointFB2 = qn1.b(aVar, f);
                    continue;
                case 5:
                    if (aVar.N() == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                        continue;
                    }
                    break;
                case 6:
                    pointFB4 = qn1.b(aVar, f);
                    continue;
                case 7:
                    pointFB3 = qn1.b(aVar, f);
                    continue;
                default:
                    aVar.c0();
                    break;
            }
            i = 1;
        }
        aVar.x();
        if (z2) {
            interpolator = a;
            t = tC2;
        } else {
            if (pointFB == null || pointFB2 == null) {
                interpolator = a;
            } else {
                float f2 = -f;
                pointFB.x = n32.b(pointFB.x, f2, f);
                pointFB.y = n32.b(pointFB.y, -100.0f, 100.0f);
                pointFB2.x = n32.b(pointFB2.x, f2, f);
                float fB = n32.b(pointFB2.y, -100.0f, 100.0f);
                pointFB2.y = fB;
                float f3 = pointFB.x;
                float f4 = pointFB.y;
                float f5 = pointFB2.x;
                PathMeasure pathMeasure = ys3.a;
                int i2 = f3 != 0.0f ? (int) (527 * f3) : 17;
                if (f4 != 0.0f) {
                    i2 = (int) (i2 * 31 * f4);
                }
                if (f5 != 0.0f) {
                    i2 = (int) (i2 * 31 * f5);
                }
                if (fB != 0.0f) {
                    i2 = (int) (i2 * 31 * fB);
                }
                synchronized (qo1.class) {
                    if (b == null) {
                        b = new SparseArrayCompat<>();
                    }
                    weakReference = b.get(i2);
                }
                interpolator = weakReference != null ? weakReference.get() : null;
                if (weakReference == null || interpolator == null) {
                    pointFB.x /= f;
                    pointFB.y /= f;
                    float f6 = pointFB2.x / f;
                    pointFB2.x = f6;
                    float f7 = pointFB2.y / f;
                    pointFB2.y = f7;
                    try {
                        interpolatorCreate = PathInterpolatorCompat.create(pointFB.x, pointFB.y, f6, f7);
                    } catch (IllegalArgumentException e) {
                        interpolatorCreate = e.getMessage().equals("The Path cannot loop back on itself.") ? PathInterpolatorCompat.create(Math.min(pointFB.x, 1.0f), pointFB.y, Math.max(pointFB2.x, 0.0f), pointFB2.y) : new LinearInterpolator();
                    }
                    interpolator = interpolatorCreate;
                    try {
                        WeakReference<Interpolator> weakReference2 = new WeakReference<>(interpolator);
                        synchronized (qo1.class) {
                            b.put(i2, weakReference2);
                        }
                    } catch (ArrayIndexOutOfBoundsException unused) {
                    }
                }
            }
            t = tC;
        }
        oo1<T> oo1Var = new oo1<>(cx1Var, tC2, t, interpolator, fI, null);
        oo1Var.m = pointFB4;
        oo1Var.n = pointFB3;
        return oo1Var;
    }
}
