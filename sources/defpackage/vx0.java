package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class vx0 {
    public static final String[] a = {"supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting"};
    public static final Map<String, ux0> b = new ConcurrentHashMap();
    public static final AtomicReference<d> c = new AtomicReference<>(d.NOT_LOADED);
    public static final ConcurrentLinkedQueue<e> d = new ConcurrentLinkedQueue<>();
    public static boolean e = false;

    public static class a implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public a(Context context, String str, String str2) {
            this.a = context;
            this.b = str;
            this.c = str2;
        }

        /* JADX WARN: Type inference failed for: r1v29, types: [java.util.Map<java.lang.String, ux0>, java.util.concurrent.ConcurrentHashMap] */
        @Override // java.lang.Runnable
        public final void run() {
            JSONObject jSONObject;
            SharedPreferences sharedPreferences = this.a.getSharedPreferences("com.facebook.internal.preferences.APP_SETTINGS", 0);
            ux0 ux0VarD = null;
            String string = sharedPreferences.getString(this.b, null);
            if (!us3.q(string)) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException unused) {
                    HashSet<uv1> hashSet = com.facebook.c.a;
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    ux0VarD = vx0.d(this.c, jSONObject);
                }
            }
            JSONObject jSONObjectA = vx0.a(this.c);
            if (jSONObjectA != null) {
                vx0.d(this.c, jSONObjectA);
                sharedPreferences.edit().putString(this.b, jSONObjectA.toString()).apply();
            }
            if (ux0VarD != null) {
                String str = ux0VarD.h;
                if (!vx0.e && str != null && str.length() > 0) {
                    vx0.e = true;
                    String[] strArr = vx0.a;
                }
            }
            String str2 = this.c;
            JSONObject jSONObjectA2 = tx0.a(str2);
            if (jSONObjectA2 != null) {
                at3.d();
                com.facebook.c.i.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).edit().putString(String.format("com.facebook.internal.APP_GATEKEEPERS.%s", str2), jSONObjectA2.toString()).apply();
                tx0.d(str2, jSONObjectA2);
            }
            pj1 pj1Var = fh.a;
            HashSet<uv1> hashSet2 = com.facebook.c.a;
            at3.d();
            Context context = com.facebook.c.i;
            at3.d();
            String str3 = com.facebook.c.c;
            boolean zA = com.facebook.c.a();
            at3.b(context, "context");
            if (zA && (context instanceof Application)) {
                Application application = (Application) context;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = xb.c;
                if (!com.facebook.c.f()) {
                    throw new FacebookException("The Facebook sdk must be initialized before calling activateApp");
                }
                if (!j5.c) {
                    if (xb.c == null) {
                        xb.b();
                    }
                    xb.c.execute(new i5());
                }
                if (!gs3.b.get()) {
                    gs3.a();
                }
                if (str3 == null) {
                    at3.d();
                    str3 = com.facebook.c.c;
                }
                com.facebook.c.b().execute(new yw0(application.getApplicationContext(), str3));
                b2.c(application, str3);
            }
            if (nh1.b == null) {
                try {
                    Class.forName("com.android.vending.billing.IInAppBillingService$Stub");
                    Boolean bool = Boolean.TRUE;
                    nh1.b = bool;
                    try {
                        Class.forName("com.android.billingclient.api.ProxyBillingActivity");
                        nh1.c = bool;
                    } catch (ClassNotFoundException unused2) {
                        nh1.c = Boolean.FALSE;
                    }
                    HashMap<String, Method> map = oh1.a;
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    SharedPreferences sharedPreferences2 = oh1.d;
                    long j = sharedPreferences2.getLong("LAST_CLEARED_TIME", 0L);
                    if (j == 0) {
                        sharedPreferences2.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                    } else if (jCurrentTimeMillis - j > 604800) {
                        sharedPreferences2.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
                    }
                    nh1.f = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
                    nh1.d = new lh1();
                    nh1.e = new mh1();
                } catch (ClassNotFoundException unused3) {
                    nh1.b = Boolean.FALSE;
                }
            }
            if (nh1.b.booleanValue() && fh.a() && nh1.a.compareAndSet(false, true)) {
                HashSet<uv1> hashSet3 = com.facebook.c.a;
                at3.d();
                Context context2 = com.facebook.c.i;
                if (context2 instanceof Application) {
                    ((Application) context2).registerActivityLifecycleCallbacks(nh1.e);
                    context2.bindService(nh1.f, nh1.d, 1);
                }
            }
            vx0.c.set(vx0.b.containsKey(this.c) ? d.SUCCESS : d.ERROR);
            vx0.e();
        }
    }

    public static class b implements Runnable {
        public final /* synthetic */ e a;

        public b(e eVar) {
            this.a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.n();
        }
    }

    public static class c implements Runnable {
        public final /* synthetic */ e a;
        public final /* synthetic */ ux0 b;

        public c(e eVar, ux0 ux0Var) {
            this.a = eVar;
            this.b = ux0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.m();
        }
    }

    public enum d {
        NOT_LOADED,
        LOADING,
        SUCCESS,
        ERROR
    }

    public interface e {
        void m();

        void n();
    }

    public static JSONObject a(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", TextUtils.join(",", new ArrayList(Arrays.asList(a))));
        GraphRequest graphRequestM = GraphRequest.m(str);
        graphRequestM.i = true;
        graphRequestM.e = bundle;
        return graphRequestM.d().b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map<java.lang.String, ux0>, java.util.concurrent.ConcurrentHashMap] */
    @Nullable
    public static ux0 b(String str) {
        if (str != null) {
            return (ux0) b.get(str);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map<java.lang.String, ux0>, java.util.concurrent.ConcurrentHashMap] */
    public static void c() {
        d dVar = d.ERROR;
        HashSet<uv1> hashSet = com.facebook.c.a;
        at3.d();
        Context context = com.facebook.c.i;
        at3.d();
        String str = com.facebook.c.c;
        if (us3.q(str)) {
            c.set(dVar);
            e();
            return;
        }
        if (b.containsKey(str)) {
            c.set(d.SUCCESS);
            e();
            return;
        }
        AtomicReference<d> atomicReference = c;
        d dVar2 = d.NOT_LOADED;
        d dVar3 = d.LOADING;
        if (atomicReference.compareAndSet(dVar2, dVar3) || atomicReference.compareAndSet(dVar, dVar3)) {
            com.facebook.c.b().execute(new a(context, String.format("com.facebook.internal.APP_SETTINGS.%s", str), str));
        } else {
            e();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016d  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map<java.lang.String, ux0>, java.util.concurrent.ConcurrentHashMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.ux0 d(java.lang.String r26, org.json.JSONObject r27) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vx0.d(java.lang.String, org.json.JSONObject):ux0");
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.Map<java.lang.String, ux0>, java.util.concurrent.ConcurrentHashMap] */
    public static synchronized void e() {
        d dVar = c.get();
        if (!d.NOT_LOADED.equals(dVar) && !d.LOADING.equals(dVar)) {
            HashSet<uv1> hashSet = com.facebook.c.a;
            at3.d();
            ux0 ux0Var = (ux0) b.get(com.facebook.c.c);
            Handler handler = new Handler(Looper.getMainLooper());
            if (d.ERROR.equals(dVar)) {
                while (true) {
                    ConcurrentLinkedQueue<e> concurrentLinkedQueue = d;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    } else {
                        handler.post(new b(concurrentLinkedQueue.poll()));
                    }
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue<e> concurrentLinkedQueue2 = d;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    } else {
                        handler.post(new c(concurrentLinkedQueue2.poll(), ux0Var));
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map<java.lang.String, ux0>, java.util.concurrent.ConcurrentHashMap] */
    @Nullable
    public static ux0 f(String str, boolean z) {
        if (!z) {
            ?? r2 = b;
            if (r2.containsKey(str)) {
                return (ux0) r2.get(str);
            }
        }
        JSONObject jSONObjectA = a(str);
        if (jSONObjectA == null) {
            return null;
        }
        ux0 ux0VarD = d(str, jSONObjectA);
        at3.d();
        if (str.equals(com.facebook.c.c)) {
            c.set(d.SUCCESS);
            e();
        }
        return ux0VarD;
    }
}
