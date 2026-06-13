package defpackage;

import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.aa0;
import defpackage.qa0;
import defpackage.t03;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public class fp0 implements us1, ta2, t03.a {
    public static final fp0 a = new fp0();

    public static String d(int i, int i2, String str) {
        if (i < 0) {
            return nu.c("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return nu.c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(v1.b(26, "negative size: ", i2));
    }

    public static void f(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void h(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    @CanIgnoreReturnValue
    public static int i(int i, int i2) {
        String strC;
        if (i >= 0 && i < i2) {
            return i;
        }
        if (i < 0) {
            strC = nu.c("%s (%s) must not be negative", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i));
        } else {
            if (i2 < 0) {
                throw new IllegalArgumentException(v1.b(26, "negative size: ", i2));
            }
            strC = nu.c("%s (%s) must be less than size (%s)", FirebaseAnalytics.Param.INDEX, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IndexOutOfBoundsException(strC);
    }

    @CanIgnoreReturnValue
    public static Object j(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    @CanIgnoreReturnValue
    public static int k(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(d(i, i2, FirebaseAnalytics.Param.INDEX));
        }
        return i;
    }

    public static void l(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? d(i, i3, "start index") : (i2 < 0 || i2 > i3) ? d(i2, i3, "end index") : nu.c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void m(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void n(boolean z, String str, int i) {
        if (!z) {
            throw new IllegalStateException(nu.c(str, Integer.valueOf(i)));
        }
    }

    public static void o(boolean z, String str, Object obj) {
        if (!z) {
            throw new IllegalStateException(nu.c(str, obj));
        }
    }

    public static final Object p(long j, x90 x90Var) {
        if (j <= 0) {
            return jq3.a;
        }
        uu uuVar = new uu(je0.t(x90Var), 1);
        uuVar.u();
        if (j < Long.MAX_VALUE) {
            qa0 context = uuVar.getContext();
            int i = aa0.u;
            qa0.a aVar = context.get(aa0.a.a);
            hj0 hj0Var = aVar instanceof hj0 ? (hj0) aVar : null;
            if (hj0Var == null) {
                hj0Var = eh0.a;
            }
            hj0Var.b(j, uuVar);
        }
        Object objT = uuVar.t();
        return objT == ya0.COROUTINE_SUSPENDED ? objT : jq3.a;
    }

    public static final void q(x90 x90Var, Throwable th) throws Throwable {
        ((o) x90Var).resumeWith(jk2.k(th));
        throw th;
    }

    public static sl0 s(Runnable runnable) {
        return new a03(runnable);
    }

    public static boolean u(Uri uri) {
        return uri != null && FirebaseAnalytics.Param.CONTENT.equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static final void v(x90 x90Var, x90 x90Var2) {
        try {
            da.r(je0.t(x90Var), jq3.a, null);
        } catch (Throwable th) {
            x90Var2.resumeWith(jk2.k(th));
            throw th;
        }
    }

    public static void w(m41 m41Var, Object obj, x90 x90Var) {
        try {
            da.r(je0.t(je0.k(m41Var, obj, x90Var)), jq3.a, null);
        } catch (Throwable th) {
            ((o) x90Var).resumeWith(jk2.k(th));
            throw th;
        }
    }

    @Override // t03.a
    public Object apply(Object obj) {
        return Boolean.valueOf(((Cursor) obj).moveToNext());
    }

    @Override // defpackage.us1
    public void b(@NonNull xs1 xs1Var) {
    }

    @Override // defpackage.us1
    public void c(@NonNull xs1 xs1Var) {
        xs1Var.onStart();
    }

    @Override // defpackage.ta2
    public Object e() {
        return new TreeMap();
    }

    public boolean r() {
        return this instanceof e02;
    }

    public void t(float f, float f2, float f3, @NonNull u93 u93Var) {
        u93Var.e(f, 0.0f);
    }
}
