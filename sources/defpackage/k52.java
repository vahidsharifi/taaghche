package defpackage;

import androidx.browser.trusted.sharing.ShareTarget;
import com.google.android.exoplayer2.util.FileTypes;
import defpackage.z81;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class k52 extends dw2 {
    public static final g22 e = g22.b("multipart/mixed");
    public static final g22 f;
    public static final byte[] g;
    public static final byte[] h;
    public static final byte[] i;
    public final kt a;
    public final g22 b;
    public final List<b> c;
    public long d = -1;

    public static final class a {
        public final kt a;
        public g22 b;
        public final List<b> c;

        public a() {
            String string = UUID.randomUUID().toString();
            this.b = k52.e;
            this.c = new ArrayList();
            this.a = kt.i(string);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<k52$b>] */
        public final a a(b bVar) {
            if (bVar == null) {
                throw new NullPointerException("part == null");
            }
            this.c.add(bVar);
            return this;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<k52$b>] */
        public final k52 b() {
            if (this.c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new k52(this.a, this.b, this.c);
        }

        public final a c(g22 g22Var) {
            if (g22Var == null) {
                throw new NullPointerException("type == null");
            }
            if (g22Var.b.equals("multipart")) {
                this.b = g22Var;
                return this;
            }
            throw new IllegalArgumentException("multipart != " + g22Var);
        }
    }

    public static final class b {
        public final z81 a;
        public final dw2 b;

        public b(z81 z81Var, dw2 dw2Var) {
            this.a = z81Var;
            this.b = dw2Var;
        }

        public static b a(z81 z81Var, dw2 dw2Var) {
            if (dw2Var == null) {
                throw new NullPointerException("body == null");
            }
            if (z81Var != null && z81Var.c(FileTypes.HEADER_CONTENT_TYPE) != null) {
                throw new IllegalArgumentException("Unexpected header: Content-Type");
            }
            if (z81Var == null || z81Var.c("Content-Length") == null) {
                return new b(z81Var, dw2Var);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }

        public static b b(String str, String str2, dw2 dw2Var) {
            if (str == null) {
                throw new NullPointerException("name == null");
            }
            StringBuilder sb = new StringBuilder("form-data; name=");
            k52.e(sb, str);
            if (str2 != null) {
                sb.append("; filename=");
                k52.e(sb, str2);
            }
            z81.a aVar = new z81.a();
            String string = sb.toString();
            z81.a("Content-Disposition");
            aVar.b("Content-Disposition", string);
            return a(new z81(aVar), dw2Var);
        }
    }

    static {
        g22.b("multipart/alternative");
        g22.b("multipart/digest");
        g22.b("multipart/parallel");
        f = g22.b(ShareTarget.ENCODING_TYPE_MULTIPART);
        g = new byte[]{58, 32};
        h = new byte[]{13, 10};
        i = new byte[]{45, 45};
    }

    public k52(kt ktVar, g22 g22Var, List<b> list) {
        this.a = ktVar;
        this.b = g22.b(g22Var + "; boundary=" + ktVar.o0());
        this.c = ps3.p(list);
    }

    public static StringBuilder e(StringBuilder sb, String str) {
        sb.append('\"');
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\n') {
                sb.append("%0A");
            } else if (cCharAt == '\r') {
                sb.append("%0D");
            } else if (cCharAt != '\"') {
                sb.append(cCharAt);
            } else {
                sb.append("%22");
            }
        }
        sb.append('\"');
        return sb;
    }

    @Override // defpackage.dw2
    public final long a() {
        long j = this.d;
        if (j != -1) {
            return j;
        }
        long jF = f(null, true);
        this.d = jF;
        return jF;
    }

    @Override // defpackage.dw2
    public final g22 b() {
        return this.b;
    }

    @Override // defpackage.dw2
    public final void d(is isVar) {
        f(isVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long f(is isVar, boolean z) {
        fs fsVar;
        if (z) {
            isVar = new fs();
            fsVar = isVar;
        } else {
            fsVar = 0;
        }
        int size = this.c.size();
        long j = 0;
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = this.c.get(i2);
            z81 z81Var = bVar.a;
            dw2 dw2Var = bVar.b;
            isVar.write(i);
            isVar.G(this.a);
            isVar.write(h);
            if (z81Var != null) {
                int length = z81Var.a.length / 2;
                for (int i3 = 0; i3 < length; i3++) {
                    isVar.C(z81Var.d(i3)).write(g).C(z81Var.g(i3)).write(h);
                }
            }
            g22 g22VarB = dw2Var.b();
            if (g22VarB != null) {
                isVar.C("Content-Type: ").C(g22VarB.a).write(h);
            }
            long jA = dw2Var.a();
            if (jA != -1) {
                isVar.C("Content-Length: ").S(jA).write(h);
            } else if (z) {
                fsVar.b();
                return -1L;
            }
            byte[] bArr = h;
            isVar.write(bArr);
            if (z) {
                j += jA;
            } else {
                dw2Var.d(isVar);
            }
            isVar.write(bArr);
        }
        byte[] bArr2 = i;
        isVar.write(bArr2);
        isVar.G(this.a);
        isVar.write(bArr2);
        isVar.write(h);
        if (!z) {
            return j;
        }
        long j2 = j + fsVar.b;
        fsVar.b();
        return j2;
    }
}
