package defpackage;

import android.os.Build;
import android.os.Bundle;
import androidx.core.os.EnvironmentCompat;
import com.facebook.GraphRequest;
import com.facebook.c;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class u40 implements Runnable {
    public final /* synthetic */ String a;

    public u40(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GraphRequest graphRequestN = GraphRequest.n(null, String.format(Locale.US, "%s/app_indexing_session", this.a), null, null);
        Bundle bundle = graphRequestN.e;
        if (bundle == null) {
            bundle = new Bundle();
        }
        at3.d();
        ge geVarC = ge.c(c.i);
        JSONArray jSONArray = new JSONArray();
        String str = Build.MODEL;
        jSONArray.put(str != null ? str : "");
        if (geVarC == null || geVarC.b() == null) {
            jSONArray.put("");
        } else {
            jSONArray.put(geVarC.b());
        }
        jSONArray.put("0");
        String str2 = Build.FINGERPRINT;
        jSONArray.put(str2.startsWith("generic") || str2.startsWith(EnvironmentCompat.MEDIA_UNKNOWN) || str.contains("google_sdk") || str.contains("Emulator") || str.contains("Android SDK built for x86") || Build.MANUFACTURER.contains("Genymotion") || ((Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")) || "google_sdk".equals(Build.PRODUCT)) ? "1" : "0");
        Locale localeI = us3.i();
        jSONArray.put(localeI.getLanguage() + "_" + localeI.getCountry());
        String string = jSONArray.toString();
        if (v40.d == null) {
            v40.d = UUID.randomUUID().toString();
        }
        bundle.putString("device_session_id", v40.d);
        bundle.putString("extinfo", string);
        graphRequestN.e = bundle;
        JSONObject jSONObject = graphRequestN.d().b;
        Boolean boolValueOf = Boolean.valueOf(jSONObject != null && jSONObject.optBoolean("is_app_indexing_enabled", false));
        v40.f = boolValueOf;
        if (boolValueOf.booleanValue()) {
            iu3 iu3Var = v40.c;
            if (iu3Var != null) {
                iu3Var.getClass();
                c.b().execute(new gu3(iu3Var, new fu3(iu3Var)));
            }
        } else {
            v40.d = null;
        }
        v40.g = Boolean.FALSE;
    }
}
