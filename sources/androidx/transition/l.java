package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import defpackage.mv3;
import defpackage.nv3;
import defpackage.ov3;
import defpackage.pv3;
import defpackage.qv3;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final m a;
    public static final Property<View, Float> b;
    public static final Property<View, Rect> c;

    public static class a extends Property<View, Float> {
        public a() {
            super(Float.class, "translationAlpha");
        }

        @Override // android.util.Property
        public final Float get(View view) {
            return Float.valueOf(l.a(view));
        }

        @Override // android.util.Property
        public final void set(View view, Float f) {
            l.d(view, f.floatValue());
        }
    }

    public static class b extends Property<View, Rect> {
        public b(Class cls) {
            super(cls, "clipBounds");
        }

        @Override // android.util.Property
        public final Rect get(View view) {
            return ViewCompat.getClipBounds(view);
        }

        @Override // android.util.Property
        public final void set(View view, Rect rect) {
            ViewCompat.setClipBounds(view, rect);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new qv3();
        } else if (i >= 23) {
            a = new pv3();
        } else if (i >= 22) {
            a = new ov3();
        } else if (i >= 21) {
            a = new nv3();
        } else if (i >= 19) {
            a = new mv3();
        } else {
            a = new m();
        }
        b = new a();
        c = new b(Rect.class);
    }

    public static float a(@NonNull View view) {
        return a.b(view);
    }

    public static WindowIdImpl b(@NonNull View view) {
        return Build.VERSION.SDK_INT >= 18 ? new o(view) : new n(view.getWindowToken());
    }

    public static void c(@NonNull View view, int i, int i2, int i3, int i4) {
        a.e(view, i, i2, i3, i4);
    }

    public static void d(@NonNull View view, float f) {
        a.f(view, f);
    }

    public static void e(@NonNull View view, int i) {
        a.g(view, i);
    }

    public static void f(@NonNull View view, @NonNull Matrix matrix) {
        a.h(view, matrix);
    }

    public static void g(@NonNull View view, @NonNull Matrix matrix) {
        a.i(view, matrix);
    }
}
