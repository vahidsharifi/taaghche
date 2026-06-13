package defpackage;

import com.facebook.c;
import defpackage.mx0;
import defpackage.yx2;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ac implements mx0.a {
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList, java.util.List<yx2$a>] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.ArrayList, java.util.List<yx2$a>] */
    @Override // mx0.a
    public final void a(boolean z) {
        String str;
        if (z) {
            yx2.a = true;
            try {
                HashSet<uv1> hashSet = c.a;
                at3.d();
                ux0 ux0VarF = vx0.f(c.c, false);
                if (ux0VarF == null || (str = ux0VarF.l) == null || str.isEmpty()) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(str);
                yx2.b.clear();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2 != null) {
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("restrictive_param");
                        yx2.a aVar = new yx2.a(next, new HashMap());
                        if (jSONObjectOptJSONObject != null) {
                            HashMap map = new HashMap();
                            Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                String strOptString = jSONObjectOptJSONObject.optString(next2);
                                if (strOptString != null) {
                                    map.put(next2, strOptString);
                                }
                            }
                            aVar.b = map;
                            yx2.b.add(aVar);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }
}
