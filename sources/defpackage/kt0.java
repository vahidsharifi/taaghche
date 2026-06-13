package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class kt0 {
    public final String a;
    public final List<mf2> b;
    public final List<te2> c;
    public final String d;

    public kt0(String str, List list, List list2, String str2) {
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = str2;
    }

    public static kt0 a(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("event_name");
        String string2 = jSONObject.getString(FirebaseAnalytics.Param.METHOD);
        Locale locale = Locale.ENGLISH;
        jt0.e(string2.toUpperCase(locale));
        lx.c(jSONObject.getString("event_type").toUpperCase(locale));
        jSONObject.getString("app_version");
        JSONArray jSONArray = jSONObject.getJSONArray("path");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(new mf2(jSONArray.getJSONObject(i)));
        }
        jSONObject.optString("path_type", "absolute");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("parameters");
        ArrayList arrayList2 = new ArrayList();
        if (jSONArrayOptJSONArray != null) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                arrayList2.add(new te2(jSONArrayOptJSONArray.getJSONObject(i2)));
            }
        }
        jSONObject.optString("component_id");
        return new kt0(string, arrayList, arrayList2, jSONObject.optString("activity_name"));
    }
}
