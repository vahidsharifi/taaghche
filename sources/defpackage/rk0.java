package defpackage;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class rk0 extends ox3 {
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public Integer n;
    public String o;
    public Integer p;
    public String q;
    public String r;
    public String s;
    public String t;
    public String u;
    public String v;

    @Override // defpackage.ox3, defpackage.p32
    public final void a(JSONObject jSONObject) {
        super.a(jSONObject);
        this.g = jSONObject.getString("sdkName");
        this.h = jSONObject.getString(RemoteConfigConstants.RequestFieldKey.SDK_VERSION);
        this.i = jSONObject.getString("model");
        this.j = jSONObject.getString("oemName");
        this.k = jSONObject.getString("osName");
        this.l = jSONObject.getString("osVersion");
        this.m = jSONObject.optString("osBuild", null);
        this.n = mm1.a(jSONObject, "osApiLevel");
        this.o = jSONObject.getString("locale");
        this.p = Integer.valueOf(jSONObject.getInt("timeZoneOffset"));
        this.q = jSONObject.getString("screenSize");
        this.r = jSONObject.getString(RemoteConfigConstants.RequestFieldKey.APP_VERSION);
        this.s = jSONObject.optString("carrierName", null);
        this.t = jSONObject.optString("carrierCountry", null);
        this.u = jSONObject.getString("appBuild");
        this.v = jSONObject.optString("appNamespace", null);
    }

    @Override // defpackage.ox3, defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        super.d(jSONStringer);
        jSONStringer.key("sdkName").value(this.g);
        jSONStringer.key(RemoteConfigConstants.RequestFieldKey.SDK_VERSION).value(this.h);
        jSONStringer.key("model").value(this.i);
        jSONStringer.key("oemName").value(this.j);
        jSONStringer.key("osName").value(this.k);
        jSONStringer.key("osVersion").value(this.l);
        mm1.d(jSONStringer, "osBuild", this.m);
        mm1.d(jSONStringer, "osApiLevel", this.n);
        jSONStringer.key("locale").value(this.o);
        jSONStringer.key("timeZoneOffset").value(this.p);
        jSONStringer.key("screenSize").value(this.q);
        jSONStringer.key(RemoteConfigConstants.RequestFieldKey.APP_VERSION).value(this.r);
        mm1.d(jSONStringer, "carrierName", this.s);
        mm1.d(jSONStringer, "carrierCountry", this.t);
        jSONStringer.key("appBuild").value(this.u);
        mm1.d(jSONStringer, "appNamespace", this.v);
    }

    @Override // defpackage.ox3
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rk0.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        rk0 rk0Var = (rk0) obj;
        String str = this.g;
        if (str == null ? rk0Var.g != null : !str.equals(rk0Var.g)) {
            return false;
        }
        String str2 = this.h;
        if (str2 == null ? rk0Var.h != null : !str2.equals(rk0Var.h)) {
            return false;
        }
        String str3 = this.i;
        if (str3 == null ? rk0Var.i != null : !str3.equals(rk0Var.i)) {
            return false;
        }
        String str4 = this.j;
        if (str4 == null ? rk0Var.j != null : !str4.equals(rk0Var.j)) {
            return false;
        }
        String str5 = this.k;
        if (str5 == null ? rk0Var.k != null : !str5.equals(rk0Var.k)) {
            return false;
        }
        String str6 = this.l;
        if (str6 == null ? rk0Var.l != null : !str6.equals(rk0Var.l)) {
            return false;
        }
        String str7 = this.m;
        if (str7 == null ? rk0Var.m != null : !str7.equals(rk0Var.m)) {
            return false;
        }
        Integer num = this.n;
        if (num == null ? rk0Var.n != null : !num.equals(rk0Var.n)) {
            return false;
        }
        String str8 = this.o;
        if (str8 == null ? rk0Var.o != null : !str8.equals(rk0Var.o)) {
            return false;
        }
        Integer num2 = this.p;
        if (num2 == null ? rk0Var.p != null : !num2.equals(rk0Var.p)) {
            return false;
        }
        String str9 = this.q;
        if (str9 == null ? rk0Var.q != null : !str9.equals(rk0Var.q)) {
            return false;
        }
        String str10 = this.r;
        if (str10 == null ? rk0Var.r != null : !str10.equals(rk0Var.r)) {
            return false;
        }
        String str11 = this.s;
        if (str11 == null ? rk0Var.s != null : !str11.equals(rk0Var.s)) {
            return false;
        }
        String str12 = this.t;
        if (str12 == null ? rk0Var.t != null : !str12.equals(rk0Var.t)) {
            return false;
        }
        String str13 = this.u;
        if (str13 == null ? rk0Var.u != null : !str13.equals(rk0Var.u)) {
            return false;
        }
        String str14 = this.v;
        String str15 = rk0Var.v;
        return str14 != null ? str14.equals(str15) : str15 == null;
    }

    @Override // defpackage.ox3
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.g;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.h;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.i;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.j;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.k;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.l;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.m;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Integer num = this.n;
        int iHashCode9 = (iHashCode8 + (num != null ? num.hashCode() : 0)) * 31;
        String str8 = this.o;
        int iHashCode10 = (iHashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31;
        Integer num2 = this.p;
        int iHashCode11 = (iHashCode10 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str9 = this.q;
        int iHashCode12 = (iHashCode11 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.r;
        int iHashCode13 = (iHashCode12 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.s;
        int iHashCode14 = (iHashCode13 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.t;
        int iHashCode15 = (iHashCode14 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.u;
        int iHashCode16 = (iHashCode15 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.v;
        return iHashCode16 + (str14 != null ? str14.hashCode() : 0);
    }
}
