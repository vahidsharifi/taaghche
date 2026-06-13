package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class td implements hd3 {
    public final /* synthetic */ hd3 a;
    public final /* synthetic */ ud b;

    public td(ud udVar, hd3 hd3Var) {
        this.b = udVar;
        this.a = hd3Var;
    }

    @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.i();
        try {
            try {
                this.a.close();
                this.b.k(true);
            } catch (IOException e) {
                throw this.b.j(e);
            }
        } catch (Throwable th) {
            this.b.k(false);
            throw th;
        }
    }

    @Override // defpackage.hd3
    public final long f(fs fsVar, long j) throws IOException {
        this.b.i();
        try {
            try {
                long jF = this.a.f(fsVar, j);
                this.b.k(true);
                return jF;
            } catch (IOException e) {
                throw this.b.j(e);
            }
        } catch (Throwable th) {
            this.b.k(false);
            throw th;
        }
    }

    @Override // defpackage.hd3
    public final ll3 timeout() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("AsyncTimeout.source(");
        sbA.append(this.a);
        sbA.append(")");
        return sbA.toString();
    }
}
