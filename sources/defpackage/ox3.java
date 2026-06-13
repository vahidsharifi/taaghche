package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public class ox3 implements p32 {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;

    @Override // defpackage.p32
    public void a(JSONObject jSONObject) {
        this.a = jSONObject.optString("wrapperSdkVersion", null);
        this.b = jSONObject.optString("wrapperSdkName", null);
        this.c = jSONObject.optString("wrapperRuntimeVersion", null);
        this.d = jSONObject.optString("liveUpdateReleaseLabel", null);
        this.e = jSONObject.optString("liveUpdateDeploymentKey", null);
        this.f = jSONObject.optString("liveUpdatePackageHash", null);
    }

    @Override // defpackage.p32
    public void d(JSONStringer jSONStringer) throws JSONException {
        mm1.d(jSONStringer, "wrapperSdkVersion", this.a);
        mm1.d(jSONStringer, "wrapperSdkName", this.b);
        mm1.d(jSONStringer, "wrapperRuntimeVersion", this.c);
        mm1.d(jSONStringer, "liveUpdateReleaseLabel", this.d);
        mm1.d(jSONStringer, "liveUpdateDeploymentKey", this.e);
        mm1.d(jSONStringer, "liveUpdatePackageHash", this.f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ox3 ox3Var = (ox3) obj;
        String str = this.a;
        if (str == null ? ox3Var.a != null : !str.equals(ox3Var.a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null ? ox3Var.b != null : !str2.equals(ox3Var.b)) {
            return false;
        }
        String str3 = this.c;
        if (str3 == null ? ox3Var.c != null : !str3.equals(ox3Var.c)) {
            return false;
        }
        String str4 = this.d;
        if (str4 == null ? ox3Var.d != null : !str4.equals(ox3Var.d)) {
            return false;
        }
        String str5 = this.e;
        if (str5 == null ? ox3Var.e != null : !str5.equals(ox3Var.e)) {
            return false;
        }
        String str6 = this.f;
        String str7 = ox3Var.f;
        return str6 != null ? str6.equals(str7) : str7 == null;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }
}
