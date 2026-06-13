package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class ad2 implements p32 {
    public String a;
    public String b;

    @Override // defpackage.p32
    public final void a(JSONObject jSONObject) {
        this.a = jSONObject.optString("name", null);
        this.b = jSONObject.optString("ver", null);
    }

    @Override // defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        mm1.d(jSONStringer, "name", this.a);
        mm1.d(jSONStringer, "ver", this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ad2.class != obj.getClass()) {
            return false;
        }
        ad2 ad2Var = (ad2) obj;
        String str = this.a;
        if (str == null ? ad2Var.a != null : !str.equals(ad2Var.a)) {
            return false;
        }
        String str2 = this.b;
        String str3 = ad2Var.b;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
