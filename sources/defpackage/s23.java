package defpackage;

import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class s23 implements p32 {
    public String a;
    public String b;
    public Long c;
    public UUID d;

    @Override // defpackage.p32
    public final void a(JSONObject jSONObject) {
        this.a = jSONObject.optString("libVer", null);
        this.b = jSONObject.optString("epoch", null);
        this.c = mm1.b(jSONObject, "seq");
        if (jSONObject.has("installId")) {
            this.d = UUID.fromString(jSONObject.getString("installId"));
        }
    }

    @Override // defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        mm1.d(jSONStringer, "libVer", this.a);
        mm1.d(jSONStringer, "epoch", this.b);
        mm1.d(jSONStringer, "seq", this.c);
        mm1.d(jSONStringer, "installId", this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s23.class != obj.getClass()) {
            return false;
        }
        s23 s23Var = (s23) obj;
        String str = this.a;
        if (str == null ? s23Var.a != null : !str.equals(s23Var.a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null ? s23Var.b != null : !str2.equals(s23Var.b)) {
            return false;
        }
        Long l = this.c;
        if (l == null ? s23Var.c != null : !l.equals(s23Var.c)) {
            return false;
        }
        UUID uuid = this.d;
        UUID uuid2 = s23Var.d;
        return uuid != null ? uuid.equals(uuid2) : uuid2 == null;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l != null ? l.hashCode() : 0)) * 31;
        UUID uuid = this.d;
        return iHashCode3 + (uuid != null ? uuid.hashCode() : 0);
    }
}
