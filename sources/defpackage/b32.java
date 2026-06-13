package defpackage;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class b32 implements p32 {
    public JSONObject a = new JSONObject();

    @Override // defpackage.p32
    public final void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Override // defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        Iterator<String> itKeys = this.a.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONStringer.key(next).value(this.a.get(next));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b32.class != obj.getClass()) {
            return false;
        }
        return this.a.toString().equals(((b32) obj).a.toString());
    }

    public final int hashCode() {
        return this.a.toString().hashCode();
    }
}
