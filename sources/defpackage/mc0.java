package defpackage;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class mc0 extends b0 {
    public Map<String, Object> g;

    @Override // defpackage.b0, defpackage.p32
    public final void a(JSONObject jSONObject) throws JSONException {
        Object string;
        super.a(jSONObject);
        JSONArray jSONArray = jSONObject.getJSONArray("properties");
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            String string2 = jSONObject2.getString("name");
            String string3 = jSONObject2.getString("type");
            if (string3.equals("clear")) {
                string = null;
            } else if (string3.equals("boolean")) {
                string = Boolean.valueOf(jSONObject2.getBoolean("value"));
            } else if (string3.equals("number")) {
                string = jSONObject2.get("value");
                if (!(string instanceof Number)) {
                    throw new JSONException("Invalid value type");
                }
            } else if (string3.equals("dateTime")) {
                string = lm1.a(jSONObject2.getString("value"));
            } else {
                if (!string3.equals("string")) {
                    throw new JSONException("Invalid value type");
                }
                string = jSONObject2.getString("value");
            }
            map.put(string2, string);
        }
        this.g = map;
    }

    @Override // defpackage.b0, defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        super.d(jSONStringer);
        Map<String, Object> map = this.g;
        if (map == null) {
            throw new JSONException("Properties cannot be null");
        }
        jSONStringer.key("properties").array();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            jSONStringer.object();
            mm1.d(jSONStringer, "name", entry.getKey());
            Object value = entry.getValue();
            if (value == null) {
                mm1.d(jSONStringer, "type", "clear");
            } else if (value instanceof Boolean) {
                mm1.d(jSONStringer, "type", "boolean");
                mm1.d(jSONStringer, "value", value);
            } else if (value instanceof Number) {
                mm1.d(jSONStringer, "type", "number");
                mm1.d(jSONStringer, "value", value);
            } else if (value instanceof Date) {
                mm1.d(jSONStringer, "type", "dateTime");
                mm1.d(jSONStringer, "value", lm1.b((Date) value));
            } else {
                if (!(value instanceof String)) {
                    throw new JSONException("Invalid value type");
                }
                mm1.d(jSONStringer, "type", "string");
                mm1.d(jSONStringer, "value", value);
            }
            jSONStringer.endObject();
        }
        jSONStringer.endArray();
    }

    @Override // defpackage.b0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mc0.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        Map<String, Object> map = this.g;
        Map<String, Object> map2 = ((mc0) obj).g;
        return map != null ? map.equals(map2) : map2 == null;
    }

    @Override // defpackage.gv1
    public final String getType() {
        return "customProperties";
    }

    @Override // defpackage.b0
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        Map<String, Object> map = this.g;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }
}
