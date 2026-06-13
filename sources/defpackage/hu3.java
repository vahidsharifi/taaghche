package defpackage;

import com.facebook.AccessToken;
import com.facebook.GraphRequest;
import com.facebook.c;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.adtrace.sdk.Constants;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class hu3 implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ iu3 b;

    public hu3(iu3 iu3Var, String str) {
        this.b = iu3Var;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strN = us3.n(Constants.MD5, this.a.getBytes());
        AccessToken accessTokenC = AccessToken.c();
        if (strN == null || !strN.equals(this.b.d)) {
            String str = this.a;
            HashSet<uv1> hashSet = c.a;
            at3.d();
            GraphRequest graphRequestA = iu3.a(str, accessTokenC, c.c, "app_indexing");
            if (graphRequestA != null) {
                o71 o71VarD = graphRequestA.d();
                try {
                    JSONObject jSONObject = o71VarD.b;
                    if (jSONObject == null) {
                        int i = iu3.e;
                        l2.c(o71VarD.c);
                        return;
                    }
                    if ("true".equals(jSONObject.optString(FirebaseAnalytics.Param.SUCCESS))) {
                        int i2 = iu3.e;
                        HashMap<String, String> map = sv1.c;
                        c.g();
                        this.b.d = strN;
                    }
                    if (jSONObject.has("is_app_indexing_enabled")) {
                        v40.f = Boolean.valueOf(jSONObject.getBoolean("is_app_indexing_enabled"));
                    }
                } catch (JSONException unused) {
                    int i3 = iu3.e;
                }
            }
        }
    }
}
