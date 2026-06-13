package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes3.dex */
public final class c80 {
    public static final c80 e;
    public static final c80 f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        y20 y20Var = y20.q;
        y20 y20Var2 = y20.r;
        y20 y20Var3 = y20.s;
        y20 y20Var4 = y20.t;
        y20 y20Var5 = y20.u;
        y20 y20Var6 = y20.k;
        y20 y20Var7 = y20.m;
        y20 y20Var8 = y20.l;
        y20 y20Var9 = y20.n;
        y20 y20Var10 = y20.p;
        y20 y20Var11 = y20.o;
        y20[] y20VarArr = {y20Var, y20Var2, y20Var3, y20Var4, y20Var5, y20Var6, y20Var7, y20Var8, y20Var9, y20Var10, y20Var11};
        y20[] y20VarArr2 = {y20Var, y20Var2, y20Var3, y20Var4, y20Var5, y20Var6, y20Var7, y20Var8, y20Var9, y20Var10, y20Var11, y20.i, y20.j, y20.g, y20.h, y20.e, y20.f, y20.d};
        a aVar = new a(true);
        aVar.b(y20VarArr);
        ol3 ol3Var = ol3.TLS_1_3;
        ol3 ol3Var2 = ol3.TLS_1_2;
        aVar.e(ol3Var, ol3Var2);
        aVar.d();
        aVar.a();
        a aVar2 = new a(true);
        aVar2.b(y20VarArr2);
        ol3 ol3Var3 = ol3.TLS_1_0;
        aVar2.e(ol3Var, ol3Var2, ol3.TLS_1_1, ol3Var3);
        aVar2.d();
        e = new c80(aVar2);
        a aVar3 = new a(true);
        aVar3.b(y20VarArr2);
        aVar3.e(ol3Var3);
        aVar3.d();
        aVar3.a();
        f = new c80(new a(false));
    }

    public c80(a aVar) {
        this.a = aVar.a;
        this.c = aVar.b;
        this.d = aVar.c;
        this.b = aVar.d;
    }

    public final boolean a(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !ps3.u(ps3.o, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || ps3.u(y20.b, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c80)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        c80 c80Var = (c80) obj;
        boolean z = this.a;
        if (z != c80Var.a) {
            return false;
        }
        return !z || (Arrays.equals(this.c, c80Var.c) && Arrays.equals(this.d, c80Var.d) && this.b == c80Var.b);
    }

    public final int hashCode() {
        if (this.a) {
            return ((((527 + Arrays.hashCode(this.c)) * 31) + Arrays.hashCode(this.d)) * 31) + (!this.b ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        String string;
        List listUnmodifiableList;
        if (!this.a) {
            return "ConnectionSpec()";
        }
        String[] strArr = this.c;
        List listUnmodifiableList2 = null;
        String string2 = "[all enabled]";
        if (strArr != null) {
            if (strArr != null) {
                ArrayList arrayList = new ArrayList(strArr.length);
                for (String str : strArr) {
                    arrayList.add(y20.a(str));
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } else {
                listUnmodifiableList = null;
            }
            string = listUnmodifiableList.toString();
        } else {
            string = "[all enabled]";
        }
        String[] strArr2 = this.d;
        if (strArr2 != null) {
            if (strArr2 != null) {
                ArrayList arrayList2 = new ArrayList(strArr2.length);
                for (String str2 : strArr2) {
                    arrayList2.add(ol3.a(str2));
                }
                listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
            }
            string2 = listUnmodifiableList2.toString();
        }
        return "ConnectionSpec(cipherSuites=" + string + ", tlsVersions=" + string2 + ", supportsTlsExtensions=" + this.b + ")";
    }

    public static final class a {
        public boolean a;
        public String[] b;
        public String[] c;
        public boolean d;

        public a(boolean z) {
            this.a = z;
        }

        public final c80 a() {
            return new c80(this);
        }

        public final a b(y20... y20VarArr) {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[y20VarArr.length];
            for (int i = 0; i < y20VarArr.length; i++) {
                strArr[i] = y20VarArr[i].a;
            }
            c(strArr);
            return this;
        }

        public final a c(String... strArr) {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.b = (String[]) strArr.clone();
            return this;
        }

        public final a d() {
            if (!this.a) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.d = true;
            return this;
        }

        public final a e(ol3... ol3VarArr) {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[ol3VarArr.length];
            for (int i = 0; i < ol3VarArr.length; i++) {
                strArr[i] = ol3VarArr[i].a;
            }
            f(strArr);
            return this;
        }

        public final a f(String... strArr) {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (strArr.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.c = (String[]) strArr.clone();
            return this;
        }

        public a(c80 c80Var) {
            this.a = c80Var.a;
            this.b = c80Var.c;
            this.c = c80Var.d;
            this.d = c80Var.b;
        }
    }
}
