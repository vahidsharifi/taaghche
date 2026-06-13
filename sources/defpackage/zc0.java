package defpackage;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class zc0 implements p32 {
    public final JSONObject a = new JSONObject();

    @Override // defpackage.p32
    public final void a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayNames = jSONObject.names();
        if (jSONArrayNames != null) {
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                String string = jSONArrayNames.getString(i);
                this.a.put(string, jSONObject.get(string));
            }
        }
    }

    @Override // defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        mm1.d(jSONStringer, "baseType", this.a.optString("baseType", null));
        mm1.d(jSONStringer, "baseData", this.a.optJSONObject("baseData"));
        JSONArray jSONArrayNames = this.a.names();
        if (jSONArrayNames != null) {
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                String string = jSONArrayNames.getString(i);
                if (!string.equals("baseType") && !string.equals("baseData")) {
                    jSONStringer.key(string).value(this.a.get(string));
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zc0.class != obj.getClass()) {
            return false;
        }
        return this.a.toString().equals(((zc0) obj).a.toString());
    }

    public final int hashCode() {
        return this.a.toString().hashCode();
    }
}
