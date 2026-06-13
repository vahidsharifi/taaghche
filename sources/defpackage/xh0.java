package defpackage;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class xh0 {
    public final Map<String, jv1> a = new HashMap();

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, jv1>] */
    public final void a(@NonNull String str, @NonNull jv1 jv1Var) {
        this.a.put(str, jv1Var);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.HashMap, java.util.Map<java.lang.String, jv1>] */
    @NonNull
    public final gv1 b(@NonNull String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        if (str2 == null) {
            str2 = jSONObject.getString("type");
        }
        jv1 jv1Var = (jv1) this.a.get(str2);
        if (jv1Var == null) {
            throw new JSONException(th3.a("Unknown log type: ", str2));
        }
        gv1 gv1VarA = jv1Var.a();
        gv1VarA.a(jSONObject);
        return gv1VarA;
    }

    @NonNull
    public final String c(@NonNull gv1 gv1Var) throws JSONException {
        JSONStringer jSONStringer = new JSONStringer();
        jSONStringer.object();
        gv1Var.d(jSONStringer);
        jSONStringer.endObject();
        return jSONStringer.toString();
    }
}
