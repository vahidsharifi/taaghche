package defpackage;

import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b0 implements gv1 {
    public final Set<String> a = new LinkedHashSet();
    public Date b;
    public UUID c;
    public String d;
    public String e;
    public rk0 f;

    @Override // defpackage.p32
    public void a(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.getString("type").equals(getType())) {
            throw new JSONException("Invalid type");
        }
        this.b = lm1.a(jSONObject.getString(CrashlyticsController.FIREBASE_TIMESTAMP));
        if (jSONObject.has("sid")) {
            this.c = UUID.fromString(jSONObject.getString("sid"));
        }
        this.d = jSONObject.optString("distributionGroupId", null);
        this.e = jSONObject.optString(d92.COL_USER_ID, null);
        if (jSONObject.has("device")) {
            rk0 rk0Var = new rk0();
            rk0Var.a(jSONObject.getJSONObject("device"));
            this.f = rk0Var;
        }
    }

    @Override // defpackage.gv1
    public final synchronized void b(String str) {
        this.a.add(str);
    }

    @Override // defpackage.gv1
    public final synchronized Set<String> c() {
        return Collections.unmodifiableSet(this.a);
    }

    @Override // defpackage.p32
    public void d(JSONStringer jSONStringer) throws JSONException {
        mm1.d(jSONStringer, "type", getType());
        jSONStringer.key(CrashlyticsController.FIREBASE_TIMESTAMP).value(lm1.b(this.b));
        mm1.d(jSONStringer, "sid", this.c);
        mm1.d(jSONStringer, "distributionGroupId", this.d);
        mm1.d(jSONStringer, d92.COL_USER_ID, this.e);
        if (this.f != null) {
            jSONStringer.key("device").object();
            this.f.d(jSONStringer);
            jSONStringer.endObject();
        }
    }

    @Override // defpackage.gv1
    public final UUID e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (!this.a.equals(b0Var.a)) {
            return false;
        }
        Date date = this.b;
        if (date == null ? b0Var.b != null : !date.equals(b0Var.b)) {
            return false;
        }
        UUID uuid = this.c;
        if (uuid == null ? b0Var.c != null : !uuid.equals(b0Var.c)) {
            return false;
        }
        String str = this.d;
        if (str == null ? b0Var.d != null : !str.equals(b0Var.d)) {
            return false;
        }
        String str2 = this.e;
        if (str2 == null ? b0Var.e != null : !str2.equals(b0Var.e)) {
            return false;
        }
        rk0 rk0Var = this.f;
        rk0 rk0Var2 = b0Var.f;
        return rk0Var == null ? rk0Var2 == null : rk0Var.equals(rk0Var2);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Date date = this.b;
        int iHashCode2 = (iHashCode + (date != null ? date.hashCode() : 0)) * 31;
        UUID uuid = this.c;
        int iHashCode3 = (iHashCode2 + (uuid != null ? uuid.hashCode() : 0)) * 31;
        String str = this.d;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.e;
        int iHashCode5 = (iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31;
        rk0 rk0Var = this.f;
        return ((iHashCode5 + (rk0Var != null ? rk0Var.hashCode() : 0)) * 31) + 0;
    }
}
