package defpackage;

import android.util.Base64;
import androidx.annotation.VisibleForTesting;
import androidx.webkit.internal.AssetHelper;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class vs0 extends b0 {

    @VisibleForTesting
    public static final Charset l = Charset.forName("UTF-8");
    public UUID g;
    public UUID h;
    public String i;
    public String j;
    public byte[] k;

    public static vs0 f(String str, String str2) {
        if (str == null) {
            str = "";
        }
        byte[] bytes = str.getBytes(l);
        vs0 vs0Var = new vs0();
        vs0Var.k = bytes;
        vs0Var.j = str2;
        vs0Var.i = AssetHelper.DEFAULT_MIME_TYPE;
        return vs0Var;
    }

    @Override // defpackage.b0, defpackage.p32
    public final void a(JSONObject jSONObject) throws JSONException {
        super.a(jSONObject);
        this.g = UUID.fromString(jSONObject.getString("id"));
        this.h = UUID.fromString(jSONObject.getString("errorId"));
        this.i = jSONObject.getString("contentType");
        this.j = jSONObject.optString("fileName", null);
        try {
            this.k = Base64.decode(jSONObject.getString("data"), 0);
        } catch (IllegalArgumentException e) {
            throw new JSONException(e.getMessage());
        }
    }

    @Override // defpackage.b0, defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        super.d(jSONStringer);
        mm1.d(jSONStringer, "id", this.g);
        mm1.d(jSONStringer, "errorId", this.h);
        mm1.d(jSONStringer, "contentType", this.i);
        mm1.d(jSONStringer, "fileName", this.j);
        mm1.d(jSONStringer, "data", Base64.encodeToString(this.k, 2));
    }

    @Override // defpackage.b0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || vs0.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        vs0 vs0Var = (vs0) obj;
        UUID uuid = this.g;
        if (uuid == null ? vs0Var.g != null : !uuid.equals(vs0Var.g)) {
            return false;
        }
        UUID uuid2 = this.h;
        if (uuid2 == null ? vs0Var.h != null : !uuid2.equals(vs0Var.h)) {
            return false;
        }
        String str = this.i;
        if (str == null ? vs0Var.i != null : !str.equals(vs0Var.i)) {
            return false;
        }
        String str2 = this.j;
        if (str2 == null ? vs0Var.j == null : str2.equals(vs0Var.j)) {
            return Arrays.equals(this.k, vs0Var.k);
        }
        return false;
    }

    @Override // defpackage.gv1
    public final String getType() {
        return "errorAttachment";
    }

    @Override // defpackage.b0
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        UUID uuid = this.g;
        int iHashCode2 = (iHashCode + (uuid != null ? uuid.hashCode() : 0)) * 31;
        UUID uuid2 = this.h;
        int iHashCode3 = (iHashCode2 + (uuid2 != null ? uuid2.hashCode() : 0)) * 31;
        String str = this.i;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.j;
        return Arrays.hashCode(this.k) + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }
}
