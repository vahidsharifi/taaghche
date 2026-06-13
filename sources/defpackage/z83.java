package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.work.PeriodicWorkRequest;
import com.facebook.c;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class z83 {
    public static final long[] a = {300000, PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS, 1800000, 3600000, 21600000, 43200000, 86400000, 172800000, 259200000, 604800000, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};

    public static void a(String str, String str2, Context context) {
        Bundle bundle = new Bundle();
        bundle.putString("fb_mobile_launch_source", "Unclassified");
        String str3 = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            String str4 = "PCKGCHKSUM;" + packageManager.getPackageInfo(context.getPackageName(), 0).versionName;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
            String string = sharedPreferences.getString(str4, null);
            if (string == null || string.length() != 32) {
                String strC = t81.c(packageManager.getApplicationInfo(context.getPackageName(), 0).sourceDir);
                sharedPreferences.edit().putString(str4, strC).apply();
                str3 = strC;
            } else {
                str3 = string;
            }
        } catch (Exception unused) {
        }
        bundle.putString("fb_mobile_pckg_fp", str3);
        bundle.putString("fb_mobile_app_cert_hash", qy.a(context));
        xb xbVar = new xb(str, str2);
        if (c.a()) {
            xbVar.d("fb_mobile_activate_app", bundle);
        }
        xb.a();
        mb.b.execute(new ob(1));
    }

    public static void b(String str, y83 y83Var, String str2) {
        Long l;
        Long l2 = y83Var.d;
        Long l3 = 0L;
        Long lValueOf = Long.valueOf((l2 == null ? 0L : l2.longValue()) - y83Var.b.longValue());
        if (lValueOf.longValue() < 0) {
            HashMap<String, String> map = sv1.c;
            c.g();
            lValueOf = l3;
        }
        Long lValueOf2 = Long.valueOf((y83Var.a == null || (l = y83Var.b) == null) ? 0L : l.longValue() - y83Var.a.longValue());
        if (lValueOf2.longValue() < 0) {
            HashMap<String, String> map2 = sv1.c;
            c.g();
        } else {
            l3 = lValueOf2;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("fb_mobile_app_interruptions", y83Var.c);
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[1];
        long jLongValue = lValueOf.longValue();
        int i = 0;
        while (true) {
            long[] jArr = a;
            if (i >= 19 || jArr[i] >= jLongValue) {
                break;
            } else {
                i++;
            }
        }
        objArr[0] = Integer.valueOf(i);
        bundle.putString("fb_mobile_time_between_sessions", String.format(locale, "session_quanta_%d", objArr));
        id3 id3Var = y83Var.e;
        bundle.putString("fb_mobile_launch_source", id3Var != null ? id3Var.toString() : "Unclassified");
        bundle.putLong("_logTime", y83Var.b.longValue() / 1000);
        xb xbVar = new xb(str, str2);
        double dLongValue = l3.longValue();
        Double.isNaN(dLongValue);
        Double.isNaN(dLongValue);
        double d = dLongValue / 1000.0d;
        if (c.a()) {
            xbVar.e("fb_mobile_deactivate_app", Double.valueOf(d), bundle, false, b2.b());
        }
    }
}
