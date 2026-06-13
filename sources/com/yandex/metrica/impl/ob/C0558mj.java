package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.yandex.metrica.impl.ob.Bm;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.mj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0558mj {
    private static final Set<String> a;

    static {
        HashSet hashSet = new HashSet();
        a = hashSet;
        hashSet.add("get_ad");
        hashSet.add("report");
        hashSet.add("report_ad");
        hashSet.add(FirebaseAnalytics.Param.LOCATION);
        hashSet.add("startup");
        hashSet.add("diagnostic");
        hashSet.add("mediascope");
    }

    public void a(@NonNull C0862yj c0862yj, @NonNull Bm.a aVar) {
        String string;
        List<String> listA;
        String string2 = "";
        try {
            Object jSONObject = new JSONObject();
            try {
                jSONObject = aVar.get("query_hosts");
            } catch (Throwable unused) {
            }
            JSONObject jSONObjectOptJSONObject = ((JSONObject) jSONObject).optJSONObject("list");
            if (jSONObjectOptJSONObject != null) {
                try {
                    string = jSONObjectOptJSONObject.getJSONObject("get_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused2) {
                    string = "";
                }
                if (!TextUtils.isEmpty(string)) {
                    c0862yj.f(string);
                }
                List<String> listA2 = a(jSONObjectOptJSONObject, "report");
                if (!U2.b(listA2)) {
                    c0862yj.f(listA2);
                }
                try {
                    string2 = jSONObjectOptJSONObject.getJSONObject("report_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused3) {
                }
                if (!TextUtils.isEmpty(string2)) {
                    c0862yj.g(string2);
                }
                List<String> listA3 = a(jSONObjectOptJSONObject, FirebaseAnalytics.Param.LOCATION);
                if (!U2.b(listA3)) {
                    c0862yj.c(listA3);
                }
                List<String> listA4 = a(jSONObjectOptJSONObject, "startup");
                if (!U2.b(listA4)) {
                    c0862yj.h(listA4);
                }
                List<String> listA5 = a(jSONObjectOptJSONObject, "diagnostic");
                if (!U2.b(listA5)) {
                    c0862yj.a(listA5);
                }
                List<String> listA6 = a(jSONObjectOptJSONObject, "mediascope");
                if (!U2.b(listA6)) {
                    c0862yj.e(listA6);
                }
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!a.contains(next) && (listA = a(jSONObjectOptJSONObject, next)) != null) {
                        map.put(next, listA);
                    }
                }
                c0862yj.a(map);
            }
        } catch (Throwable unused4) {
        }
    }

    private List<String> a(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                return Bm.b(jSONObjectOptJSONObject.getJSONArray("urls"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
