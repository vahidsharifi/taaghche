package defpackage;

import android.util.Log;
import androidx.annotation.NonNull;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class f72 {
    public static int a;
    public static SimpleDateFormat b;

    static {
        b("NLog");
        a = 9;
        b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
    }

    public static void a(StringBuilder sb, Throwable th) {
        sb.append(th.getClass().getName());
        if (th.getMessage() != null) {
            sb.append(": ");
            sb.append(th.getMessage());
        }
    }

    public static String b(String str) {
        return !str.startsWith("Nene") ? th3.a("Nene", str) : str;
    }

    public static boolean c(int i) {
        return i >= a;
    }

    @NonNull
    public static String d(Throwable th) {
        StringBuilder sb = new StringBuilder(64);
        e(th, sb);
        return sb.toString();
    }

    @NonNull
    public static StringBuilder e(Throwable th, StringBuilder sb) {
        sb.append("[Throwable ");
        a(sb, th);
        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
            sb.append(" -- Caused by ");
            a(sb, cause);
        }
        sb.append("]");
        return sb;
    }

    public static void f(String str, String str2) {
        if (c(5)) {
            Log.wtf(str, str2);
        }
    }

    public static void g(String str, String str2, Throwable th) {
        if (c(5)) {
            Log.wtf(str, str2, th);
            d(th);
        }
    }

    public static void h(String str, Throwable th) {
        if (c(5)) {
            Log.wtf(str, th);
            d(th);
        }
    }
}
