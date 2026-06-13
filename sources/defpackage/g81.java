package defpackage;

import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class g81 extends nv1 {
    public UUID h;
    public hu0 i;

    @Override // defpackage.nv1, defpackage.b0, defpackage.p32
    public final void a(JSONObject jSONObject) throws JSONException {
        super.a(jSONObject);
        this.h = UUID.fromString(jSONObject.getString("id"));
        if (jSONObject.has("exception")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("exception");
            hu0 hu0Var = new hu0();
            hu0Var.a(jSONObject2);
            this.i = hu0Var;
        }
    }

    @Override // defpackage.nv1, defpackage.b0, defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        super.d(jSONStringer);
        jSONStringer.key("id").value(this.h);
        if (this.i != null) {
            jSONStringer.key("exception").object();
            this.i.d(jSONStringer);
            jSONStringer.endObject();
        }
    }

    @Override // defpackage.nv1, defpackage.b0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g81.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        g81 g81Var = (g81) obj;
        UUID uuid = this.h;
        if (uuid == null ? g81Var.h != null : !uuid.equals(g81Var.h)) {
            return false;
        }
        hu0 hu0Var = this.i;
        hu0 hu0Var2 = g81Var.i;
        return hu0Var != null ? hu0Var.equals(hu0Var2) : hu0Var2 == null;
    }

    @Override // defpackage.gv1
    public final String getType() {
        return "handledError";
    }

    @Override // defpackage.nv1, defpackage.b0
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        UUID uuid = this.h;
        int iHashCode2 = (iHashCode + (uuid != null ? uuid.hashCode() : 0)) * 31;
        hu0 hu0Var = this.i;
        return iHashCode2 + (hu0Var != null ? hu0Var.hashCode() : 0);
    }
}
