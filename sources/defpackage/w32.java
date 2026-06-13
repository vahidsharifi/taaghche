package defpackage;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class w32 implements Runnable {
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.concurrent.ConcurrentHashMap, java.util.concurrent.ConcurrentMap<java.lang.String, o32>] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.concurrent.ConcurrentHashMap, java.util.concurrent.ConcurrentMap<java.lang.String, o32>] */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            JSONObject jSONObjectA = z32.a();
            if (jSONObjectA != null) {
                z32.b.edit().putString("models", jSONObjectA.toString()).apply();
            } else {
                jSONObjectA = new JSONObject(z32.b.getString("models", ""));
            }
            Iterator<String> itKeys = jSONObjectA.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    o32 o32VarC = z32.c(jSONObjectA.getJSONObject(next));
                    if (o32VarC != null) {
                        z32.a.put(next, o32VarC);
                    }
                } catch (JSONException unused) {
                }
            }
            z32.b();
            if (z32.a.containsKey("DATA_DETECTION_ADDRESS")) {
                mx0.a(9, new y32());
            }
        } catch (Exception unused2) {
        }
    }
}
