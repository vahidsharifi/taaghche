package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.yandex.metrica.impl.ob.Bm;
import com.yandex.metrica.impl.ob.C0580ng;
import com.yandex.metrica.impl.ob.C0681ri;
import com.yandex.metrica.impl.ob.C0862yj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.xj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0832xj {

    @NonNull
    private final C0558mj a;

    @NonNull
    private final C0533lj b;

    @NonNull
    private final C0707sj c;

    @NonNull
    private final C0782vj d;

    @NonNull
    private final C0757uj e;

    @NonNull
    private final C0682rj f;

    @NonNull
    private final C0807wj g;

    @NonNull
    private final C0583nj h;

    @NonNull
    private final Aj i;

    @NonNull
    private final C0633pj j;

    @NonNull
    private final C0658qj k;

    @NonNull
    private final C0732tj l;

    @NonNull
    private final Ja m;

    @NonNull
    private final Cj n;

    @NonNull
    private final Bj o;

    @NonNull
    private final C0409gj p;

    @NonNull
    private final C0434hj q;

    @NonNull
    private final C0458ij r;

    @NonNull
    private final C0384fj s;

    @NonNull
    private final C0608oj t;

    @NonNull
    private final C0483jj u;

    @NonNull
    private final C0508kj v;

    @NonNull
    private final C0887zj w;

    public C0832xj() {
        this(new C0608oj());
    }

    public C0862yj a(byte[] bArr) {
        String strOptString;
        C0862yj c0862yj = new C0862yj();
        try {
            this.t.getClass();
            Bm.a aVar = new Bm.a(new String(bArr, "UTF-8"));
            JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("device_id");
            String strOptString2 = "";
            if (jSONObjectOptJSONObject != null) {
                strOptString2 = jSONObjectOptJSONObject.optString("hash");
                strOptString = jSONObjectOptJSONObject.optString("value");
            } else {
                strOptString = "";
            }
            c0862yj.d(strOptString);
            c0862yj.c(strOptString2);
            a(c0862yj, aVar);
            c0862yj.a(C0862yj.a.OK);
            return c0862yj;
        } catch (Throwable unused) {
            C0862yj c0862yj2 = new C0862yj();
            c0862yj2.a(C0862yj.a.BAD);
            return c0862yj2;
        }
    }

    @VisibleForTesting
    public C0832xj(@NonNull C0608oj c0608oj) {
        this(c0608oj, new C0558mj(), new C0533lj(), new C0707sj(), new C0782vj(), new C0757uj(), new C0682rj(), new C0807wj(), new C0583nj(), new Aj(), new C0633pj(), new C0658qj(), new C0732tj(), new Ja(), new Cj(), new Bj(), new C0434hj(), new C0458ij(), new C0409gj(), new C0384fj(), new C0483jj(), new C0508kj(), new C0887zj());
    }

    @VisibleForTesting
    public C0832xj(@NonNull C0608oj c0608oj, @NonNull C0558mj c0558mj, @NonNull C0533lj c0533lj, @NonNull C0707sj c0707sj, @NonNull C0782vj c0782vj, @NonNull C0757uj c0757uj, @NonNull C0682rj c0682rj, @NonNull C0807wj c0807wj, @NonNull C0583nj c0583nj, @NonNull Aj aj, @NonNull C0633pj c0633pj, @NonNull C0658qj c0658qj, @NonNull C0732tj c0732tj, @NonNull Ja ja, @NonNull Cj cj, @NonNull Bj bj, @NonNull C0434hj c0434hj, @NonNull C0458ij c0458ij, @NonNull C0409gj c0409gj, @NonNull C0384fj c0384fj, @NonNull C0483jj c0483jj, @NonNull C0508kj c0508kj, @NonNull C0887zj c0887zj) {
        this.a = c0558mj;
        this.b = c0533lj;
        this.c = c0707sj;
        this.d = c0782vj;
        this.e = c0757uj;
        this.f = c0682rj;
        this.g = c0807wj;
        this.h = c0583nj;
        this.i = aj;
        this.j = c0633pj;
        this.k = c0658qj;
        this.l = c0732tj;
        this.m = ja;
        this.n = cj;
        this.o = bj;
        this.q = c0434hj;
        this.r = c0458ij;
        this.p = c0409gj;
        this.s = c0384fj;
        this.t = c0608oj;
        this.u = c0483jj;
        this.v = c0508kj;
        this.w = c0887zj;
    }

    private void a(C0862yj c0862yj, Bm.a aVar) {
        long jOptLong;
        long jOptLong2;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3 = aVar.optJSONObject("queries");
        if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject3.optJSONObject("list")) != null) {
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("sdk_list");
            if (jSONObjectOptJSONObject4 != null) {
                c0862yj.h(jSONObjectOptJSONObject4.optString("url", null));
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject("host");
            if (jSONObjectOptJSONObject5 != null) {
                c0862yj.a(jSONObjectOptJSONObject5.optString("url", null));
            }
        }
        Object jSONObject = new JSONObject();
        try {
            jSONObject = aVar.get("distribution_customization");
        } catch (Throwable unused) {
        }
        JSONObject jSONObjectOptJSONObject6 = ((JSONObject) jSONObject).optJSONObject("clids");
        if (jSONObjectOptJSONObject6 != null) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject6.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject(next);
                if (jSONObjectOptJSONObject7 != null && jSONObjectOptJSONObject7.has("value")) {
                    map.put(next, jSONObjectOptJSONObject7.getString("value"));
                }
            }
            c0862yj.e(Bm.c(map));
        }
        JSONObject jSONObjectOptJSONObject8 = aVar.optJSONObject("locale");
        c0862yj.b((jSONObjectOptJSONObject8 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject8.optJSONObject("country")) == null || !jSONObjectOptJSONObject.optBoolean("reliable", false)) ? "" : jSONObjectOptJSONObject.optString("value", ""));
        JSONObject jSONObjectOptJSONObject9 = aVar.optJSONObject(NotificationCompat.MessagingStyle.Message.KEY_TIMESTAMP);
        if (jSONObjectOptJSONObject9 != null) {
            try {
                c0862yj.a(Long.valueOf(jSONObjectOptJSONObject9.getLong("max_valid_difference_seconds")));
            } catch (Throwable unused2) {
            }
        }
        C0580ng.r rVar = new C0580ng.r();
        JSONObject jSONObjectOptJSONObject10 = aVar.optJSONObject("stat_sending");
        if (jSONObjectOptJSONObject10 != null) {
            rVar.b = Bm.a(Bm.a(jSONObjectOptJSONObject10, "disabled_reporting_interval_seconds", (Long) null), TimeUnit.SECONDS, rVar.b);
        }
        c0862yj.a(this.m.a(rVar));
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectOptJSONObject11 = aVar.optJSONObject("mediascope_api_keys");
        if (jSONObjectOptJSONObject11 != null && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject11.optJSONArray("list")) != null) {
            for (int i = 0; i < jSONArrayOptJSONArray2.length(); i++) {
                try {
                    arrayList.add(jSONArrayOptJSONArray2.getString(i));
                } catch (Throwable unused3) {
                }
            }
        }
        c0862yj.d(arrayList);
        this.b.a(c0862yj, aVar);
        this.a.a(c0862yj, aVar);
        this.c.getClass();
        JSONObject jSONObjectOptJSONObject12 = aVar.optJSONObject("permissions");
        if (jSONObjectOptJSONObject12 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject12.optJSONArray("list")) != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject13 = jSONArrayOptJSONArray.optJSONObject(i2);
                if (jSONObjectOptJSONObject13 != null) {
                    String strOptString = jSONObjectOptJSONObject13.optString("name");
                    boolean zOptBoolean = jSONObjectOptJSONObject13.optBoolean("enabled");
                    if (TextUtils.isEmpty(strOptString)) {
                        c0862yj.a("", false);
                    } else {
                        c0862yj.a(strOptString, zOptBoolean);
                    }
                }
            }
        }
        this.d.a(c0862yj, aVar);
        this.e.getClass();
        C0580ng c0580ng = new C0580ng();
        JSONObject jSONObjectOptJSONObject14 = aVar.optJSONObject("retry_policy");
        int iOptInt = c0580ng.K;
        int iOptInt2 = c0580ng.L;
        if (jSONObjectOptJSONObject14 != null) {
            iOptInt = jSONObjectOptJSONObject14.optInt("max_interval_seconds", iOptInt);
            iOptInt2 = jSONObjectOptJSONObject14.optInt("exponential_multiplier", c0580ng.L);
        }
        c0862yj.a(new Fi(iOptInt, iOptInt2));
        this.f.getClass();
        if (c0862yj.e().c) {
            JSONObject jSONObjectOptJSONObject15 = aVar.optJSONObject("permissions_collecting");
            C0580ng.m mVar = new C0580ng.m();
            if (jSONObjectOptJSONObject15 != null) {
                jOptLong = jSONObjectOptJSONObject15.optLong("check_interval_seconds", mVar.b);
                jOptLong2 = jSONObjectOptJSONObject15.optLong("force_send_interval_seconds", mVar.c);
            } else {
                jOptLong = mVar.b;
                jOptLong2 = mVar.c;
            }
            c0862yj.a(new Di(jOptLong, jOptLong2));
        }
        this.g.a(c0862yj, aVar);
        this.h.a(c0862yj, aVar);
        this.j.a(c0862yj, aVar);
        this.k.getClass();
        if (c0862yj.e().i) {
            C0823xa c0823xa = new C0823xa();
            C0580ng.y yVar = new C0580ng.y();
            JSONObject jSONObjectOptJSONObject16 = aVar.optJSONObject("wakeup");
            if (jSONObjectOptJSONObject16 != null) {
                yVar.b = Bm.a(Bm.a(jSONObjectOptJSONObject16, "collection_duration_seconds", (Long) null), TimeUnit.SECONDS, yVar.b);
                yVar.c = Bm.a(jSONObjectOptJSONObject16, "aggressive_relaunch", yVar.c);
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject16.optJSONArray("collection_interval_ranges_seconds");
                C0580ng.y.a[] aVarArr = yVar.d;
                if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                    try {
                        aVarArr = new C0580ng.y.a[jSONArrayOptJSONArray3.length()];
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                            aVarArr[i3] = new C0580ng.y.a();
                            JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i3);
                            C0580ng.y.a aVar2 = aVarArr[i3];
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            aVar2.b = timeUnit.toMillis(jSONObject2.getLong("min"));
                            aVarArr[i3].c = timeUnit.toMillis(jSONObject2.getLong("max"));
                        }
                    } catch (Throwable unused4) {
                    }
                }
                yVar.d = aVarArr;
            }
            c0862yj.a(c0823xa.a(yVar));
        }
        this.l.a(c0862yj, aVar);
        this.n.a(c0862yj, aVar);
        c0862yj.b(this.o.a(aVar, "ui_event_sending", C0788w0.b()));
        c0862yj.c(this.o.a(aVar, "ui_raw_event_sending", C0788w0.b()));
        c0862yj.a(this.o.a(aVar, "ui_collecting_for_bridge", C0788w0.a()));
        this.p.a(c0862yj, aVar);
        c0862yj.a(this.i.a(aVar, "throttling"));
        c0862yj.a(this.q.a(aVar));
        this.r.a(c0862yj, aVar);
        this.s.getClass();
        JSONObject jSONObjectOptJSONObject17 = aVar.optJSONObject("attribution");
        if (jSONObjectOptJSONObject17 != null) {
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject17.optJSONArray("deeplink_conditions");
            if (jSONArrayOptJSONArray4 != null) {
                for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                    JSONObject jSONObjectOptJSONObject18 = jSONArrayOptJSONArray4.optJSONObject(i4);
                    String strOptString2 = jSONObjectOptJSONObject18.optString("key", null);
                    if (!TextUtils.isEmpty(strOptString2)) {
                        String strOptString3 = jSONObjectOptJSONObject18.optString("value", null);
                        arrayList2.add(new Pair(strOptString2, strOptString3 == null ? null : new C0681ri.a(strOptString3)));
                    }
                }
            }
            c0862yj.a(new C0681ri(arrayList2));
        }
        this.u.a(c0862yj, aVar);
        if (c0862yj.e().x) {
            this.v.a(c0862yj, aVar);
        }
        this.w.a(c0862yj, aVar);
    }
}
