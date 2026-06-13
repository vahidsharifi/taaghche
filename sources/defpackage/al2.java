package defpackage;

import android.net.Uri;
import com.facebook.Profile;
import defpackage.us3;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class al2 implements us3.a {
    public final void a(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("id");
        if (strOptString == null) {
            return;
        }
        String strOptString2 = jSONObject.optString(zn.COL_LINK);
        gl2.a().b(new Profile(strOptString, jSONObject.optString("first_name"), jSONObject.optString("middle_name"), jSONObject.optString("last_name"), jSONObject.optString("name"), strOptString2 != null ? Uri.parse(strOptString2) : null), true);
    }
}
