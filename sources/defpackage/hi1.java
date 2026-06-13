package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class hi1 implements hd3 {
    public final js a;
    public final Inflater b;
    public int c;
    public boolean d;

    public hi1(js jsVar, Inflater inflater) {
        this.a = jsVar;
        this.b = inflater;
    }

    public final boolean a() {
        if (!this.b.needsInput()) {
            return false;
        }
        b();
        if (this.b.getRemaining() != 0) {
            throw new IllegalStateException("?");
        }
        if (this.a.q()) {
            return true;
        }
        t53 t53Var = this.a.h().a;
        int i = t53Var.c;
        int i2 = t53Var.b;
        int i3 = i - i2;
        this.c = i3;
        this.b.setInput(t53Var.a, i2, i3);
        return false;
    }

    public final void b() {
        int i = this.c;
        if (i == 0) {
            return;
        }
        int remaining = i - this.b.getRemaining();
        this.c -= remaining;
        this.a.skip(remaining);
    }

    @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.d) {
            return;
        }
        this.b.end();
        this.d = true;
        this.a.close();
    }

    @Override // defpackage.hd3
    public final long f(fs fsVar, long j) throws IOException {
        boolean zA;
        if (j < 0) {
            throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
        }
        if (this.d) {
            throw new IllegalStateException("closed");
        }
        if (j == 0) {
            return 0L;
        }
        do {
            zA = a();
            try {
                t53 t53VarK0 = fsVar.k0(1);
                int iInflate = this.b.inflate(t53VarK0.a, t53VarK0.c, (int) Math.min(j, 8192 - t53VarK0.c));
                if (iInflate > 0) {
                    t53VarK0.c += iInflate;
                    long j2 = iInflate;
                    fsVar.b += j2;
                    return j2;
                }
                if (!this.b.finished() && !this.b.needsDictionary()) {
                }
                b();
                if (t53VarK0.b != t53VarK0.c) {
                    return -1L;
                }
                fsVar.a = t53VarK0.a();
                y53.k(t53VarK0);
                return -1L;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        } while (!zA);
        throw new EOFException("source exhausted prematurely");
    }

    @Override // defpackage.hd3
    public final ll3 timeout() {
        return this.a.timeout();
    }
}
