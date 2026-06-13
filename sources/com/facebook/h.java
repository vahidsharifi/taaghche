package com.facebook;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import defpackage.at3;
import defpackage.b2;
import defpackage.ge;
import defpackage.us3;
import defpackage.uv1;
import defpackage.ux0;
import defpackage.vx0;
import defpackage.xb;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static AtomicBoolean a = new AtomicBoolean(false);
    public static AtomicBoolean b = new AtomicBoolean(false);
    public static b c = new b(true, "com.facebook.sdk.AutoInitEnabled");
    public static b d = new b(true, "com.facebook.sdk.AutoLogAppEventsEnabled");
    public static b e = new b(true, "com.facebook.sdk.AdvertiserIDCollectionEnabled");
    public static b f = new b(false, "auto_event_setup_enabled");
    public static SharedPreferences g;

    public static class a implements Runnable {
        public final /* synthetic */ long a;

        public a(long j) {
            this.a = j;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (h.e.a()) {
                HashSet<uv1> hashSet = c.a;
                at3.d();
                ux0 ux0VarF = vx0.f(c.c, false);
                if (ux0VarF != null && ux0VarF.g) {
                    at3.d();
                    ge geVarC = ge.c(c.i);
                    String strB = null;
                    if (geVarC != null && geVarC.b() != null) {
                        strB = geVarC.b();
                    }
                    if (strB != null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("advertiser_id", geVarC.b());
                        bundle.putString("fields", "auto_event_setup_enabled");
                        at3.d();
                        GraphRequest graphRequestM = GraphRequest.m(c.c);
                        graphRequestM.i = true;
                        graphRequestM.e = bundle;
                        JSONObject jSONObject = graphRequestM.d().b;
                        if (jSONObject != null) {
                            h.f.b = Boolean.valueOf(jSONObject.optBoolean("auto_event_setup_enabled", false));
                            b bVar = h.f;
                            bVar.d = this.a;
                            h.g(bVar);
                        }
                    }
                }
            }
            h.b.set(false);
        }
    }

    public static class b {
        public String a;
        public Boolean b;
        public boolean c;
        public long d;

        public b(boolean z, String str) {
            this.c = z;
            this.a = str;
        }

        public final boolean a() {
            Boolean bool = this.b;
            return bool == null ? this.c : bool.booleanValue();
        }
    }

    public static void a() {
        e(f);
        long jCurrentTimeMillis = System.currentTimeMillis();
        b bVar = f;
        if (bVar.b == null || jCurrentTimeMillis - bVar.d >= 604800000) {
            bVar.b = null;
            bVar.d = 0L;
            if (b.compareAndSet(false, true)) {
                c.b().execute(new a(jCurrentTimeMillis));
            }
        }
    }

    public static void b() {
        Bundle bundle;
        Bundle bundle2;
        if (c.f()) {
            if (a.compareAndSet(false, true)) {
                at3.d();
                g = c.i.getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                b[] bVarArr = {d, e, c};
                for (int i = 0; i < 3; i++) {
                    b bVar = bVarArr[i];
                    if (bVar == f) {
                        a();
                    } else if (bVar.b == null) {
                        e(bVar);
                        if (bVar.b == null) {
                            f();
                            try {
                                HashSet<uv1> hashSet = c.a;
                                at3.d();
                                Context context = c.i;
                                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                                if (applicationInfo != null && (bundle2 = applicationInfo.metaData) != null && bundle2.containsKey(bVar.a)) {
                                    bVar.b = Boolean.valueOf(applicationInfo.metaData.getBoolean(bVar.a, bVar.c));
                                }
                            } catch (PackageManager.NameNotFoundException unused) {
                                HashSet<uv1> hashSet2 = c.a;
                            }
                        }
                    } else {
                        g(bVar);
                    }
                }
                a();
                try {
                    HashSet<uv1> hashSet3 = c.a;
                    at3.d();
                    Context context2 = c.i;
                    ApplicationInfo applicationInfo2 = context2.getPackageManager().getApplicationInfo(context2.getPackageName(), 128);
                    if (applicationInfo2 != null && (bundle = applicationInfo2.metaData) != null) {
                        bundle.containsKey("com.facebook.sdk.AutoLogAppEventsEnabled");
                        applicationInfo2.metaData.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled");
                        b();
                        e.a();
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                d();
            }
        }
    }

    public static void c() {
        Bundle bundle;
        try {
            HashSet<uv1> hashSet = c.a;
            at3.d();
            Context context = c.i;
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || !bundle.getBoolean("com.facebook.sdk.AutoAppLinkEnabled", false)) {
                return;
            }
            xb xbVar = new xb(context, (String) null);
            Bundle bundle2 = new Bundle();
            if (!us3.p()) {
                bundle2.putString("SchemeWarning", "You haven't set the Auto App Link URL scheme: fb<YOUR APP ID> in AndroidManifest");
            }
            if (c.a()) {
                xbVar.d("fb_auto_applink", bundle2);
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static void d() {
        int i;
        ApplicationInfo applicationInfo;
        if (a.get() && c.f()) {
            at3.d();
            Context context = c.i;
            int i2 = 0;
            int i3 = ((c.a() ? 1 : 0) << 0) | 0 | ((d.a() ? 1 : 0) << 1) | ((e.a() ? 1 : 0) << 2);
            int i4 = g.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
            if (i4 != i3) {
                g.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i3).commit();
                try {
                    applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (applicationInfo == null || applicationInfo.metaData == null) {
                    i = 0;
                } else {
                    String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled"};
                    boolean[] zArr = {true, true, true};
                    int i5 = 0;
                    i = 0;
                    for (int i6 = 0; i6 < 3; i6++) {
                        try {
                            i5 |= (applicationInfo.metaData.containsKey(strArr[i6]) ? 1 : 0) << i6;
                            i |= (applicationInfo.metaData.getBoolean(strArr[i6], zArr[i6]) ? 1 : 0) << i6;
                        } catch (PackageManager.NameNotFoundException unused2) {
                        }
                    }
                    i2 = i5;
                }
                xb xbVar = new xb(context, (String) null);
                Bundle bundle = new Bundle();
                bundle.putInt("usage", i2);
                bundle.putInt("initial", i);
                bundle.putInt("previous", i4);
                bundle.putInt("current", i3);
                if (c.a()) {
                    xbVar.e("fb_sdk_settings_changed", null, bundle, true, b2.b());
                }
            }
        }
    }

    public static void e(b bVar) {
        f();
        try {
            String string = g.getString(bVar.a, "");
            if (string.isEmpty()) {
                return;
            }
            JSONObject jSONObject = new JSONObject(string);
            bVar.b = Boolean.valueOf(jSONObject.getBoolean("value"));
            bVar.d = jSONObject.getLong("last_timestamp");
        } catch (JSONException unused) {
            HashSet<uv1> hashSet = c.a;
        }
    }

    public static void f() {
        if (!a.get()) {
            throw new FacebookSdkNotInitializedException("The UserSettingManager has not been initialized successfully");
        }
    }

    public static void g(b bVar) {
        f();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", bVar.b);
            jSONObject.put("last_timestamp", bVar.d);
            g.edit().putString(bVar.a, jSONObject.toString()).commit();
            d();
        } catch (Exception unused) {
            HashSet<uv1> hashSet = c.a;
        }
    }
}
