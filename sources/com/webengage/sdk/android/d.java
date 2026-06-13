package com.webengage.sdk.android;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.Intent;
import com.google.android.exoplayer2.C;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.webengage.sdk.android.Analytics;
import com.webengage.sdk.android.actions.database.DataHolder;
import com.webengage.sdk.android.utils.DataType;
import defpackage.p12;
import io.adtrace.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
class d extends Analytics {
    public Context a;
    public f b;
    public WeakReference<Activity> c = null;
    public b0 d;
    public a0 e;
    public AtomicInteger f;

    public d(Context context, f fVar, b0 b0Var, a0 a0Var) {
        this.a = null;
        this.b = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.a = context.getApplicationContext();
        this.b = fVar;
        this.e = a0Var;
        this.d = b0Var;
        this.f = new AtomicInteger(0);
    }

    private boolean a(String str) {
        String str2;
        if (com.webengage.sdk.android.utils.l.b(str)) {
            str2 = "Event Name is Invalid";
        } else {
            if (!str.startsWith("we_")) {
                return true;
            }
            str2 = "Found prefix \"we_\" in event name : " + str;
        }
        Logger.e("WebEngage", str2);
        return false;
    }

    @Override // com.webengage.sdk.android.Analytics
    public f a() {
        return this.b;
    }

    @Override // com.webengage.sdk.android.Analytics
    public void a(Object obj) {
        WebEngage.startService(o.a(g0.b, obj, this.a), this.a);
    }

    @Override // com.webengage.sdk.android.Analytics
    public a0 b() {
        return this.e;
    }

    @Override // com.webengage.sdk.android.Analytics
    public void b(Object obj) {
        if (obj != null) {
            StringBuilder sbA = p12.a("Some error occurred : ");
            sbA.append(obj.toString());
            Logger.e("WebEngage", sbA.toString());
        }
        WebEngage.startService(o.a(g0.g, obj, this.a), this.a);
    }

    @Override // com.webengage.sdk.android.Analytics
    public b0 c() {
        return this.d;
    }

    @Override // com.webengage.sdk.android.Analytics
    public WeakReference<Activity> getActivity() {
        return this.c;
    }

    @Override // com.webengage.sdk.android.Analytics
    public void installed(Intent intent) {
        try {
            if (intent == null) {
                Logger.e("WebEngage", "Intent is Null");
                return;
            }
            if (this.b.q()) {
                return;
            }
            this.b.b(true);
            if (intent.hasExtra(Constants.REFERRER)) {
                this.b.a(Constants.REFERRER, intent.getStringExtra(Constants.REFERRER));
            } else {
                this.b.a(Constants.REFERRER, "");
            }
        } catch (Exception e) {
            b(e);
        }
    }

    @Override // com.webengage.sdk.android.Analytics
    public void screenNavigated(String str) {
        screenNavigated(str, null);
    }

    @Override // com.webengage.sdk.android.Analytics
    public void screenNavigated(String str, Map<String, ? extends Object> map) {
        try {
            Logger.d("WebEngage", "Screen navigated: " + str + " with data: " + map);
            HashMap map2 = new HashMap();
            map2.put(FirebaseAnalytics.Param.SCREEN_NAME, str);
            WebEngage.startService(o.a(g0.h, k.b("we_wk_screen_navigated", map2, map, null, this.a), this.a), this.a);
        } catch (Exception e) {
            b(e);
        }
    }

    @Override // com.webengage.sdk.android.Analytics
    public void setScreenData(Map<String, ? extends Object> map) {
        try {
            Logger.d("WebEngage", "Set screen data: " + map);
            ArrayList arrayList = new ArrayList();
            arrayList.add(com.webengage.sdk.android.actions.database.f.PAGE.toString());
            arrayList.add("custom");
            HashMap map2 = new HashMap();
            Map map3 = null;
            try {
                map3 = (Map) DataType.cloneExternal(map);
            } catch (Exception unused) {
            }
            map2.put("data", map3);
            map2.put("path", arrayList);
            WebEngage.startService(o.a(g0.i, map2, this.a), this.a);
        } catch (Exception e) {
            b(e);
        }
    }

    @Override // com.webengage.sdk.android.Analytics
    public void start(Activity activity) {
        try {
            this.e.a();
            int iIncrementAndGet = this.f.incrementAndGet();
            DataHolder.get().a(true);
            this.c = new WeakReference<>(activity);
            if (activity != null) {
                Logger.d("WebEngage", " Activity start: " + activity.getClass().getName());
                HashMap map = new HashMap();
                map.put("screen_path", activity.getClass().getName());
                if (activity.getTitle() != null) {
                    map.put("screen_title", activity.getTitle().toString());
                }
                HashMap map2 = new HashMap();
                map2.put("activity_count", Integer.valueOf(iIncrementAndGet));
                WebEngage.startService(o.a(g0.h, k.b("we_wk_activity_start", map, null, map2, this.a), this.a), this.a);
                if (WebEngage.get().getWebEngageConfig().getEveryActivityIsScreen()) {
                    screenNavigated(activity.getClass().getName());
                }
            }
        } catch (Exception e) {
            b(e);
        }
    }

    @Override // com.webengage.sdk.android.Analytics
    public void stop(Activity activity) {
        long j;
        if (activity != null) {
            try {
                Logger.d("WebEngage", " Activity stop: " + activity.getClass().getName());
                try {
                    FragmentManager fragmentManager = activity.getFragmentManager();
                    Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("WebEngage");
                    if (fragmentFindFragmentByTag != null) {
                        fragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
                    }
                } catch (Exception unused) {
                    Logger.e("WebEngage", "Unable to remove attached in-app fragment from stopped activity.");
                }
            } catch (Exception e) {
                b(e);
                return;
            }
        }
        int iDecrementAndGet = this.f.decrementAndGet();
        HashMap map = new HashMap();
        map.put("activity_count", Integer.valueOf(iDecrementAndGet));
        if (iDecrementAndGet == 0) {
            DataHolder.get().a(false);
            long j2 = a().j();
            if (j2 == -1) {
                j2 = WebEngage.get().getWebEngageConfig().getSessionDestroyTime();
            }
            if (j2 != -1) {
                if (j2 > 216000) {
                    j = 3600000;
                } else if (j2 >= 15) {
                    j = j2 * 1000;
                }
                Logger.d("WebEngage", "Visitor session timeout: " + j);
                this.e.d(System.currentTimeMillis() + j);
            }
            j = C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;
            Logger.d("WebEngage", "Visitor session timeout: " + j);
            this.e.d(System.currentTimeMillis() + j);
        }
        WebEngage.startService(o.a(g0.h, k.b("we_wk_activity_stop", null, null, map, this.a), this.a), this.a);
    }

    @Override // com.webengage.sdk.android.Analytics
    public void track(String str) {
        track(str, null, null);
    }

    @Override // com.webengage.sdk.android.Analytics
    public void track(String str, Analytics.Options options) {
        track(str, null, options);
    }

    @Override // com.webengage.sdk.android.Analytics
    public void track(String str, Map<String, ? extends Object> map) {
        track(str, map, null);
    }

    @Override // com.webengage.sdk.android.Analytics
    public void track(String str, Map<String, ?> map, Analytics.Options options) {
        if (a(str)) {
            a(k.a(str, null, map, options != null ? options.toMap() : null, this.a));
        }
    }
}
