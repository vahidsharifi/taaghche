package defpackage;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class nw0 implements p32 {
    public b32 a;
    public tl2 b;
    public hs3 c;
    public sk0 d;
    public ad2 e;
    public dc f;
    public j82 g;
    public s23 h;
    public eu1 i;

    @Override // defpackage.p32
    public final void a(JSONObject jSONObject) {
        if (jSONObject.has(TtmlNode.TAG_METADATA)) {
            b32 b32Var = new b32();
            b32Var.a = jSONObject.getJSONObject(TtmlNode.TAG_METADATA);
            this.a = b32Var;
        }
        if (jSONObject.has("protocol")) {
            tl2 tl2Var = new tl2();
            tl2Var.a(jSONObject.getJSONObject("protocol"));
            this.b = tl2Var;
        }
        if (jSONObject.has("user")) {
            hs3 hs3Var = new hs3();
            hs3Var.a(jSONObject.getJSONObject("user"));
            this.c = hs3Var;
        }
        if (jSONObject.has("device")) {
            sk0 sk0Var = new sk0();
            sk0Var.a(jSONObject.getJSONObject("device"));
            this.d = sk0Var;
        }
        if (jSONObject.has("os")) {
            ad2 ad2Var = new ad2();
            ad2Var.a(jSONObject.getJSONObject("os"));
            this.e = ad2Var;
        }
        if (jSONObject.has(SettingsJsonConstants.APP_KEY)) {
            dc dcVar = new dc();
            dcVar.a(jSONObject.getJSONObject(SettingsJsonConstants.APP_KEY));
            this.f = dcVar;
        }
        if (jSONObject.has("net")) {
            j82 j82Var = new j82();
            j82Var.a(jSONObject.getJSONObject("net"));
            this.g = j82Var;
        }
        if (jSONObject.has("sdk")) {
            s23 s23Var = new s23();
            s23Var.a(jSONObject.getJSONObject("sdk"));
            this.h = s23Var;
        }
        if (jSONObject.has("loc")) {
            eu1 eu1Var = new eu1();
            eu1Var.a(jSONObject.getJSONObject("loc"));
            this.i = eu1Var;
        }
    }

    @Override // defpackage.p32
    public final void d(JSONStringer jSONStringer) throws JSONException {
        if (this.a != null) {
            jSONStringer.key(TtmlNode.TAG_METADATA).object();
            this.a.d(jSONStringer);
            jSONStringer.endObject();
        }
        if (this.b != null) {
            jSONStringer.key("protocol").object();
            this.b.d(jSONStringer);
            jSONStringer.endObject();
        }
        if (this.c != null) {
            jSONStringer.key("user").object();
            this.c.d(jSONStringer);
            jSONStringer.endObject();
        }
        if (this.d != null) {
            jSONStringer.key("device").object();
            this.d.d(jSONStringer);
            jSONStringer.endObject();
        }
        if (this.e != null) {
            jSONStringer.key("os").object();
            this.e.d(jSONStringer);
            jSONStringer.endObject();
        }
        if (this.f != null) {
            jSONStringer.key(SettingsJsonConstants.APP_KEY).object();
            this.f.d(jSONStringer);
            jSONStringer.endObject();
        }
        if (this.g != null) {
            jSONStringer.key("net").object();
            this.g.d(jSONStringer);
            jSONStringer.endObject();
        }
        if (this.h != null) {
            jSONStringer.key("sdk").object();
            this.h.d(jSONStringer);
            jSONStringer.endObject();
        }
        if (this.i != null) {
            jSONStringer.key("loc").object();
            this.i.d(jSONStringer);
            jSONStringer.endObject();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nw0.class != obj.getClass()) {
            return false;
        }
        nw0 nw0Var = (nw0) obj;
        b32 b32Var = this.a;
        if (b32Var == null ? nw0Var.a != null : !b32Var.equals(nw0Var.a)) {
            return false;
        }
        tl2 tl2Var = this.b;
        if (tl2Var == null ? nw0Var.b != null : !tl2Var.equals(nw0Var.b)) {
            return false;
        }
        hs3 hs3Var = this.c;
        if (hs3Var == null ? nw0Var.c != null : !hs3Var.equals(nw0Var.c)) {
            return false;
        }
        sk0 sk0Var = this.d;
        if (sk0Var == null ? nw0Var.d != null : !sk0Var.equals(nw0Var.d)) {
            return false;
        }
        ad2 ad2Var = this.e;
        if (ad2Var == null ? nw0Var.e != null : !ad2Var.equals(nw0Var.e)) {
            return false;
        }
        dc dcVar = this.f;
        if (dcVar == null ? nw0Var.f != null : !dcVar.equals(nw0Var.f)) {
            return false;
        }
        j82 j82Var = this.g;
        if (j82Var == null ? nw0Var.g != null : !j82Var.equals(nw0Var.g)) {
            return false;
        }
        s23 s23Var = this.h;
        if (s23Var == null ? nw0Var.h != null : !s23Var.equals(nw0Var.h)) {
            return false;
        }
        eu1 eu1Var = this.i;
        eu1 eu1Var2 = nw0Var.i;
        return eu1Var != null ? eu1Var.equals(eu1Var2) : eu1Var2 == null;
    }

    public final int hashCode() {
        b32 b32Var = this.a;
        int iHashCode = (b32Var != null ? b32Var.hashCode() : 0) * 31;
        tl2 tl2Var = this.b;
        int iHashCode2 = (iHashCode + (tl2Var != null ? tl2Var.hashCode() : 0)) * 31;
        hs3 hs3Var = this.c;
        int iHashCode3 = (iHashCode2 + (hs3Var != null ? hs3Var.hashCode() : 0)) * 31;
        sk0 sk0Var = this.d;
        int iHashCode4 = (iHashCode3 + (sk0Var != null ? sk0Var.hashCode() : 0)) * 31;
        ad2 ad2Var = this.e;
        int iHashCode5 = (iHashCode4 + (ad2Var != null ? ad2Var.hashCode() : 0)) * 31;
        dc dcVar = this.f;
        int iHashCode6 = (iHashCode5 + (dcVar != null ? dcVar.hashCode() : 0)) * 31;
        j82 j82Var = this.g;
        int iHashCode7 = (iHashCode6 + (j82Var != null ? j82Var.hashCode() : 0)) * 31;
        s23 s23Var = this.h;
        int iHashCode8 = (iHashCode7 + (s23Var != null ? s23Var.hashCode() : 0)) * 31;
        eu1 eu1Var = this.i;
        return iHashCode8 + (eu1Var != null ? eu1Var.hashCode() : 0);
    }
}
