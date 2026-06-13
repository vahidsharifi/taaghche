package defpackage;

import com.facebook.c;
import defpackage.mx0;
import defpackage.nt0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class cc implements mx0.a {
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList, java.util.List<nt0$a>] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList, java.util.List<nt0$a>] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.HashSet, java.util.Set<java.lang.String>] */
    @Override // mx0.a
    public final void a(boolean z) {
        ux0 ux0VarF;
        ArrayList arrayList;
        if (z) {
            nt0.a = true;
            synchronized (nt0.class) {
                try {
                    HashSet<uv1> hashSet = c.a;
                    at3.d();
                    ux0VarF = vx0.f(c.c, false);
                } catch (Exception unused) {
                }
                if (ux0VarF == null) {
                    return;
                }
                String str = ux0VarF.l;
                if (!str.isEmpty()) {
                    JSONObject jSONObject = new JSONObject(str);
                    nt0.b.clear();
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        if (jSONObject2 != null) {
                            if (jSONObject2.optBoolean("is_deprecated_event")) {
                                nt0.c.add(next);
                            } else {
                                JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("deprecated_param");
                                nt0.a aVar = new nt0.a(next, new ArrayList());
                                if (jSONArrayOptJSONArray != null) {
                                    try {
                                        arrayList = new ArrayList();
                                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                            arrayList.add(jSONArrayOptJSONArray.getString(i));
                                        }
                                    } catch (JSONException unused2) {
                                        arrayList = new ArrayList();
                                    }
                                    aVar.b = arrayList;
                                }
                                nt0.b.add(aVar);
                            }
                        }
                    }
                }
            }
        }
    }
}
