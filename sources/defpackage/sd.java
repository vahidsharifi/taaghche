package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class sd implements dc3 {
    public final /* synthetic */ dc3 a;
    public final /* synthetic */ ud b;

    public sd(ud udVar, dc3 dc3Var) {
        this.b = udVar;
        this.a = dc3Var;
    }

    @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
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

    @Override // defpackage.dc3, java.io.Flushable
    public final void flush() throws IOException {
        this.b.i();
        try {
            try {
                this.a.flush();
                this.b.k(true);
            } catch (IOException e) {
                throw this.b.j(e);
            }
        } catch (Throwable th) {
            this.b.k(false);
            throw th;
        }
    }

    @Override // defpackage.dc3
    public final ll3 timeout() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("AsyncTimeout.sink(");
        sbA.append(this.a);
        sbA.append(")");
        return sbA.toString();
    }

    @Override // defpackage.dc3
    public final void write(fs fsVar, long j) throws IOException {
        qs3.a(fsVar.b, 0L, j);
        while (true) {
            long j2 = 0;
            if (j <= 0) {
                return;
            }
            t53 t53Var = fsVar.a;
            while (true) {
                if (j2 >= 65536) {
                    break;
                }
                j2 += (long) (t53Var.c - t53Var.b);
                if (j2 >= j) {
                    j2 = j;
                    break;
                }
                t53Var = t53Var.f;
            }
            this.b.i();
            try {
                try {
                    this.a.write(fsVar, j2);
                    j -= j2;
                    this.b.k(true);
                } catch (IOException e) {
                    throw this.b.j(e);
                }
            } catch (Throwable th) {
                this.b.k(false);
                throw th;
            }
        }
    }
}
