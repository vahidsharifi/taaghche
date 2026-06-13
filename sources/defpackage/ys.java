package defpackage;

import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.c;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ys implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ JSONObject b;

    public ys(String str, JSONObject jSONObject) {
        this.a = str;
        this.b = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JSONObject jSONObject = new JSONObject();
        try {
            HashSet<uv1> hashSet = c.a;
            at3.d();
            String str = c.c;
            AccessToken accessTokenC = AccessToken.c();
            jSONObject.put("screenname", this.a);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(this.b);
            jSONObject.put(Promotion.ACTION_VIEW, jSONArray);
            GraphRequest graphRequestA = iu3.a(jSONObject.toString(), accessTokenC, str, "button_sampling");
            if (graphRequestA != null) {
                graphRequestA.d();
            }
        } catch (JSONException unused) {
            Set<String> set = zs.a;
            HashSet<uv1> hashSet2 = c.a;
        }
    }
}
