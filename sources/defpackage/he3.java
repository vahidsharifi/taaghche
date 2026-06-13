package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class he3 implements p32 {
    public String a;
    public String b;
    public Integer c;
    public String d;

    @Override // defpackage.p32
    public final void a(JSONObject jSONObject) {
        this.a = jSONObject.optString("className", null);
        this.b = jSONObject.optString("methodName", null);
        this.c = mm1.a(jSONObject, "lineNumber");
        this.d = jSONObject.optString("fileName", null);
    }

    @Override // defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        mm1.d(jSONStringer, "className", this.a);
        mm1.d(jSONStringer, "methodName", this.b);
        mm1.d(jSONStringer, "lineNumber", this.c);
        mm1.d(jSONStringer, "fileName", this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || he3.class != obj.getClass()) {
            return false;
        }
        he3 he3Var = (he3) obj;
        String str = this.a;
        if (str == null ? he3Var.a != null : !str.equals(he3Var.a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null ? he3Var.b != null : !str2.equals(he3Var.b)) {
            return false;
        }
        Integer num = this.c;
        if (num == null ? he3Var.c != null : !num.equals(he3Var.c)) {
            return false;
        }
        String str3 = this.d;
        String str4 = he3Var.d;
        return str3 != null ? str3.equals(str4) : str4 == null;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        String str3 = this.d;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }
}
