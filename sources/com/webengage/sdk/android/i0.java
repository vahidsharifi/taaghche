package com.webengage.sdk.android;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.actions.database.r;
import com.webengage.sdk.android.utils.DataType;
import com.webengage.sdk.android.utils.Provider;
import io.adtrace.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class i0 implements h0 {
    public Context a;
    private ScheduledThreadPoolExecutor b = null;

    public class a implements Runnable {
        public final /* synthetic */ Analytics a;

        public a(Analytics analytics) {
            this.a = analytics;
        }

        @Override // java.lang.Runnable
        public void run() {
            long jB = this.a.a().b();
            r.b(false);
            this.a.b().a(jB);
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g0.values().length];
            a = iArr;
            try {
                iArr[g0.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[g0.h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[g0.i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[g0.c.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[g0.d.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[g0.n.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[g0.l.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[g0.m.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[g0.a.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[g0.o.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public i0(Context context) {
        this.a = null;
        this.a = context.getApplicationContext();
    }

    private void a(Analytics analytics) {
        String strDecode;
        if (analytics.a().b("webengage_volatile_prefs.txt").contains(Constants.REFERRER)) {
            try {
                strDecode = URLDecoder.decode(analytics.a().c(Constants.REFERRER), "UTF-8");
            } catch (UnsupportedEncodingException unused) {
                strDecode = "";
            }
            analytics.a().d(Constants.REFERRER);
            HashMap map = new HashMap();
            if (!strDecode.isEmpty()) {
                map.put(Constants.REFERRER, strDecode);
                map.putAll(new m().a(strDecode));
            }
            WebEngage.startService(o.a(g0.b, k.b("app_installed", map, null, null, this.a), this.a), this.a);
        }
    }

    private void a(l lVar) {
        String strD = lVar.d();
        Analytics analyticsA = c.a(this.a);
        if (strD != null) {
            if ("user_logged_out".equals(strD)) {
                if (DataHolder.get().B()) {
                    long jG = DataHolder.get().g();
                    if (jG != -1) {
                        DataHolder.get().a(System.currentTimeMillis());
                        analyticsA.c().a(System.currentTimeMillis() - jG);
                    }
                }
                analyticsA.c().c();
                analyticsA.a().i("");
                ((l0) k0.a(this.a, analyticsA)).a();
                String strD2 = analyticsA.a().d();
                com.webengage.sdk.android.actions.database.y yVarB = com.webengage.sdk.android.actions.database.y.b(this.a);
                if (strD2.isEmpty()) {
                    strD2 = analyticsA.a().g();
                }
                Map<String, Object> mapA = yVarB.a(strD2);
                if (mapA != null && mapA.size() > 0) {
                    DataHolder.get().c(mapA);
                }
                if (DataHolder.get().B()) {
                    analyticsA.c().b();
                } else {
                    analyticsA.c().a();
                }
                analyticsA.b().b();
                return;
            }
            if ("visitor_session_close".equals(strD)) {
                return;
            }
            if ("user_logged_in".equals(strD)) {
                analyticsA.b().e(System.currentTimeMillis() + 60000);
                return;
            }
            if ("notification_control_group".equals(strD)) {
                DataHolder.get().c(false);
                return;
            }
            if ("app_upgraded".equals(strD)) {
                HashMap map = new HashMap();
                String strH = analyticsA.a().h();
                if (!com.webengage.sdk.android.utils.l.c(strH)) {
                    map.put("gcm_regId", strH);
                    map.put("gcm_project_number", null);
                    map.put("provider", Provider.FCM.name());
                    WebEngage.startService(o.a(g0.b, k.b("gcm_registered", null, map, null, this.a), this.a), this.a);
                }
                HashMap map2 = new HashMap();
                String strP = analyticsA.a().p();
                if (!com.webengage.sdk.android.utils.l.c(strP)) {
                    map.put("gcm_regId", strP);
                    map.put("gcm_project_number", null);
                    map.put("provider", Provider.MI.name());
                    WebEngage.startService(o.a(g0.b, k.b("gcm_registered", null, map2, null, this.a), this.a), this.a);
                }
                HashMap map3 = new HashMap();
                String strE = analyticsA.a().e();
                if (com.webengage.sdk.android.utils.l.c(strE)) {
                    return;
                }
                map.put("gcm_regId", strE);
                map.put("gcm_project_number", null);
                map.put("provider", Provider.HW.name());
                WebEngage.startService(o.a(g0.b, k.b("gcm_registered", null, map3, null, this.a), this.a), this.a);
            }
        }
    }

    private void b(Analytics analytics) {
        int iO = analytics.a().o();
        PackageInfo packageInfoE = com.webengage.sdk.android.utils.l.e(this.a);
        if (packageInfoE != null) {
            int i = packageInfoE.versionCode;
            if (iO != -1 && iO != i) {
                HashMap map = new HashMap();
                map.put("app_version_code_old", Integer.valueOf(iO));
                map.put("app_version_code_new", Integer.valueOf(i));
                WebEngage.startService(o.a(g0.b, k.b("app_upgraded", null, map, null, this.a), this.a), this.a);
                i.a(this.a).onAppUpgraded(this.a, iO, i);
            }
            analytics.a().a(packageInfoE.versionCode);
        }
    }

    private boolean b(l lVar) {
        Map map;
        Map map2;
        String string;
        String str;
        a0 a0VarB;
        long jCurrentTimeMillis;
        String str2;
        String str3;
        String strD = lVar.d();
        Analytics analyticsA = c.a(this.a);
        if (strD == null) {
            return true;
        }
        if ("we_wk_activity_start".equals(strD)) {
            Map<String, Object> mapL = lVar.l();
            if (mapL != null && (str3 = (String) mapL.get("screen_path")) != null && str3.equals("com.webengage.sdk.android.actions.render.WebEngageActivity")) {
                return false;
            }
            String strJ = DataHolder.get().j();
            Map<String, Object> mapF = lVar.f();
            if (mapF == null || !mapF.containsKey("activity_count") || ((Number) mapF.get("activity_count")).intValue() != 1) {
                return true;
            }
            if (DataHolder.get().z() != null) {
                analyticsA.b().c(System.currentTimeMillis() + C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
            } else {
                analyticsA.b().c(System.currentTimeMillis() + 60000);
            }
            analyticsA.b().b(System.currentTimeMillis() + 120000);
            DataHolder.get().a(System.currentTimeMillis());
            if (DataHolder.get().C()) {
                DataHolder.get().b(false);
                if ("background".equals(strJ)) {
                }
                analyticsA.c().b();
                return true;
            }
            if (!"background".equals(strJ)) {
                return true;
            }
            analyticsA.c().c();
            analyticsA.c().b();
            return true;
        }
        Map map3 = null;
        if ("we_wk_activity_stop".equals(strD)) {
            Map<String, Object> mapL2 = lVar.l();
            if (mapL2 != null && (str2 = (String) mapL2.get("screen_path")) != null && str2.equals("com.webengage.sdk.android.actions.render.WebEngageActivity")) {
                return false;
            }
            Map<String, Object> mapF2 = lVar.f();
            if (mapF2 == null || !mapF2.containsKey("activity_count") || ((Number) mapF2.get("activity_count")).intValue() != 0) {
                return true;
            }
            long jG = DataHolder.get().g();
            if (jG != -1) {
                DataHolder.get().a(-1L);
                analyticsA.c().a(System.currentTimeMillis() - jG);
            }
            WebEngage.get().c((BroadcastReceiver) null);
            return true;
        }
        if ("visitor_new_session".equals(strD)) {
            analyticsA.b().b(DataHolder.get().t());
            String strG = analyticsA.a().d().isEmpty() ? analyticsA.a().g() : analyticsA.a().d();
            DataHolder.get().a(strG, com.webengage.sdk.android.actions.database.f.ANDROID);
            DataHolder.get().a(strG, com.webengage.sdk.android.actions.database.f.SCOPES);
            analyticsA.a().a((List<String>) null);
            for (com.webengage.sdk.android.actions.database.f fVar : com.webengage.sdk.android.actions.database.f.values()) {
                if (!fVar.a()) {
                    DataHolder.get().a(fVar.toString(), (Object) null);
                }
            }
            analyticsA.c().f();
            if (!CustomTabsCallback.ONLINE_EXTRAS_KEY.equals(lVar.l().get("session_type").toString())) {
                analyticsA.b().d(System.currentTimeMillis() + 21600000);
                return true;
            }
            try {
                e0.a(this.a).a(g0.d, null);
                e0.a(this.a).a(g0.l, null);
                e0.a(this.a).a(g0.m, null);
            } catch (Exception e) {
                try {
                    e0.a(this.a).a(g0.g, e);
                } catch (Exception unused) {
                }
            }
            if (DataHolder.get().z() != null) {
                a0VarB = analyticsA.b();
                jCurrentTimeMillis = System.currentTimeMillis() + C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;
            } else {
                a0VarB = analyticsA.b();
                jCurrentTimeMillis = System.currentTimeMillis() + 60000;
            }
            a0VarB.c(jCurrentTimeMillis);
            analyticsA.b().b(System.currentTimeMillis() + 120000);
            analyticsA.b().d(DataHolder.get().t());
            analyticsA.b().a(WorkRequest.MIN_BACKOFF_MILLIS);
            return true;
        }
        if ("visitor_session_close".equals(strD)) {
            return true;
        }
        if ("user_logged_in".equals(strD)) {
            String string2 = lVar.f().get("cuid").toString();
            if (!analyticsA.a().d().equals(string2)) {
                if (!analyticsA.a().d().equals(string2) && !analyticsA.a().d().isEmpty()) {
                    try {
                        e0.a(this.a).a(g0.b, k.b("user_logged_out", null, null, null, this.a));
                    } catch (Exception e2) {
                        try {
                            e0.a(this.a).a(g0.g, e2);
                        } catch (Exception unused2) {
                        }
                    }
                }
                analyticsA.a().i(string2);
                return true;
            }
            str = "INVALID OPERATION: User: " + string2 + " is Already Logged-in";
        } else {
            if (!"user_logged_out".equals(strD)) {
                if ("we_wk_screen_navigated".equals(strD)) {
                    analyticsA.b().a(DataHolder.get().n());
                    analyticsA.b().c(DataHolder.get().n());
                    WeakReference<Activity> activity = analyticsA.getActivity();
                    if (activity == null || activity.get() == null) {
                        return true;
                    }
                    FragmentManager fragmentManager = activity.get().getFragmentManager();
                    Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("WebEngage");
                    if (fragmentFindFragmentByTag != null) {
                        try {
                            fragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
                        } catch (Exception unused3) {
                        }
                    }
                    try {
                        Map<String, Object> mapC = lVar.c();
                        Bundle extras = activity.get().getIntent().getExtras();
                        if (extras == null || (string = extras.getString("we_add_to_screen_data")) == null || !Boolean.valueOf(string).booleanValue()) {
                            return true;
                        }
                        if (mapC == null) {
                            mapC = new HashMap<>();
                        }
                        mapC.putAll((Map) DataType.cloneExternal(strD, com.webengage.sdk.android.utils.l.a(extras)));
                        activity.get().getIntent().removeExtra("we_add_to_screen_data");
                        lVar.a(mapC);
                        return true;
                    } catch (Exception unused4) {
                        return true;
                    }
                }
                if (!"user_update".equals(strD)) {
                    return true;
                }
                try {
                    Map<String, Object> mapL3 = lVar.l();
                    if (mapL3 != null && !mapL3.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(com.webengage.sdk.android.actions.database.f.USER.toString());
                        try {
                            map = (Map) DataHolder.get().a(arrayList);
                        } catch (Exception e3) {
                            Logger.e("WebEngage", "Exception while getting user-map from data-holder", e3);
                            map = null;
                        }
                        arrayList.clear();
                        arrayList.add(com.webengage.sdk.android.actions.database.f.ANDROID.toString());
                        try {
                            map2 = (Map) DataHolder.get().a(arrayList);
                        } catch (Exception e4) {
                            Logger.e("WebEngage", "Exception while getting android-map from data-holder", e4);
                            map2 = null;
                        }
                        for (Map.Entry<String, Object> entry : mapL3.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (n0.a(key) != null && (map == null || map.isEmpty() || !com.webengage.sdk.android.utils.l.a(map.get(key), value))) {
                                return true;
                            }
                            if (j0.a(key) && (map2 == null || map2.isEmpty() || !com.webengage.sdk.android.utils.l.a(map2.get(key), value))) {
                                return true;
                            }
                        }
                    }
                    Map<String, Object> mapC2 = lVar.c();
                    if (mapC2 != null && !mapC2.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(com.webengage.sdk.android.actions.database.f.ATTR.toString());
                        try {
                            map3 = (Map) DataHolder.get().a(arrayList2);
                        } catch (Exception e5) {
                            Logger.e("WebEngage", "Exception while getting attr-map from data-holder", e5);
                        }
                        for (Map.Entry<String, Object> entry2 : mapC2.entrySet()) {
                            if (map3 != null && !map3.isEmpty()) {
                                if (!com.webengage.sdk.android.utils.l.a(map3.get(entry2.getKey()), entry2.getValue())) {
                                    return true;
                                }
                            }
                            return true;
                        }
                    }
                    Logger.w("WebEngage", "User profile is up-to-date, hence not updating");
                    return false;
                } catch (Exception e6) {
                    Logger.e("WebEngage", "Exception while pre-analyzing user-update", e6);
                    return true;
                }
            }
            if (!analyticsA.a().d().isEmpty()) {
                return true;
            }
            str = "INVALID OPERATION: User Not Logged-in";
        }
        Logger.e("WebEngage", str);
        return false;
    }

    @Override // com.webengage.sdk.android.h0
    public void a(g0 g0Var, Object obj) {
        a0 a0VarB;
        long jCurrentTimeMillis;
        Analytics analyticsA = c.a(this.a);
        long j = 60000;
        switch (b.a[g0Var.ordinal()]) {
            case 1:
            case 2:
                l lVar = (l) obj;
                if ("system".equals(lVar.b())) {
                    a(lVar);
                    if (g0.b.equals(g0Var) && "background".equals(DataHolder.get().j())) {
                        WebEngage.get().c((BroadcastReceiver) null);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                analyticsA.c().d();
                return;
            case 4:
            default:
                return;
            case 5:
                if (DataHolder.get().B()) {
                    analyticsA.b().b(System.currentTimeMillis() + 120000);
                    return;
                }
                return;
            case 6:
                if (!DataHolder.get().B()) {
                    a0VarB = analyticsA.b();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    j = 10800000;
                } else if (DataHolder.get().z() != null) {
                    a0VarB = analyticsA.b();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    j = C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;
                } else {
                    a0VarB = analyticsA.b();
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                a0VarB.c(jCurrentTimeMillis + j);
                return;
            case 7:
                ArrayList arrayList = new ArrayList();
                arrayList.add(com.webengage.sdk.android.actions.database.f.USER.toString());
                arrayList.add("cuid");
                String str = (String) DataHolder.get().a(arrayList);
                if (!analyticsA.a().d().isEmpty() && ((str == null || str.isEmpty()) && DataHolder.get().B())) {
                    analyticsA.b().e(System.currentTimeMillis() + 60000);
                }
                break;
            case 8:
                break;
            case 9:
                analyticsA.c().e();
                try {
                    a(analyticsA);
                    b(analyticsA);
                    break;
                } catch (Exception e) {
                    Logger.e("WebEngage", "Exception while checking for app install and app upgrade events", e);
                }
                a0 a0VarB2 = analyticsA.b();
                if (a0VarB2.d()) {
                    return;
                }
                a0VarB2.a(analyticsA.a().b());
                return;
            case 10:
                analyticsA.a().a();
                if (this.b == null) {
                    this.b = new ScheduledThreadPoolExecutor(1);
                }
                this.b.schedule(new a(analyticsA), 30000L, TimeUnit.MILLISECONDS);
                return;
        }
        analyticsA.c().e();
    }

    @Override // com.webengage.sdk.android.h0
    public boolean b(g0 g0Var, Object obj) {
        Analytics analyticsA = c.a(this.a);
        if (analyticsA.a().f().isEmpty()) {
            String str = this.a.getPackageName() + "|" + com.webengage.sdk.android.utils.l.b(this.a);
            analyticsA.a().b(false);
            Logger.d("WebEngage", "preAnalyzeSystemEvent INTERFACE_ID: " + str);
            analyticsA.a().j(str);
        }
        int i = b.a[g0Var.ordinal()];
        if (i == 1 || i == 2) {
            l lVar = (l) obj;
            if ("system".equals(lVar.b())) {
                return b(lVar);
            }
        } else if (i == 4) {
            Bundle bundle = (Bundle) obj;
            if ("show_system_tray_notification".equalsIgnoreCase(bundle.getString("message_action"))) {
                String string = bundle.getString("message_data");
                JSONObject jSONObject = null;
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException e) {
                    Logger.e("WebEngage", "Exception while parsing push message_data for deduping", e);
                }
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("experimentId");
                    String strOptString2 = jSONObject.optString("identifier");
                    f fVarA = c.a(this.a).a();
                    Set<String> setL = fVarA.l();
                    if (setL != null && setL.contains(strOptString)) {
                        Logger.d("WebEngage", "Push {id: " + strOptString2 + ", experiment-id: " + strOptString + "} is already shown, hence not rendering.");
                        return false;
                    }
                    fVarA.g(strOptString);
                }
            }
        }
        return true;
    }
}
