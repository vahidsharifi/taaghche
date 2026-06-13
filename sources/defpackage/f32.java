package defpackage;

import androidx.annotation.RestrictTo;
import com.facebook.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class f32 {
    public static List<f32> d = new ArrayList();
    public String a;
    public List<String> b;
    public String c;

    public f32(String str, List<String> list, String str2) {
        this.a = str;
        this.b = list;
        this.c = str2;
    }

    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList, java.util.List<f32>] */
    public static void a(JSONObject jSONObject) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObject.get(next) instanceof JSONObject) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    if (jSONObject2.has("k") && jSONObject2.has("v") && !jSONObject2.getString("k").isEmpty() && !jSONObject2.getString("v").isEmpty()) {
                        d.add(new f32(next, Arrays.asList(jSONObject2.getString("k").split(",")), jSONObject2.getString("v")));
                    }
                }
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<f32>] */
    public static void b() {
        if (!gs3.b.get()) {
            gs3.a();
        }
        HashMap map = new HashMap(gs3.d);
        if (map.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator it = d.iterator();
        while (it.hasNext()) {
            hashSet.add(((f32) it.next()).a);
        }
        ArrayList<String> arrayList = new ArrayList();
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (!gs3.b.get()) {
            gs3.a();
        }
        for (String str2 : arrayList) {
            ConcurrentHashMap<String, String> concurrentHashMap = gs3.d;
            if (concurrentHashMap.containsKey(str2)) {
                concurrentHashMap.remove(str2);
            }
        }
        c.b().execute(new fs3(us3.s(gs3.d)));
    }
}
