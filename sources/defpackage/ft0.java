package defpackage;

import androidx.annotation.RestrictTo;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ft0 {
    public static void a(String str) {
        try {
            Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("error_log_");
            stringBuffer.append(lValueOf);
            stringBuffer.append(".json");
            String string = stringBuffer.toString();
            if ((str == null || lValueOf == null) ? false : true) {
                JSONObject jSONObject = new JSONObject();
                if (lValueOf != null) {
                    try {
                        jSONObject.put(CrashlyticsController.FIREBASE_TIMESTAMP, lValueOf);
                    } catch (JSONException unused) {
                        jSONObject = null;
                    }
                }
                jSONObject.put("error_message", str);
                ej1.e(string, jSONObject != null ? jSONObject.toString() : null);
            }
        } catch (Exception unused2) {
        }
    }
}
