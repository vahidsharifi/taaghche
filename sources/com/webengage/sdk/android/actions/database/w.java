package com.webengage.sdk.android.actions.database;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.location.Address;
import android.location.Geocoder;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.browser.customtabs.CustomTabsCallback;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class w {
    private Context a;

    public w(Context context) {
        this.a = null;
        this.a = context.getApplicationContext();
    }

    private boolean a() {
        try {
            int i = Build.VERSION.SDK_INT;
            if (i < 19 || i >= 24) {
                if (i >= 24) {
                    return ((NotificationManager) this.a.getSystemService("notification")).areNotificationsEnabled();
                }
                return true;
            }
            AppOpsManager appOpsManager = (AppOpsManager) this.a.getSystemService("appops");
            ApplicationInfo applicationInfo = this.a.getApplicationInfo();
            String packageName = this.a.getApplicationContext().getPackageName();
            int i2 = applicationInfo.uid;
            try {
                Class<?> cls = Class.forName(AppOpsManager.class.getName());
                Class<?> cls2 = Integer.TYPE;
                return ((Integer) cls.getMethod("checkOpNoThrow", cls2, cls2, String.class).invoke(appOpsManager, Integer.valueOf(((Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class)).intValue()), Integer.valueOf(i2), packageName)).intValue() == 0;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
                return true;
            }
        } catch (Exception unused2) {
            return true;
        }
    }

    public Map<String, Object> a(Double d, Double d2) {
        if (d != null && d2 != null) {
            try {
                Address address = new Geocoder(this.a, Locale.ENGLISH).getFromLocation(d.doubleValue(), d2.doubleValue(), 1).get(0);
                HashMap map = new HashMap();
                if (address != null) {
                    if (address.getLocality() != null && !address.getLocality().isEmpty()) {
                        map.put("city", address.getLocality());
                    }
                    if (address.getCountryName() != null && !address.getCountryName().isEmpty()) {
                        map.put("country", address.getCountryName());
                    }
                    if (address.getAdminArea() != null && !address.getAdminArea().isEmpty()) {
                        map.put(TtmlNode.TAG_REGION, address.getAdminArea());
                    }
                    if (address.getPostalCode() != null && !address.getPostalCode().isEmpty()) {
                        map.put("postal_code", address.getPostalCode());
                    }
                    if (address.getFeatureName() != null && !address.getFeatureName().isEmpty()) {
                        map.put("locality", address.getSubLocality());
                    }
                }
                return map;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public Map<String, Object> a(Map<String, Object> map, boolean z) {
        com.webengage.sdk.android.utils.l.e(this.a);
        com.webengage.sdk.android.utils.h hVar = new com.webengage.sdk.android.utils.h();
        if (map != null) {
            hVar.a(map);
        }
        if (z) {
            hVar.a("status_airplane_mode", DataHolder.get().b("status_airplane_mode"));
            hVar.a("status_nfc", DataHolder.get().b("status_nfc"));
            hVar.a("status_wifi", DataHolder.get().b("status_wifi"));
            hVar.a("status_bluetooth", DataHolder.get().b("status_bluetooth"));
            hVar.a("status_gps", DataHolder.get().b("status_gps"));
            hVar.a("app_installed_on", DataHolder.get().b("app_installed_on"));
            hVar.a("android_id", DataHolder.get().b("android_id"));
            hVar.a("advertising_id", DataHolder.get().b("advertising_id"));
            hVar.put("tz_name", DataHolder.get().b("tz_name"));
            hVar.a("opt_in_push", DataHolder.get().b("opt_in_push"));
        }
        hVar.a("latitude", DataHolder.get().k());
        hVar.a("longitude", DataHolder.get().m());
        hVar.a("city", DataHolder.get().d());
        hVar.a("country", DataHolder.get().e());
        hVar.a(TtmlNode.TAG_REGION, DataHolder.get().p());
        hVar.a("locality", DataHolder.get().l());
        hVar.a("postal_code", DataHolder.get().o());
        hVar.a("total_page_view_count", DataHolder.get().y(), 0L);
        hVar.a("page_view_count_session", DataHolder.get().u(), 0L);
        if (CustomTabsCallback.ONLINE_EXTRAS_KEY.equalsIgnoreCase(DataHolder.get().j())) {
            hVar.a("session_type", CustomTabsCallback.ONLINE_EXTRAS_KEY);
            hVar.a("session_count", DataHolder.get().h(), 0L);
            hVar.a(FirebaseAnalytics.Param.SCREEN_NAME, DataHolder.get().q());
            hVar.a("screen_title", DataHolder.get().s());
            hVar.a("screen_path", DataHolder.get().r());
        } else {
            hVar.a("session_type", "background");
            hVar.a("session_count", DataHolder.get().b(), 0L);
        }
        hVar.a("viewport_height", DataHolder.get().b("viewport_height"));
        hVar.a("viewport_width", DataHolder.get().b("viewport_width"));
        hVar.a("language", DataHolder.get().b("language"));
        hVar.a("carrier", DataHolder.get().b("carrier"));
        hVar.a("carrier_type", DataHolder.get().b("carrier_type"));
        hVar.a("model", DataHolder.get().b("model"));
        hVar.a("brand", DataHolder.get().b("brand"));
        hVar.a("device", DataHolder.get().b("device"));
        hVar.a("manufacturer", DataHolder.get().b("manufacturer"));
        hVar.a("release", DataHolder.get().b("release"));
        hVar.a("api_version", DataHolder.get().b("api_version"));
        hVar.a("os_name", DataHolder.get().b("os_name"));
        hVar.a("os_version", DataHolder.get().b("os_version"));
        hVar.a("device_type", DataHolder.get().b("device_type"));
        hVar.a("locale", DataHolder.get().b("locale"));
        hVar.a("time_zone", DataHolder.get().b("time_zone"));
        hVar.a("tzo", DataHolder.get().w());
        hVar.a("app_version", DataHolder.get().b("app_version"));
        hVar.a("app_version_code", DataHolder.get().b("app_version_code"));
        return hVar;
    }

    public String b() {
        try {
            DisplayMetrics displayMetricsD = d();
            int i = displayMetricsD.widthPixels;
            int i2 = displayMetricsD.heightPixels;
            double dSqrt = Math.sqrt((i2 * i2) + (i * i));
            double d = displayMetricsD.densityDpi;
            Double.isNaN(d);
            return dSqrt / d < 7.0d ? "Mobile" : "Tablet";
        } catch (Exception unused) {
            return "Mobile";
        }
    }

    public Map<String, Object> c() {
        HashMap map = new HashMap();
        PackageInfo packageInfoE = com.webengage.sdk.android.utils.l.e(this.a);
        map.put("status_airplane_mode", Boolean.valueOf(x.a(this.a)));
        map.put("status_nfc", Boolean.valueOf(x.f(this.a)));
        map.put("status_wifi", x.g(this.a));
        map.put("status_bluetooth", x.b(this.a));
        map.put("status_gps", x.e(this.a));
        map.put("opt_in_push", Boolean.valueOf(a()));
        String strA = com.webengage.sdk.android.utils.l.a(this.a);
        if (!strA.isEmpty()) {
            map.put("advertising_id", strA);
        }
        if (packageInfoE != null) {
            map.put("app_installed_on", new Date(packageInfoE.firstInstallTime));
        }
        map.put("viewport_height", Integer.valueOf(d().heightPixels));
        map.put("viewport_width", Integer.valueOf(d().widthPixels));
        map.put("language", Locale.getDefault().getDisplayLanguage(Locale.US));
        String strC = x.c(this.a);
        if (strC != null && !strC.isEmpty()) {
            map.put("carrier", strC.toUpperCase());
        }
        String strD = x.d(this.a);
        if (strD != null && !strD.isEmpty() && !strD.equalsIgnoreCase("UNKNOWN")) {
            map.put("carrier_type", strD);
        }
        map.put("model", Build.MODEL);
        map.put("brand", Build.BRAND);
        map.put("device", Build.DEVICE);
        map.put("manufacturer", Build.MANUFACTURER);
        String str = Build.VERSION.RELEASE;
        map.put("release", str);
        map.put("api_version", Integer.valueOf(Build.VERSION.SDK_INT));
        map.put("os_name", "Android");
        map.put("os_version", str);
        map.put("device_type", b());
        map.put("locale", Locale.getDefault().toString());
        map.put("time_zone", com.webengage.sdk.android.utils.l.a());
        map.put("tz_name", com.webengage.sdk.android.utils.l.b());
        if (packageInfoE != null) {
            map.put("app_version", packageInfoE.versionName);
            map.put("app_version_code", Integer.valueOf(packageInfoE.versionCode));
        }
        return map;
    }

    public DisplayMetrics d() {
        WindowManager windowManager = (WindowManager) this.a.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }
}
