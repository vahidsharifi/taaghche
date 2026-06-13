package com.webengage.sdk.android.actions.exception;

import android.content.Context;
import android.util.Log;
import com.webengage.sdk.android.Logger;
import com.webengage.sdk.android.WebEngage;
import com.webengage.sdk.android.utils.WebEngageConstant;
import com.webengage.sdk.android.utils.l;
import com.webengage.sdk.android.utils.m.e;
import com.webengage.sdk.android.utils.m.f;
import com.webengage.sdk.android.utils.m.g;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.webengage.sdk.android.a {
    private Context c;

    public a(Context context) {
        super(context);
        this.c = null;
        this.c = context.getApplicationContext();
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Object obj) {
        try {
            Exception exc = (Exception) ((Map) obj).get("action_data");
            HashMap map = new HashMap();
            map.put("sdk_id", Integer.toString(2));
            map.put("luid", g());
            if (!d().isEmpty()) {
                map.put("cuid", d());
            }
            map.put("source", "webengage");
            map.put("event", URLEncoder.encode(exc.getClass().getSimpleName(), "UTF-8"));
            map.put("type", "exception");
            map.put("category", WebEngage.get().getWebEngageConfig().getWebEngageKey());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", WebEngage.get().getWebEngageConfig().getWebEngageVersion());
            jSONObject.put("text", Log.getStackTraceString(exc));
            map.put("data", URLEncoder.encode(jSONObject.toString(), "UTF-8"));
            g gVarA = new f.b(WebEngageConstant.d.EXCEPTION_END_POINT.toString() + "/?" + l.b(map), e.GET, this.c).a((Map<String, String>) new HashMap()).a().a();
            Logger.e("WebEngage", "Exception Logged: " + Log.getStackTraceString(exc));
            if (gVarA == null) {
                return null;
            }
            if (gVarA.n()) {
                gVarA.b();
                return null;
            }
            gVarA.a();
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.webengage.sdk.android.a
    public Object d(Map<String, Object> map) {
        return map;
    }

    @Override // com.webengage.sdk.android.a
    public void e(Object obj) {
    }
}
