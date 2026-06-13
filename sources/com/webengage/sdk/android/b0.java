package com.webengage.sdk.android;

import android.content.Context;
import androidx.browser.customtabs.CustomTabsCallback;
import com.webengage.sdk.android.utils.WebEngageConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public class b0 {
    public Context a;
    public f b;

    public b0(f fVar, Context context) {
        this.b = fVar;
        this.a = context.getApplicationContext();
    }

    public void a() {
        HashMap map = new HashMap();
        map.put("session_type", "background");
        try {
            e0.a(this.a).a(g0.b, k.b("visitor_new_session", map, null, null, this.a));
        } catch (Exception e) {
            try {
                e0.a(this.a).a(g0.g, e);
            } catch (Exception unused) {
            }
        }
    }

    public void a(long j) {
        HashMap map = new HashMap();
        map.put("time_spent", Long.valueOf(j));
        try {
            e0.a(this.a).a(g0.b, k.b("user_increment", map, null, null, this.a));
        } catch (Exception e) {
            try {
                e0.a(this.a).a(g0.g, e);
            } catch (Exception unused) {
            }
        }
    }

    public void b() {
        HashMap map = new HashMap();
        map.put("session_type", CustomTabsCallback.ONLINE_EXTRAS_KEY);
        try {
            e0.a(this.a).a(g0.b, k.b("visitor_new_session", map, null, null, this.a));
            i.a(this.a).onNewSessionStarted();
        } catch (Exception e) {
            try {
                e0.a(this.a).a(g0.g, e);
            } catch (Exception unused) {
            }
        }
    }

    public void c() {
        try {
            e0.a(this.a).a(g0.b, k.b("visitor_session_close", null, null, null, this.a));
        } catch (Exception e) {
            try {
                e0.a(this.a).a(g0.g, e);
            } catch (Exception unused) {
            }
        }
    }

    public void d() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(WebEngageConstant.c.PAGE_RULE);
        try {
            e0.a(this.a).a(g0.k, arrayList);
        } catch (Exception e) {
            try {
                e0.a(this.a).a(g0.g, e);
            } catch (Exception unused) {
            }
        }
    }

    public void e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(WebEngageConstant.c.SESSION_RULE);
        arrayList.add(WebEngageConstant.c.PAGE_RULE);
        try {
            e0.a(this.a).a(g0.k, arrayList);
        } catch (Exception e) {
            try {
                e0.a(this.a).a(g0.g, e);
            } catch (Exception unused) {
            }
        }
    }

    public void f() {
        this.b.l(new UUID(System.currentTimeMillis(), UUID.randomUUID().getLeastSignificantBits()).toString());
    }

    public void g() {
        WebEngage.startService(o.a(g0.b, k.b("visitor_session_close", null, null, null, this.a), this.a), this.a);
    }

    public void h() {
        HashMap map = new HashMap();
        map.put("session_type", "background");
        WebEngage.startService(o.a(g0.b, k.b("visitor_new_session", map, null, null, this.a), this.a), this.a);
    }
}
