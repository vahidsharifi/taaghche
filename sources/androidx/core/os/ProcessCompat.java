package androidx.core.os;

import android.os.Build;
import android.os.Process;
import android.os.UserHandle;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessCompat {

    @RequiresApi(16)
    public static class a {
        public static final Object a = new Object();
        public static Method b;
        public static boolean c;
    }

    @RequiresApi(17)
    public static class b {
        public static final Object a = new Object();
        public static Method b;
        public static boolean c;
    }

    @RequiresApi(24)
    public static class c {
        public static boolean a(int i) {
            return Process.isApplicationUid(i);
        }
    }

    private ProcessCompat() {
    }

    public static boolean isApplicationUid(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            return c.a(i);
        }
        if (i2 >= 17) {
            Object obj = b.a;
            try {
                synchronized (b.a) {
                    if (!b.c) {
                        b.c = true;
                        b.b = UserHandle.class.getDeclaredMethod("isApp", Integer.TYPE);
                    }
                }
                Method method = b.b;
                if (method == null) {
                    return true;
                }
                Boolean bool = (Boolean) method.invoke(null, Integer.valueOf(i));
                if (bool != null) {
                    return bool.booleanValue();
                }
                throw new NullPointerException();
            } catch (Exception e) {
                e.printStackTrace();
                return true;
            }
        }
        if (i2 != 16) {
            return true;
        }
        Object obj2 = a.a;
        try {
            synchronized (a.a) {
                if (!a.c) {
                    a.c = true;
                    a.b = Class.forName("android.os.UserId").getDeclaredMethod("isApp", Integer.TYPE);
                }
            }
            Method method2 = a.b;
            if (method2 == null) {
                return true;
            }
            Boolean bool2 = (Boolean) method2.invoke(null, Integer.valueOf(i));
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            throw new NullPointerException();
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }
}
