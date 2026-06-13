package defpackage;

import android.content.Context;
import com.facebook.c;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class yb {
    public static final Map<b, String> a = new a();

    public static class a extends HashMap<b, String> {
        public a() {
            put(b.MOBILE_INSTALL_EVENT, "MOBILE_APP_INSTALL");
            put(b.CUSTOM_APP_EVENTS, "CUSTOM_APP_EVENTS");
        }
    }

    public enum b {
        MOBILE_INSTALL_EVENT,
        CUSTOM_APP_EVENTS
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<yb$b, java.lang.String>] */
    public static JSONObject a(b bVar, ge geVar, String str, boolean z, Context context) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event", a.get(bVar));
        if (!j5.c) {
            j5.a();
        }
        j5.a.readLock().lock();
        try {
            String str2 = j5.b;
            if (str2 != null) {
                jSONObject.put("app_user_id", str2);
            }
            us3.v(jSONObject, geVar, str, z);
            try {
                us3.w(jSONObject, context);
            } catch (Exception e) {
                e.toString();
                HashMap<String, String> map = sv1.c;
                c.g();
            }
            jSONObject.put("application_package_name", context.getPackageName());
            return jSONObject;
        } finally {
            j5.a.readLock().unlock();
        }
    }
}
