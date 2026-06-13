package defpackage;

import defpackage.z81;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public final class nx2 implements Closeable {
    public final yv2 a;
    public final sl2 b;
    public final int c;
    public final String d;
    public final o81 e;
    public final z81 f;
    public final qx2 g;
    public final nx2 h;
    public final nx2 i;
    public final nx2 j;
    public final long k;
    public final long l;
    public volatile qt m;

    public nx2(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = new z81(aVar.f);
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
    }

    public final qt a() {
        qt qtVar = this.m;
        if (qtVar != null) {
            return qtVar;
        }
        qt qtVarA = qt.a(this.f);
        this.m = qtVarA;
        return qtVarA;
    }

    public final String b(String str) {
        String strC = this.f.c(str);
        if (strC != null) {
            return strC;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        qx2 qx2Var = this.g;
        if (qx2Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        qx2Var.close();
    }

    public final boolean g() {
        int i = this.c;
        return i >= 200 && i < 300;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Response{protocol=");
        sbA.append(this.b);
        sbA.append(", code=");
        sbA.append(this.c);
        sbA.append(", message=");
        sbA.append(this.d);
        sbA.append(", url=");
        sbA.append(this.a.a);
        sbA.append('}');
        return sbA.toString();
    }

    public static class a {
        public yv2 a;
        public sl2 b;
        public int c;
        public String d;
        public o81 e;
        public z81.a f;
        public qx2 g;
        public nx2 h;
        public nx2 i;
        public nx2 j;
        public long k;
        public long l;

        public a() {
            this.c = -1;
            this.f = new z81.a();
        }

        public final nx2 a() {
            if (this.a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.b == null) {
                throw new IllegalStateException("protocol == null");
            }
            if (this.c >= 0) {
                if (this.d != null) {
                    return new nx2(this);
                }
                throw new IllegalStateException("message == null");
            }
            StringBuilder sbA = p12.a("code < 0: ");
            sbA.append(this.c);
            throw new IllegalStateException(sbA.toString());
        }

        public final a b(nx2 nx2Var) {
            if (nx2Var != null) {
                c("cacheResponse", nx2Var);
            }
            this.i = nx2Var;
            return this;
        }

        public final void c(String str, nx2 nx2Var) {
            if (nx2Var.g != null) {
                throw new IllegalArgumentException(th3.a(str, ".body != null"));
            }
            if (nx2Var.h != null) {
                throw new IllegalArgumentException(th3.a(str, ".networkResponse != null"));
            }
            if (nx2Var.i != null) {
                throw new IllegalArgumentException(th3.a(str, ".cacheResponse != null"));
            }
            if (nx2Var.j != null) {
                throw new IllegalArgumentException(th3.a(str, ".priorResponse != null"));
            }
        }

        public a(nx2 nx2Var) {
            this.c = -1;
            this.a = nx2Var.a;
            this.b = nx2Var.b;
            this.c = nx2Var.c;
            this.d = nx2Var.d;
            this.e = nx2Var.e;
            this.f = nx2Var.f.e();
            this.g = nx2Var.g;
            this.h = nx2Var.h;
            this.i = nx2Var.i;
            this.j = nx2Var.j;
            this.k = nx2Var.k;
            this.l = nx2Var.l;
        }
    }
}
