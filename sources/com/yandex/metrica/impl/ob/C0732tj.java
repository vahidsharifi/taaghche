package com.yandex.metrica.impl.ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.yandex.metrica.impl.ob.Bm;
import com.yandex.metrica.impl.ob.Ei;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0732tj {
    private static final Map<String, Ei.a> a = Collections.unmodifiableMap(new a());

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tj$a */
    public class a extends HashMap<String, Ei.a> {
        public a() {
            put("wifi", Ei.a.WIFI);
            put("cell", Ei.a.CELL);
        }
    }

    public void a(@NonNull C0862yj c0862yj, @NonNull Bm.a aVar) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("requests");
        if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("list") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list")) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                arrayList.add(a(jSONArrayOptJSONArray.getJSONObject(i)));
            } catch (Throwable unused) {
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        c0862yj.g(arrayList);
    }

    @NonNull
    private Ei a(@NonNull JSONObject jSONObject) throws JSONException {
        int i;
        JSONObject jSONObject2 = jSONObject.getJSONObject("headers");
        ArrayList arrayList = new ArrayList(jSONObject2.length());
        Iterator<String> itKeys = jSONObject2.keys();
        while (true) {
            i = 0;
            if (!itKeys.hasNext()) {
                break;
            }
            String next = itKeys.next();
            JSONArray jSONArray = jSONObject2.getJSONArray(next);
            while (i < jSONArray.length()) {
                arrayList.add(new Pair(next, jSONArray.getString(i)));
                i++;
            }
        }
        String strB = Bm.b(jSONObject, "id");
        String strB2 = Bm.b(jSONObject, "url");
        String strB3 = Bm.b(jSONObject, FirebaseAnalytics.Param.METHOD);
        Long lValueOf = Long.valueOf(jSONObject.getLong("delay_seconds"));
        ArrayList arrayList2 = new ArrayList();
        if (jSONObject.has("accept_network_types")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("accept_network_types");
            while (i < jSONArray2.length()) {
                arrayList2.add(a.get(jSONArray2.getString(i)));
                i++;
            }
        }
        return new Ei(strB, strB2, strB3, arrayList, lValueOf, arrayList2);
    }
}
