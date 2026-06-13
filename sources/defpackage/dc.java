package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class dc implements p32 {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;

    @Override // defpackage.p32
    public final void a(JSONObject jSONObject) {
        this.a = jSONObject.optString("id", null);
        this.b = jSONObject.optString("ver", null);
        this.c = jSONObject.optString("name", null);
        this.d = jSONObject.optString("locale", null);
        this.e = jSONObject.optString(d92.COL_USER_ID, null);
    }

    @Override // defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        mm1.d(jSONStringer, "id", this.a);
        mm1.d(jSONStringer, "ver", this.b);
        mm1.d(jSONStringer, "name", this.c);
        mm1.d(jSONStringer, "locale", this.d);
        mm1.d(jSONStringer, d92.COL_USER_ID, this.e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dc.class != obj.getClass()) {
            return false;
        }
        dc dcVar = (dc) obj;
        String str = this.a;
        if (str == null ? dcVar.a != null : !str.equals(dcVar.a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null ? dcVar.b != null : !str2.equals(dcVar.b)) {
            return false;
        }
        String str3 = this.c;
        if (str3 == null ? dcVar.c != null : !str3.equals(dcVar.c)) {
            return false;
        }
        String str4 = this.d;
        if (str4 == null ? dcVar.d != null : !str4.equals(dcVar.d)) {
            return false;
        }
        String str5 = this.e;
        String str6 = dcVar.e;
        return str5 != null ? str5.equals(str6) : str6 == null;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
