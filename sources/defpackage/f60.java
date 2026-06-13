package defpackage;

import androidx.core.app.NotificationCompat;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f60 extends b0 {
    public String g;
    public String h;
    public Double i;
    public String j;
    public Long k;
    public String l;
    public nw0 m;
    public zc0 n;

    @Override // defpackage.b0, defpackage.p32
    public final void a(JSONObject jSONObject) throws JSONException {
        this.g = jSONObject.getString("ver");
        this.h = jSONObject.getString("name");
        this.b = lm1.a(jSONObject.getString(NotificationCompat.MessagingStyle.Message.KEY_TIMESTAMP));
        if (jSONObject.has("popSample")) {
            this.i = Double.valueOf(jSONObject.getDouble("popSample"));
        }
        this.j = jSONObject.optString("iKey", null);
        this.k = mm1.b(jSONObject, "flags");
        this.l = jSONObject.optString("cV", null);
        if (jSONObject.has("ext")) {
            nw0 nw0Var = new nw0();
            nw0Var.a(jSONObject.getJSONObject("ext"));
            this.m = nw0Var;
        }
        if (jSONObject.has("data")) {
            zc0 zc0Var = new zc0();
            zc0Var.a(jSONObject.getJSONObject("data"));
            this.n = zc0Var;
        }
    }

    @Override // defpackage.b0, defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        jSONStringer.key("ver").value(this.g);
        jSONStringer.key("name").value(this.h);
        jSONStringer.key(NotificationCompat.MessagingStyle.Message.KEY_TIMESTAMP).value(lm1.b(this.b));
        mm1.d(jSONStringer, "popSample", this.i);
        mm1.d(jSONStringer, "iKey", this.j);
        mm1.d(jSONStringer, "flags", this.k);
        mm1.d(jSONStringer, "cV", this.l);
        if (this.m != null) {
            jSONStringer.key("ext").object();
            this.m.d(jSONStringer);
            jSONStringer.endObject();
        }
        if (this.n != null) {
            jSONStringer.key("data").object();
            this.n.d(jSONStringer);
            jSONStringer.endObject();
        }
    }

    @Override // defpackage.b0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f60.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        f60 f60Var = (f60) obj;
        String str = this.g;
        if (str == null ? f60Var.g != null : !str.equals(f60Var.g)) {
            return false;
        }
        String str2 = this.h;
        if (str2 == null ? f60Var.h != null : !str2.equals(f60Var.h)) {
            return false;
        }
        Double d = this.i;
        if (d == null ? f60Var.i != null : !d.equals(f60Var.i)) {
            return false;
        }
        String str3 = this.j;
        if (str3 == null ? f60Var.j != null : !str3.equals(f60Var.j)) {
            return false;
        }
        Long l = this.k;
        if (l == null ? f60Var.k != null : !l.equals(f60Var.k)) {
            return false;
        }
        String str4 = this.l;
        if (str4 == null ? f60Var.l != null : !str4.equals(f60Var.l)) {
            return false;
        }
        nw0 nw0Var = this.m;
        if (nw0Var == null ? f60Var.m != null : !nw0Var.equals(f60Var.m)) {
            return false;
        }
        zc0 zc0Var = this.n;
        zc0 zc0Var2 = f60Var.n;
        return zc0Var != null ? zc0Var.equals(zc0Var2) : zc0Var2 == null;
    }

    @Override // defpackage.b0
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        String str = this.g;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.h;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Double d = this.i;
        int iHashCode4 = (iHashCode3 + (d != null ? d.hashCode() : 0)) * 31;
        String str3 = this.j;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Long l = this.k;
        int iHashCode6 = (iHashCode5 + (l != null ? l.hashCode() : 0)) * 31;
        String str4 = this.l;
        int iHashCode7 = (iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        nw0 nw0Var = this.m;
        int iHashCode8 = (iHashCode7 + (nw0Var != null ? nw0Var.hashCode() : 0)) * 31;
        zc0 zc0Var = this.n;
        return iHashCode8 + (zc0Var != null ? zc0Var.hashCode() : 0);
    }
}
