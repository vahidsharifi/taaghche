package defpackage;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONStringer;

/* JADX INFO: loaded from: classes2.dex */
public final class qa implements ii1 {
    public final xh0 a;
    public final cf1 b;
    public String c = "https://in.appcenter.ms";

    public static class a extends f {
        public final xh0 a;
        public final hv1 b;

        public a(xh0 xh0Var, hv1 hv1Var) {
            this.a = xh0Var;
            this.b = hv1Var;
        }

        @Override // cf1.a
        public final String b() throws JSONException {
            xh0 xh0Var = this.a;
            hv1 hv1Var = this.b;
            xh0Var.getClass();
            JSONStringer jSONStringer = new JSONStringer();
            jSONStringer.object();
            jSONStringer.key("logs").array();
            for (gv1 gv1Var : hv1Var.a) {
                jSONStringer.object();
                gv1Var.d(jSONStringer);
                jSONStringer.endObject();
            }
            jSONStringer.endArray();
            jSONStringer.endObject();
            return jSONStringer.toString();
        }
    }

    public qa(@NonNull cf1 cf1Var, @NonNull xh0 xh0Var) {
        this.a = xh0Var;
        this.b = cf1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    @Override // defpackage.ii1
    public final o83 e(String str, UUID uuid, hv1 hv1Var, p83 p83Var) {
        HashMap map = new HashMap();
        map.put("Install-ID", uuid.toString());
        map.put("App-Secret", str);
        return this.b.B(h0.a(new StringBuilder(), this.c, "/logs?api-version=1.0.0"), "POST", map, new a(this.a, hv1Var), p83Var);
    }

    @Override // defpackage.ii1
    public final void i() {
        this.b.i();
    }
}
