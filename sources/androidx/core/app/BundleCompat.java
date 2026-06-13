package androidx.core.app;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class BundleCompat {

    @RequiresApi(18)
    public static class a {
        @DoNotInline
        public static IBinder a(Bundle bundle, String str) {
            return bundle.getBinder(str);
        }

        @DoNotInline
        public static void b(Bundle bundle, String str, IBinder iBinder) {
            bundle.putBinder(str, iBinder);
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static class b {
        public static Method a;
        public static boolean b;
        public static Method c;
        public static boolean d;
    }

    private BundleCompat() {
    }

    @Nullable
    public static IBinder getBinder(@NonNull Bundle bundle, @Nullable String str) {
        if (Build.VERSION.SDK_INT >= 18) {
            return a.a(bundle, str);
        }
        if (!b.b) {
            try {
                Method method = Bundle.class.getMethod("getIBinder", String.class);
                b.a = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            b.b = true;
        }
        Method method2 = b.a;
        if (method2 == null) {
            return null;
        }
        try {
            return (IBinder) method2.invoke(bundle, str);
        } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
            b.a = null;
            return null;
        }
    }

    public static void putBinder(@NonNull Bundle bundle, @Nullable String str, @Nullable IBinder iBinder) {
        if (Build.VERSION.SDK_INT >= 18) {
            a.b(bundle, str, iBinder);
            return;
        }
        if (!b.d) {
            try {
                Method method = Bundle.class.getMethod("putIBinder", String.class, IBinder.class);
                b.c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            b.d = true;
        }
        Method method2 = b.c;
        if (method2 != null) {
            try {
                method2.invoke(bundle, str, iBinder);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
                b.c = null;
            }
        }
    }
}
