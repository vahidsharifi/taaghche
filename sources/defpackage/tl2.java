package defpackage;

import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class tl2 implements p32 {
    public List<String> a;
    public String b;
    public String c;

    @Override // defpackage.p32
    public final void a(JSONObject jSONObject) {
        this.a = mm1.c(jSONObject, "ticketKeys");
        this.b = jSONObject.optString("devMake", null);
        this.c = jSONObject.optString("devModel", null);
    }

    @Override // defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        mm1.f(jSONStringer, "ticketKeys", this.a);
        mm1.d(jSONStringer, "devMake", this.b);
        mm1.d(jSONStringer, "devModel", this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tl2.class != obj.getClass()) {
            return false;
        }
        tl2 tl2Var = (tl2) obj;
        List<String> list = this.a;
        if (list == null ? tl2Var.a != null : !list.equals(tl2Var.a)) {
            return false;
        }
        String str = this.b;
        if (str == null ? tl2Var.b != null : !str.equals(tl2Var.b)) {
            return false;
        }
        String str2 = this.c;
        String str3 = tl2Var.c;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public final int hashCode() {
        List<String> list = this.a;
        int iHashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
