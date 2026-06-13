package com.webengage.sdk.android;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.m.f;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class v extends a {
    private Context c;

    public v(Context context) {
        super(context);
        this.c = context;
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        JSONObject jSONObjectOptJSONObject;
        com.webengage.sdk.android.utils.m.g gVar = (com.webengage.sdk.android.utils.m.g) obj;
        try {
            if (!gVar.n()) {
                gVar.a();
                return null;
            }
            try {
                if (gVar.i() == 200) {
                    JSONObject jSONObject = new JSONObject(com.webengage.sdk.android.utils.g.a(gVar.h()));
                    if (FirebaseAnalytics.Param.SUCCESS.equals(jSONObject.optString("status", "")) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null && jSONObjectOptJSONObject != JSONObject.NULL) {
                        a(jSONObjectOptJSONObject.optLong("next", 180L) * 60000);
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("pushPayloads");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                                JSONObject jSONObject3 = jSONObject2.getJSONObject("message_data");
                                if (!jSONObject3.has("amplified")) {
                                    jSONObject3.put("amplified", true);
                                }
                                HashMap map = new HashMap();
                                map.put("source", jSONObject2.getString("source"));
                                map.put("message_action", jSONObject2.getString("message_action"));
                                map.put("message_data", String.valueOf(jSONObject3));
                                e0.a(this.c).a(g0.c, com.webengage.sdk.android.utils.l.c(map));
                            }
                        }
                    }
                } else {
                    gVar.b();
                }
            } catch (Exception e) {
                Logger.e("WebEngage", "Exception while parsing push amplification data", e);
                b(e);
            }
            try {
                gVar.b();
                return null;
            } catch (Throwable th) {
                Logger.e("WebEngage", "Error while closing push-amp input stream", th);
                return null;
            }
        } catch (Throwable th2) {
            try {
                gVar.b();
            } catch (Throwable th3) {
                Logger.e("WebEngage", "Error while closing push-amp input stream", th3);
            }
            throw th2;
        }
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        return new f.b(WebEngageConstant.d.a(WebEngage.get().getWebEngageConfig().getWebEngageKey(), g(), d()), com.webengage.sdk.android.utils.m.e.GET, this.c).a(3).a().a();
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
