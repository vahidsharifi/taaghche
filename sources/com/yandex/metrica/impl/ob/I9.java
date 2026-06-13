package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class I9 extends K9 {
    public static final Be A;
    public static final Be B;
    public static final Be C;
    public static final Be D;
    public static final Be E;
    public static final Be F;
    public static final Be G;

    @Deprecated
    public static final Be c = new Be("UUID", null);
    public static final Be d = new Be("UUID_RESULT", null);

    @Deprecated
    public static final Be e = new Be("DEVICE_ID", null);
    public static final Be f = new Be("DEVICE_ID_RESULT", null);

    @Deprecated
    public static final Be g = new Be("DEVICE_ID_HASH", null);
    public static final Be h = new Be("DEVICE_ID_HASH_RESULT", null);

    @Deprecated
    public static final Be i = new Be("AD_URL_GET", null);
    public static final Be j = new Be("AD_URL_GET_RESULT", null);

    @Deprecated
    public static final Be k = new Be("AD_URL_REPORT", null);
    public static final Be l = new Be("AD_URL_REPORT_RESULT", null);
    public static final Be m = new Be("CUSTOM_HOSTS", null);
    public static final Be n = new Be("SERVER_TIME_OFFSET", null);

    @Deprecated
    public static final Be o = new Be("CLIDS", null);
    public static final Be p = new Be("RESPONSE_CLIDS_RESULT", null);
    public static final Be q = new Be("CUSTOM_SDK_HOSTS", null);
    public static final Be r = new Be("CLIENT_CLIDS", null);
    public static final Be s = new Be("DEFERRED_DEEP_LINK_WAS_CHECKED", null);
    public static final Be t;
    public static final Be u;
    public static final Be v;
    public static final Be w;
    public static final Be x;
    public static final Be y;
    public static final Be z;

    static {
        new Be("DEPRECATED_NATIVE_CRASHES_CHECKED", null);
        t = new Be("API_LEVEL", null);
        u = new Be("ADS_REQUESTED_CONTEXT", null);
        v = new Be("CONTEXT_HISTORY", null);
        w = new Be("ACCESS_CONFIG", null);
        x = new Be("DIAGNOSTICS_CONFIGS_HOLDER", null);
        y = new Be("NEXT_STARTUP_TIME", null);
        z = new Be("LAST_UI_CONTEXT_ID", null);
        A = new Be("GAID", null);
        B = new Be("HOAID", null);
        C = new Be("YANDEX_ADV_ID", null);
        D = new Be("CLIENT_CLIDS_CHANGED_AFTER_LAST_IDENTIFIERS_UPDATE", null);
        E = new Be("SCREEN_INFO", null);
        F = new Be("SCREEN_SIZE_CHECKED_BY_DEPRECATED", null);
        G = new Be("FEATURES", null);
    }

    public I9(A8 a8) {
        super(a8);
    }

    @NonNull
    public I9 a(@Nullable C0391g1 c0391g1) {
        return a(j.a(), c0391g1);
    }

    public boolean b(boolean z2) {
        return a(D.a(), z2);
    }

    @NonNull
    public I9 c(@Nullable C0391g1 c0391g1) {
        return a(q.a(), c0391g1);
    }

    public long d(long j2) {
        return a(n.b(), j2);
    }

    @NonNull
    public I9 e(@Nullable C0391g1 c0391g1) {
        return a(f.a(), c0391g1);
    }

    @NonNull
    public C0391g1 f() {
        return i(j.a());
    }

    @NonNull
    public C0391g1 g() {
        return i(l.a());
    }

    @Deprecated
    public String h(String str) {
        return a(k.a(), (String) null);
    }

    public List<String> i() {
        String strA = a(m.a(), (String) null);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return Bm.c(strA);
    }

    @NonNull
    public C0391g1 j() {
        return i(q.a());
    }

    @NonNull
    public C0391g1 k() {
        return i(h.a());
    }

    @NonNull
    public C0391g1 l() {
        return i(f.a());
    }

    @Deprecated
    public String m(String str) {
        return a(g.a(), (String) null);
    }

    @NonNull
    public Ai n() {
        String strA = a(G.a(), (String) null);
        try {
            if (!TextUtils.isEmpty(strA)) {
                JSONObject jSONObject = new JSONObject(strA);
                return new Ai(Bm.a(jSONObject, "libSslEnabled", (Boolean) null), EnumC0341e1.a(Bm.b(jSONObject, "STATUS")), Bm.b(jSONObject, "ERROR_EXPLANATION"));
            }
        } catch (Throwable unused) {
        }
        return new Ai(null, EnumC0341e1.UNKNOWN, null);
    }

    @NonNull
    public C0391g1 o() {
        return i(A.a());
    }

    @NonNull
    public C0391g1 p() {
        return i(B.a());
    }

    @Deprecated
    public I9 q(String str) {
        return (I9) b(o.a(), str);
    }

    @NonNull
    public C0391g1 r() {
        return i(p.a());
    }

    @Deprecated
    public I9 s(String str) {
        return (I9) b(e.a(), str);
    }

    @Deprecated
    public I9 t(String str) {
        return (I9) b(c.a(), str);
    }

    @NonNull
    public C0391g1 u() {
        return i(d.a());
    }

    @NonNull
    public C0391g1 v() {
        return i(C.a());
    }

    public boolean w() {
        return a(s.a(), false);
    }

    public boolean x() {
        return a(F.a(), false);
    }

    public I9 y() {
        return (I9) b(s.a(), true);
    }

    public void z() {
        b(F.a(), true);
    }

    @NonNull
    public I9 a(@NonNull Ai ai) {
        String strA = G.a();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("libSslEnabled", ai.b()).put("STATUS", ai.c().a()).putOpt("ERROR_EXPLANATION", ai.a());
        } catch (Throwable unused) {
        }
        return (I9) b(strA, jSONObject.toString());
    }

    public long b(long j2) {
        return a(t.a(), j2);
    }

    public I9 c(boolean z2) {
        return (I9) b(u.a(), z2);
    }

    @NonNull
    public I9 d(@Nullable C0391g1 c0391g1) {
        return a(h.a(), c0391g1);
    }

    public I9 e(long j2) {
        return (I9) b(t.a(), j2);
    }

    @NonNull
    public I9 f(@Nullable C0391g1 c0391g1) {
        return a(A.a(), c0391g1);
    }

    @Deprecated
    public String g(String str) {
        return a(i.a(), (String) null);
    }

    @NonNull
    public I9 h(@Nullable C0391g1 c0391g1) {
        return a(p.a(), c0391g1);
    }

    @Deprecated
    public String j(String str) {
        return a(o.a(), (String) null);
    }

    @Nullable
    public String k(@Nullable String str) {
        return a(r.a(), (String) null);
    }

    @Deprecated
    public String l(String str) {
        return a(e.a(), (String) null);
    }

    @NonNull
    public C0248ab m() {
        C0248ab c0248abA = null;
        try {
            String strA = a(x.a(), (String) null);
            if (strA != null) {
                c0248abA = Bm.a(new JSONObject(strA));
            }
        } catch (Throwable unused) {
        }
        return c0248abA == null ? new C0248ab() : c0248abA;
    }

    @Deprecated
    public I9 o(String str) {
        return (I9) b(i.a(), str);
    }

    @Deprecated
    public I9 p(String str) {
        return (I9) b(k.a(), str);
    }

    @NonNull
    public long q() {
        return a(y.a(), 0L);
    }

    public I9 r(@Nullable String str) {
        return (I9) b(r.a(), str);
    }

    @Nullable
    public C0790w2 s() {
        return Bm.f(e(E.a()));
    }

    @Nullable
    public Ll t() {
        try {
            String strA = a(w.a(), (String) null);
            if (strA != null) {
                return Bm.c(new JSONObject(strA));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @NonNull
    public I9 b(@Nullable C0391g1 c0391g1) {
        return a(l.a(), c0391g1);
    }

    public long c(long j2) {
        return a(z.a(), j2);
    }

    public I9 d(boolean z2) {
        return (I9) b(D.a(), z2);
    }

    public I9 f(long j2) {
        return (I9) b(z.a(), j2);
    }

    @NonNull
    public I9 g(@Nullable C0391g1 c0391g1) {
        return a(B.a(), c0391g1);
    }

    public I9 h(long j2) {
        return (I9) b(n.a(), j2);
    }

    @NonNull
    public I9 i(@Nullable C0391g1 c0391g1) {
        return a(d.a(), c0391g1);
    }

    @NonNull
    public I9 j(@Nullable C0391g1 c0391g1) {
        return a(C.a(), c0391g1);
    }

    @NonNull
    private C0391g1 i(@NonNull String str) {
        C0391g1 c0391g1;
        String strA;
        try {
            strA = a(str, (String) null);
        } catch (Throwable unused) {
        }
        if (strA != null) {
            JSONObject jSONObject = new JSONObject(strA);
            c0391g1 = new C0391g1(Bm.b(jSONObject, "ID"), EnumC0341e1.a(Bm.b(jSONObject, "STATUS")), Bm.b(jSONObject, "ERROR_EXPLANATION"));
        } else {
            c0391g1 = null;
        }
        return c0391g1 == null ? new C0391g1(null, EnumC0341e1.UNKNOWN, "no identifier in preferences") : c0391g1;
    }

    public I9 b(List<String> list) {
        return (I9) b(m.a(), Bm.c(list));
    }

    @NonNull
    public I9 g(long j2) {
        return (I9) b(y.a(), j2);
    }

    @NonNull
    public List<String> h() {
        LinkedList linkedList = new LinkedList();
        List<String> listA = a(v.a(), linkedList);
        return listA == null ? linkedList : listA;
    }

    @Deprecated
    public String n(String str) {
        return a(c.a(), (String) null);
    }

    public boolean a(boolean z2) {
        return a(u.a(), z2);
    }

    public I9 a(@NonNull List<String> list) {
        return (I9) b(v.a(), list);
    }

    public I9 a(@Nullable Ll ll) {
        String string;
        if (ll != null) {
            try {
                string = Bm.a(ll).toString();
            } catch (Throwable unused) {
                string = null;
            }
        } else {
            string = null;
        }
        if (string != null) {
            b(w.a(), string);
        }
        return this;
    }

    public I9 a(@NonNull C0248ab c0248ab) {
        return (I9) b(x.a(), Bm.a(c0248ab).toString());
    }

    public void a(@Nullable C0790w2 c0790w2) {
        b(E.a(), Bm.a(c0790w2));
    }

    private I9 a(@NonNull String str, @Nullable C0391g1 c0391g1) {
        String string;
        if (c0391g1 != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("ID", c0391g1.a).put("STATUS", c0391g1.b.a()).put("ERROR_EXPLANATION", c0391g1.c);
                } catch (Throwable unused) {
                }
                string = jSONObject.toString();
            } catch (Throwable unused2) {
                string = null;
            }
        } else {
            string = null;
        }
        if (string != null) {
            b(str, string);
        }
        return this;
    }
}
