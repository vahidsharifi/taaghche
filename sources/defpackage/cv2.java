package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.facebook.GraphRequest;
import com.facebook.c;
import java.util.HashSet;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class cv2 implements Runnable {
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map<java.lang.String, bv2>, java.util.concurrent.ConcurrentHashMap] */
    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        HashSet<uv1> hashSet = c.a;
        at3.d();
        Context context = c.i;
        at3.d();
        String str = c.c;
        ge geVarC = ge.c(context);
        if ((geVarC != null ? geVarC.b() : null) != null) {
            try {
                String str2 = String.format(Locale.US, "%s/button_auto_detection_device_selection", str);
                Bundle bundle = new Bundle();
                bundle.putString("fields", "is_selected");
                GraphRequest graphRequest = new GraphRequest(null, str2, bundle, pf1.GET, null);
                graphRequest.i = true;
                jSONObject = graphRequest.d().b;
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
            if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("data")) == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                return;
            }
            dv2.a.put(str, new bv2(jSONObjectOptJSONObject.optBoolean("is_selected", false)));
        }
    }
}
