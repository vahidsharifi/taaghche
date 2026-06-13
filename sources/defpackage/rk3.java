package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class rk3 implements p32 {
    public long a;
    public String b;
    public List<he3> c;

    @Override // defpackage.p32
    public final void a(JSONObject jSONObject) throws JSONException {
        this.a = jSONObject.getLong("id");
        ArrayList arrayList = null;
        this.b = jSONObject.optString("name", null);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("frames");
        if (jSONArrayOptJSONArray != null) {
            arrayList = new ArrayList(jSONArrayOptJSONArray.length());
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                he3 he3Var = new he3();
                he3Var.a(jSONObject2);
                arrayList.add(he3Var);
            }
        }
        this.c = arrayList;
    }

    @Override // defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        mm1.d(jSONStringer, "id", Long.valueOf(this.a));
        mm1.d(jSONStringer, "name", this.b);
        mm1.e(jSONStringer, "frames", this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || rk3.class != obj.getClass()) {
            return false;
        }
        rk3 rk3Var = (rk3) obj;
        if (this.a != rk3Var.a) {
            return false;
        }
        String str = this.b;
        if (str == null ? rk3Var.b != null : !str.equals(rk3Var.b)) {
            return false;
        }
        List<he3> list = this.c;
        List<he3> list2 = rk3Var.c;
        return list != null ? list.equals(list2) : list2 == null;
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.b;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        List<he3> list = this.c;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }
}
