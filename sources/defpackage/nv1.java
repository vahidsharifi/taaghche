package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nv1 extends b0 {
    public Map<String, String> g;

    @Override // defpackage.b0, defpackage.p32
    public void a(JSONObject jSONObject) throws JSONException {
        HashMap map;
        super.a(jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("properties");
        if (jSONObjectOptJSONObject == null) {
            map = null;
        } else {
            HashMap map2 = new HashMap(jSONObjectOptJSONObject.length());
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map2.put(next, jSONObjectOptJSONObject.getString(next));
            }
            map = map2;
        }
        this.g = map;
    }

    @Override // defpackage.b0, defpackage.p32
    public void d(JSONStringer jSONStringer) throws JSONException {
        super.d(jSONStringer);
        Map<String, String> map = this.g;
        if (map != null) {
            jSONStringer.key("properties").object();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONStringer.key(entry.getKey()).value(entry.getValue());
            }
            jSONStringer.endObject();
        }
    }

    @Override // defpackage.b0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        Map<String, String> map = this.g;
        Map<String, String> map2 = ((nv1) obj).g;
        return map != null ? map.equals(map2) : map2 == null;
    }

    @Override // defpackage.b0
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        Map<String, String> map = this.g;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }
}
