package defpackage;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class bt0 {
    public String a;

    @Nullable
    public String b;

    @Nullable
    public Long c;

    public bt0(File file) {
        String name = file.getName();
        this.a = name;
        JSONObject jSONObjectC = ej1.c(name);
        if (jSONObjectC != null) {
            this.c = Long.valueOf(jSONObjectC.optLong(CrashlyticsController.FIREBASE_TIMESTAMP, 0L));
            this.b = jSONObjectC.optString("error_message", null);
        }
    }

    @Nullable
    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            Long l = this.c;
            if (l != null) {
                jSONObject.put(CrashlyticsController.FIREBASE_TIMESTAMP, l);
            }
            jSONObject.put("error_message", this.b);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return null;
        }
        return jSONObject.toString();
    }
}
