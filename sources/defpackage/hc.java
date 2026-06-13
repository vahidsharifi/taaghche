package defpackage;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.facebook.FacebookException;
import com.facebook.c;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class hc {
    public static final /* synthetic */ int d = 0;

    @Nullable
    public Uri a;

    @Nullable
    public JSONObject b;

    @Nullable
    public Bundle c;

    public interface a {
    }

    @Nullable
    public static hc a(String str) {
        String queryParameter;
        if (str == null) {
            return null;
        }
        try {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("version");
                if (jSONObject.getJSONObject("bridge_args").getString(FirebaseAnalytics.Param.METHOD).equals("applink") && string.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                    hc hcVar = new hc();
                    JSONObject jSONObject2 = jSONObject.getJSONObject("method_args");
                    hcVar.b = jSONObject2;
                    if (jSONObject2.has("ref")) {
                        hcVar.b.getString("ref");
                    } else if (hcVar.b.has("referer_data")) {
                        JSONObject jSONObject3 = hcVar.b.getJSONObject("referer_data");
                        if (jSONObject3.has("fb_ref")) {
                            jSONObject3.getString("fb_ref");
                        }
                    }
                    if (hcVar.b.has("target_url")) {
                        Uri uri = Uri.parse(hcVar.b.getString("target_url"));
                        hcVar.a = uri;
                        if (uri != null && (queryParameter = uri.getQueryParameter("al_applink_data")) != null) {
                            try {
                                new JSONObject(queryParameter);
                            } catch (JSONException unused) {
                            }
                        }
                    }
                    if (hcVar.b.has(NotificationCompat.MessagingStyle.Message.KEY_EXTRAS_BUNDLE)) {
                        JSONObject jSONObject4 = hcVar.b.getJSONObject(NotificationCompat.MessagingStyle.Message.KEY_EXTRAS_BUNDLE);
                        if (jSONObject4.has("deeplink_context")) {
                            JSONObject jSONObject5 = jSONObject4.getJSONObject("deeplink_context");
                            if (jSONObject5.has("promo_code")) {
                                jSONObject5.getString("promo_code");
                            }
                        }
                    }
                    hcVar.c = b(hcVar.b);
                    return hcVar;
                }
            } catch (JSONException unused2) {
                HashSet<uv1> hashSet = c.a;
            }
        } catch (FacebookException unused3) {
            HashSet<uv1> hashSet2 = c.a;
        }
        return null;
    }

    public static Bundle b(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof JSONObject) {
                bundle.putBundle(next, b((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int i = 0;
                if (jSONArray.length() == 0) {
                    bundle.putStringArray(next, new String[0]);
                } else {
                    Object obj2 = jSONArray.get(0);
                    if (obj2 instanceof JSONObject) {
                        Bundle[] bundleArr = new Bundle[jSONArray.length()];
                        while (i < jSONArray.length()) {
                            bundleArr[i] = b(jSONArray.getJSONObject(i));
                            i++;
                        }
                        bundle.putParcelableArray(next, bundleArr);
                    } else {
                        if (obj2 instanceof JSONArray) {
                            throw new FacebookException("Nested arrays are not supported.");
                        }
                        String[] strArr = new String[jSONArray.length()];
                        while (i < jSONArray.length()) {
                            strArr[i] = jSONArray.get(i).toString();
                            i++;
                        }
                        bundle.putStringArray(next, strArr);
                    }
                }
            } else {
                bundle.putString(next, obj.toString());
            }
        }
        return bundle;
    }
}
