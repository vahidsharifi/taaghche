package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public enum sl2 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    public final String a;

    sl2(String str) {
        this.a = str;
    }

    public static sl2 a(String str) throws IOException {
        sl2 sl2Var = HTTP_1_0;
        if (str.equals("http/1.0")) {
            return sl2Var;
        }
        sl2 sl2Var2 = HTTP_1_1;
        if (str.equals("http/1.1")) {
            return sl2Var2;
        }
        sl2 sl2Var3 = H2_PRIOR_KNOWLEDGE;
        if (str.equals("h2_prior_knowledge")) {
            return sl2Var3;
        }
        sl2 sl2Var4 = HTTP_2;
        if (str.equals("h2")) {
            return sl2Var4;
        }
        sl2 sl2Var5 = SPDY_3;
        if (str.equals("spdy/3.1")) {
            return sl2Var5;
        }
        sl2 sl2Var6 = QUIC;
        if (str.equals("quic")) {
            return sl2Var6;
        }
        throw new IOException(th3.a("Unexpected protocol: ", str));
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
