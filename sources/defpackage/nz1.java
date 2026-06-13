package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class nz1 extends s {
    public hu0 q;
    public List<rk3> r;

    @Override // defpackage.s, defpackage.b0, defpackage.p32
    public final void a(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList;
        super.a(jSONObject);
        if (jSONObject.has("exception")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("exception");
            hu0 hu0Var = new hu0();
            hu0Var.a(jSONObject2);
            this.q = hu0Var;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("threads");
        if (jSONArrayOptJSONArray == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(jSONArrayOptJSONArray.length());
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i);
                rk3 rk3Var = new rk3();
                rk3Var.a(jSONObject3);
                arrayList2.add(rk3Var);
            }
            arrayList = arrayList2;
        }
        this.r = arrayList;
    }

    @Override // defpackage.s, defpackage.b0, defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        super.d(jSONStringer);
        if (this.q != null) {
            jSONStringer.key("exception").object();
            this.q.d(jSONStringer);
            jSONStringer.endObject();
        }
        mm1.e(jSONStringer, "threads", this.r);
    }

    @Override // defpackage.s, defpackage.b0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nz1.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        nz1 nz1Var = (nz1) obj;
        hu0 hu0Var = this.q;
        if (hu0Var == null ? nz1Var.q != null : !hu0Var.equals(nz1Var.q)) {
            return false;
        }
        List<rk3> list = this.r;
        List<rk3> list2 = nz1Var.r;
        return list != null ? list.equals(list2) : list2 == null;
    }

    @Override // defpackage.gv1
    public final String getType() {
        return "managedError";
    }

    @Override // defpackage.s, defpackage.b0
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        hu0 hu0Var = this.q;
        int iHashCode2 = (iHashCode + (hu0Var != null ? hu0Var.hashCode() : 0)) * 31;
        List<rk3> list = this.r;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }
}
