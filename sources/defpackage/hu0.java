package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class hu0 implements p32 {
    public String a;
    public String b;
    public String c;
    public List<he3> d;
    public List<hu0> e;
    public String f;
    public String g;

    @Override // defpackage.p32
    public final void a(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.a = jSONObject.optString("type", null);
        this.b = jSONObject.optString("message", null);
        this.c = jSONObject.optString("stackTrace", null);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("frames");
        if (jSONArrayOptJSONArray == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                he3 he3Var = new he3();
                he3Var.a(jSONObject2);
                arrayList.add(he3Var);
            }
        }
        this.d = arrayList;
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("innerExceptions");
        if (jSONArrayOptJSONArray2 == null) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList(jSONArrayOptJSONArray2.length());
            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i2);
                hu0 hu0Var = new hu0();
                hu0Var.a(jSONObject3);
                arrayList2.add(hu0Var);
            }
        }
        this.e = arrayList2;
        this.f = jSONObject.optString("wrapperSdkName", null);
        this.g = jSONObject.optString("minidumpFilePath", null);
    }

    @Override // defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        mm1.d(jSONStringer, "type", this.a);
        mm1.d(jSONStringer, "message", this.b);
        mm1.d(jSONStringer, "stackTrace", this.c);
        mm1.e(jSONStringer, "frames", this.d);
        mm1.e(jSONStringer, "innerExceptions", this.e);
        mm1.d(jSONStringer, "wrapperSdkName", this.f);
        mm1.d(jSONStringer, "minidumpFilePath", this.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hu0.class != obj.getClass()) {
            return false;
        }
        hu0 hu0Var = (hu0) obj;
        String str = this.a;
        if (str == null ? hu0Var.a != null : !str.equals(hu0Var.a)) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null ? hu0Var.b != null : !str2.equals(hu0Var.b)) {
            return false;
        }
        String str3 = this.c;
        if (str3 == null ? hu0Var.c != null : !str3.equals(hu0Var.c)) {
            return false;
        }
        List<he3> list = this.d;
        if (list == null ? hu0Var.d != null : !list.equals(hu0Var.d)) {
            return false;
        }
        List<hu0> list2 = this.e;
        if (list2 == null ? hu0Var.e != null : !list2.equals(hu0Var.e)) {
            return false;
        }
        String str4 = this.f;
        if (str4 == null ? hu0Var.f != null : !str4.equals(hu0Var.f)) {
            return false;
        }
        String str5 = this.g;
        String str6 = hu0Var.g;
        return str5 != null ? str5.equals(str6) : str6 == null;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<he3> list = this.d;
        int iHashCode4 = (iHashCode3 + (list != null ? list.hashCode() : 0)) * 31;
        List<hu0> list2 = this.e;
        int iHashCode5 = (iHashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.g;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }
}
