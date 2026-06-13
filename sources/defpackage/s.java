package defpackage;

import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import java.util.Date;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s extends b0 {
    public UUID g;
    public Integer h;
    public String i;
    public Integer j;
    public String k;
    public Long l;
    public String m;
    public Boolean n;
    public Date o;
    public String p;

    @Override // defpackage.b0, defpackage.p32
    public void a(JSONObject jSONObject) throws JSONException {
        super.a(jSONObject);
        this.g = UUID.fromString(jSONObject.getString("id"));
        this.h = mm1.a(jSONObject, "processId");
        this.i = jSONObject.optString("processName", null);
        this.j = mm1.a(jSONObject, "parentProcessId");
        this.k = jSONObject.optString("parentProcessName", null);
        this.l = mm1.b(jSONObject, "errorThreadId");
        this.m = jSONObject.optString("errorThreadName", null);
        this.n = jSONObject.has(CrashlyticsController.FIREBASE_CRASH_TYPE) ? Boolean.valueOf(jSONObject.getBoolean(CrashlyticsController.FIREBASE_CRASH_TYPE)) : null;
        this.o = lm1.a(jSONObject.getString("appLaunchTimestamp"));
        this.p = jSONObject.optString("architecture", null);
    }

    @Override // defpackage.b0, defpackage.p32
    public void d(JSONStringer jSONStringer) throws JSONException {
        super.d(jSONStringer);
        mm1.d(jSONStringer, "id", this.g);
        mm1.d(jSONStringer, "processId", this.h);
        mm1.d(jSONStringer, "processName", this.i);
        mm1.d(jSONStringer, "parentProcessId", this.j);
        mm1.d(jSONStringer, "parentProcessName", this.k);
        mm1.d(jSONStringer, "errorThreadId", this.l);
        mm1.d(jSONStringer, "errorThreadName", this.m);
        mm1.d(jSONStringer, CrashlyticsController.FIREBASE_CRASH_TYPE, this.n);
        mm1.d(jSONStringer, "appLaunchTimestamp", lm1.b(this.o));
        mm1.d(jSONStringer, "architecture", this.p);
    }

    @Override // defpackage.b0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        s sVar = (s) obj;
        UUID uuid = this.g;
        if (uuid == null ? sVar.g != null : !uuid.equals(sVar.g)) {
            return false;
        }
        Integer num = this.h;
        if (num == null ? sVar.h != null : !num.equals(sVar.h)) {
            return false;
        }
        String str = this.i;
        if (str == null ? sVar.i != null : !str.equals(sVar.i)) {
            return false;
        }
        Integer num2 = this.j;
        if (num2 == null ? sVar.j != null : !num2.equals(sVar.j)) {
            return false;
        }
        String str2 = this.k;
        if (str2 == null ? sVar.k != null : !str2.equals(sVar.k)) {
            return false;
        }
        Long l = this.l;
        if (l == null ? sVar.l != null : !l.equals(sVar.l)) {
            return false;
        }
        String str3 = this.m;
        if (str3 == null ? sVar.m != null : !str3.equals(sVar.m)) {
            return false;
        }
        Boolean bool = this.n;
        if (bool == null ? sVar.n != null : !bool.equals(sVar.n)) {
            return false;
        }
        Date date = this.o;
        if (date == null ? sVar.o != null : !date.equals(sVar.o)) {
            return false;
        }
        String str4 = this.p;
        String str5 = sVar.p;
        return str4 != null ? str4.equals(str5) : str5 == null;
    }

    @Override // defpackage.b0
    public int hashCode() {
        int iHashCode = super.hashCode() * 31;
        UUID uuid = this.g;
        int iHashCode2 = (iHashCode + (uuid != null ? uuid.hashCode() : 0)) * 31;
        Integer num = this.h;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.i;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num2 = this.j;
        int iHashCode5 = (iHashCode4 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str2 = this.k;
        int iHashCode6 = (iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Long l = this.l;
        int iHashCode7 = (iHashCode6 + (l != null ? l.hashCode() : 0)) * 31;
        String str3 = this.m;
        int iHashCode8 = (iHashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.n;
        int iHashCode9 = (iHashCode8 + (bool != null ? bool.hashCode() : 0)) * 31;
        Date date = this.o;
        int iHashCode10 = (iHashCode9 + (date != null ? date.hashCode() : 0)) * 31;
        String str4 = this.p;
        return iHashCode10 + (str4 != null ? str4.hashCode() : 0);
    }
}
