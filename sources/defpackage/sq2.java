package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class sq2 implements is {
    public final fs a = new fs();
    public final dc3 b;
    public boolean c;

    public sq2(dc3 dc3Var) {
        if (dc3Var == null) {
            throw new NullPointerException("sink == null");
        }
        this.b = dc3Var;
    }

    @Override // defpackage.is
    public final is C(String str) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        fs fsVar = this.a;
        fsVar.getClass();
        fsVar.v0(str, 0, str.length());
        w();
        return this;
    }

    @Override // defpackage.is
    public final is G(kt ktVar) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.l0(ktVar);
        w();
        return this;
    }

    @Override // defpackage.is
    public final is H(long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.H(j);
        w();
        return this;
    }

    @Override // defpackage.is
    public final is S(long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.S(j);
        w();
        return this;
    }

    @Override // defpackage.is
    public final OutputStream T() {
        return new a();
    }

    @Override // defpackage.dc3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.c) {
            return;
        }
        Throwable th = null;
        try {
            fs fsVar = this.a;
            long j = fsVar.b;
            if (j > 0) {
                this.b.write(fsVar, j);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.b.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.c = true;
        if (th == null) {
            return;
        }
        Charset charset = qs3.a;
        throw th;
    }

    @Override // defpackage.is, defpackage.dc3, java.io.Flushable
    public final void flush() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        fs fsVar = this.a;
        long j = fsVar.b;
        if (j > 0) {
            this.b.write(fsVar, j);
        }
        this.b.flush();
    }

    @Override // defpackage.is
    public final fs h() {
        return this.a;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    @Override // defpackage.is
    public final is m() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        fs fsVar = this.a;
        long j = fsVar.b;
        if (j > 0) {
            this.b.write(fsVar, j);
        }
        return this;
    }

    @Override // defpackage.is
    public final is n(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.s0(i);
        w();
        return this;
    }

    @Override // defpackage.is
    public final is o(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.r0(i);
        w();
        return this;
    }

    @Override // defpackage.is
    public final is r(int i) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.o0(i);
        w();
        return this;
    }

    @Override // defpackage.dc3
    public final ll3 timeout() {
        return this.b.timeout();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("buffer(");
        sbA.append(this.b);
        sbA.append(")");
        return sbA.toString();
    }

    @Override // defpackage.is
    public final long v(hd3 hd3Var) {
        if (hd3Var == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jF = hd3Var.f(this.a, 8192L);
            if (jF == -1) {
                return j;
            }
            j += jF;
            w();
        }
    }

    @Override // defpackage.is
    public final is w() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jY = this.a.y();
        if (jY > 0) {
            this.b.write(this.a, jY);
        }
        return this;
    }

    @Override // defpackage.dc3
    public final void write(fs fsVar, long j) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        this.a.write(fsVar, j);
        w();
    }

    public class a extends OutputStream {
        public a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            sq2.this.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() {
            sq2 sq2Var = sq2.this;
            if (sq2Var.c) {
                return;
            }
            sq2Var.flush();
        }

        public final String toString() {
            return sq2.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public final void write(int i) throws IOException {
            sq2 sq2Var = sq2.this;
            if (sq2Var.c) {
                throw new IOException("closed");
            }
            sq2Var.a.o0((byte) i);
            sq2.this.w();
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) throws IOException {
            sq2 sq2Var = sq2.this;
            if (!sq2Var.c) {
                sq2Var.a.n0(bArr, i, i2);
                sq2.this.w();
                return;
            }
            throw new IOException("closed");
        }
    }

    @Override // defpackage.is
    public final is write(byte[] bArr) {
        if (!this.c) {
            this.a.m0(bArr);
            w();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // defpackage.is
    public final is write(byte[] bArr, int i, int i2) {
        if (!this.c) {
            this.a.n0(bArr, i, i2);
            w();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (!this.c) {
            int iWrite = this.a.write(byteBuffer);
            w();
            return iWrite;
        }
        throw new IllegalStateException("closed");
    }
}
