package defpackage;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class oe3 extends b0 {
    public List<String> g;

    @Override // defpackage.b0, defpackage.p32
    public final void a(JSONObject jSONObject) throws JSONException {
        super.a(jSONObject);
        this.g = mm1.c(jSONObject, "services");
    }

    @Override // defpackage.b0, defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        super.d(jSONStringer);
        mm1.f(jSONStringer, "services", this.g);
    }

    @Override // defpackage.b0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || oe3.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        List<String> list = this.g;
        List<String> list2 = ((oe3) obj).g;
        return list != null ? list.equals(list2) : list2 == null;
    }

    @Override // defpackage.gv1
    public final String getType() {
        return "startService";
    }

    @Override // defpackage.b0
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        List<String> list = this.g;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }
}
