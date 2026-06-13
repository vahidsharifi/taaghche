package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;

/* JADX INFO: loaded from: classes.dex */
public final class rk2 {
    public static final a a = new a();
    public static DisplayMetrics b;

    public static final class a {
        public final int a(int i, Context context) {
            kb.c(b(context));
            return nu.g((r3.densityDpi / 160.0f) * i);
        }

        public final DisplayMetrics b(Context context) {
            if (Build.VERSION.SDK_INT > 23) {
                return context.getResources().getDisplayMetrics();
            }
            if (rk2.b == null) {
                rk2.b = context.getResources().getDisplayMetrics();
            }
            return rk2.b;
        }
    }
}
