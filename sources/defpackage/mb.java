package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.android.installreferrer.api.InstallReferrerClient;
import com.facebook.GraphRequest;
import com.facebook.c;
import defpackage.yb;
import io.adtrace.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class mb {
    public static ScheduledFuture c;
    public static volatile lb a = new lb();
    public static final ScheduledExecutorService b = Executors.newSingleThreadScheduledExecutor();
    public static final a d = new a();

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            mb.c = null;
            xb.a();
            mb.a(2);
        }
    }

    public static void a(int i) {
        gg2 gg2VarA = sb.a();
        lb lbVar = a;
        synchronized (lbVar) {
            for (m0 m0Var : gg2VarA.a.keySet()) {
                v83 v83VarB = lbVar.b(m0Var);
                Iterator<jb> it = gg2VarA.a.get(m0Var).iterator();
                while (it.hasNext()) {
                    v83VarB.a(it.next());
                }
            }
        }
        try {
            o11 o11VarB = b(i, a);
            if (o11VarB != null) {
                Intent intent = new Intent("com.facebook.sdk.APP_EVENTS_FLUSHED");
                intent.putExtra("com.facebook.sdk.APP_EVENTS_NUM_EVENTS_FLUSHED", o11VarB.a);
                intent.putExtra("com.facebook.sdk.APP_EVENTS_FLUSH_RESULT", o11VarB.b);
                at3.d();
                LocalBroadcastManager.getInstance(c.i).sendBroadcast(intent);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public static o11 b(int i, lb lbVar) {
        v83 v83Var;
        JSONObject jSONObject;
        int length;
        GraphRequest graphRequest;
        o11 o11Var = new o11();
        HashSet<uv1> hashSet = c.a;
        at3.d();
        boolean zD = c.d(c.i);
        ArrayList arrayList = new ArrayList();
        for (m0 m0Var : lbVar.c()) {
            synchronized (lbVar) {
                v83Var = (v83) ((HashMap) lbVar.a).get(m0Var);
            }
            String str = m0Var.b;
            ux0 ux0VarF = vx0.f(str, false);
            GraphRequest graphRequestN = GraphRequest.n(null, String.format("%s/activities", str), null, null);
            Bundle bundle = graphRequestN.e;
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putString("access_token", m0Var.a);
            synchronized (xb.d) {
            }
            wb wbVar = new wb();
            HashSet<uv1> hashSet2 = c.a;
            at3.d();
            if (!c.i.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false)) {
                at3.d();
                InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(c.i).build();
                installReferrerClientBuild.startConnection(new vi1(installReferrerClientBuild, wbVar));
            }
            at3.d();
            String string = c.i.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString(Constants.INSTALL_REFERRER, null);
            if (string != null) {
                bundle.putString(Constants.INSTALL_REFERRER, string);
            }
            graphRequestN.e = bundle;
            boolean z = ux0VarF != null ? ux0VarF.a : false;
            at3.d();
            Context context = c.i;
            synchronized (v83Var) {
                try {
                    int i2 = v83Var.c;
                    List<jb> list = v83Var.b;
                    if (nt0.a) {
                        Iterator<jb> it = list.iterator();
                        while (it.hasNext()) {
                            if (nt0.c.contains(it.next().d)) {
                                it.remove();
                            }
                        }
                    }
                    v83Var.b.addAll(v83Var.a);
                    v83Var.a.clear();
                    JSONArray jSONArray = new JSONArray();
                    for (jb jbVar : v83Var.b) {
                        if (!(jbVar.e == null ? true : jbVar.a().equals(jbVar.e))) {
                            jbVar.toString();
                            HashSet<uv1> hashSet3 = c.a;
                        } else if (z || !jbVar.b) {
                            jSONArray.put(jbVar.a);
                        }
                    }
                    if (jSONArray.length() == 0) {
                        length = 0;
                    } else {
                        try {
                            jSONObject = yb.a(yb.b.CUSTOM_APP_EVENTS, v83Var.d, v83Var.e, zD, context);
                            if (v83Var.c > 0) {
                                jSONObject.put("num_skipped_events", i2);
                            }
                        } catch (JSONException unused) {
                            jSONObject = new JSONObject();
                        }
                        graphRequestN.d = jSONObject;
                        Bundle bundle2 = graphRequestN.e;
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        String string2 = jSONArray.toString();
                        if (string2 != null) {
                            bundle2.putString("custom_events", string2);
                            graphRequestN.g = string2;
                        }
                        graphRequestN.e = bundle2;
                        length = jSONArray.length();
                    }
                } finally {
                }
            }
            if (length == 0) {
                graphRequest = null;
            } else {
                o11Var.a += length;
                graphRequestN.v(new qb(m0Var, graphRequestN, v83Var, o11Var));
                graphRequest = graphRequestN;
            }
            if (graphRequest != null) {
                arrayList.add(graphRequest);
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        l2.d(i);
        HashMap<String, String> map = sv1.c;
        c.g();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((GraphRequest) it2.next()).d();
        }
        return o11Var;
    }
}
