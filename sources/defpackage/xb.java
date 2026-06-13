package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.c;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class xb {
    public static ScheduledThreadPoolExecutor c;
    public static final Object d = new Object();
    public static String e;
    public static boolean f;
    public final String a;
    public final m0 b;

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            HashSet hashSet = new HashSet();
            Iterator it = mb.a.c().iterator();
            while (it.hasNext()) {
                hashSet.add(((m0) it.next()).b);
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                vx0.f((String) it2.next(), true);
            }
        }
    }

    public xb(Context context, String str) {
        this(us3.h(context), str);
    }

    public static void a() {
        synchronized (d) {
        }
    }

    public static void b() {
        synchronized (d) {
            if (c != null) {
                return;
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
            c = scheduledThreadPoolExecutor;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(new a(), 0L, 86400L, TimeUnit.SECONDS);
        }
    }

    public static void c(jb jbVar, m0 m0Var) {
        mb.b.execute(new pb(m0Var, jbVar));
        if (jbVar.b || f) {
            return;
        }
        if (jbVar.d.equals("fb_mobile_activate_app")) {
            f = true;
        } else {
            HashMap<String, String> map = sv1.c;
            c.g();
        }
    }

    public final void d(String str, Bundle bundle) {
        e(str, null, bundle, false, b2.b());
    }

    public final void e(String str, Double d2, Bundle bundle, boolean z, @Nullable UUID uuid) {
        if (str == null || str.isEmpty()) {
            return;
        }
        HashSet<uv1> hashSet = c.a;
        at3.d();
        if (tx0.b("app_events_killswitch", c.c, false)) {
            HashMap<String, String> map = sv1.c;
            c.g();
            return;
        }
        try {
            c(new jb(this.a, str, d2, bundle, z, b2.i == 0, uuid), this.b);
        } catch (FacebookException e2) {
            e2.toString();
            HashMap<String, String> map2 = sv1.c;
            c.g();
        } catch (JSONException e3) {
            e3.toString();
            HashMap<String, String> map3 = sv1.c;
            c.g();
        }
    }

    public xb(String str, String str2) {
        at3.d();
        this.a = str;
        AccessToken accessTokenC = AccessToken.c();
        if (accessTokenC != null && !accessTokenC.e() && (str2 == null || str2.equals(accessTokenC.h))) {
            String str3 = accessTokenC.e;
            HashSet<uv1> hashSet = c.a;
            at3.d();
            this.b = new m0(str3, c.c);
        } else {
            if (str2 == null) {
                at3.d();
                str2 = us3.k(c.i);
            }
            this.b = new m0(null, str2);
        }
        b();
    }
}
