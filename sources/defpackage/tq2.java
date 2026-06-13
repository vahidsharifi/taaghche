package defpackage;

import androidx.exifinterface.media.ExifInterface;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class tq2 implements js {
    public final fs a = new fs();
    public final hd3 b;
    public boolean c;

    public tq2(hd3 hd3Var) {
        if (hd3Var == null) {
            throw new NullPointerException("source == null");
        }
        this.b = hd3Var;
    }

    @Override // defpackage.js
    public final String A(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(v1.c("limit < 0: ", j));
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jA = a((byte) 10, 0L, j2);
        if (jA != -1) {
            return this.a.h0(jA);
        }
        if (j2 < Long.MAX_VALUE && c(j2) && this.a.N(j2 - 1) == 13 && c(1 + j2) && this.a.N(j2) == 10) {
            return this.a.h0(j2);
        }
        fs fsVar = new fs();
        fs fsVar2 = this.a;
        fsVar2.I(fsVar, 0L, Math.min(32L, fsVar2.b));
        StringBuilder sbA = p12.a("\\n not found: limit=");
        sbA.append(Math.min(this.a.b, j));
        sbA.append(" content=");
        sbA.append(fsVar.Z().l());
        sbA.append((char) 8230);
        throw new EOFException(sbA.toString());
    }

    @Override // defpackage.js
    public final long D(dc3 dc3Var) {
        long j = 0;
        while (this.b.f(this.a, 8192L) != -1) {
            long jY = this.a.y();
            if (jY > 0) {
                j += jY;
                ((fs) dc3Var).write(this.a, jY);
            }
        }
        fs fsVar = this.a;
        long j2 = fsVar.b;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        ((fs) dc3Var).write(fsVar, j2);
        return j3;
    }

    @Override // defpackage.js
    public final String F(Charset charset) {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.a.v(this.b);
        return this.a.F(charset);
    }

    @Override // defpackage.js
    public final long J(kt ktVar) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        while (true) {
            long jV = this.a.V(ktVar, jMax);
            if (jV != -1) {
                return jV;
            }
            fs fsVar = this.a;
            long j = fsVar.b;
            if (this.b.f(fsVar, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j);
        }
    }

    @Override // defpackage.js
    public final String K() {
        return A(Long.MAX_VALUE);
    }

    @Override // defpackage.js
    public final void Q(long j) throws EOFException {
        if (!c(j)) {
            throw new EOFException();
        }
    }

    @Override // defpackage.js
    public final long U() throws EOFException {
        byte bN;
        Q(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!c(i2)) {
                break;
            }
            bN = this.a.N(i);
            if ((bN < 48 || bN > 57) && ((bN < 97 || bN > 102) && (bN < 65 || bN > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bN)));
        }
        return this.a.U();
    }

    @Override // defpackage.js
    public final boolean W(kt ktVar) {
        byte[] bArr = ktVar.a;
        int length = bArr.length;
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        if (length < 0 || bArr.length - 0 < length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            long j = ((long) i) + 0;
            if (!c(1 + j)) {
                return false;
            }
            if (this.a.N(j) != ktVar.a[0 + i]) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.js
    public final InputStream Y() {
        return new a();
    }

    public final long a(byte b, long j, long j2) {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        long jMax = 0;
        if (j2 < 0) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", 0L, Long.valueOf(j2)));
        }
        while (jMax < j2) {
            long jR = this.a.R(b, jMax, j2);
            if (jR != -1) {
                return jR;
            }
            fs fsVar = this.a;
            long j3 = fsVar.b;
            if (j3 >= j2 || this.b.f(fsVar, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j3);
        }
        return -1L;
    }

    public final void b(byte[] bArr) throws EOFException {
        try {
            Q(bArr.length);
            this.a.a0(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                fs fsVar = this.a;
                long j = fsVar.b;
                if (j <= 0) {
                    throw e;
                }
                int i2 = fsVar.read(bArr, i, (int) j);
                if (i2 == -1) {
                    throw new AssertionError();
                }
                i += i2;
            }
        }
    }

    @Override // defpackage.js
    public final boolean c(long j) {
        fs fsVar;
        if (j < 0) {
            throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        do {
            fsVar = this.a;
            if (fsVar.b >= j) {
                return true;
            }
        } while (this.b.f(fsVar, 8192L) != -1);
        return false;
    }

    @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.close();
        this.a.b();
    }

    @Override // defpackage.js
    public final kt d(long j) throws EOFException {
        Q(j);
        return this.a.d(j);
    }

    @Override // defpackage.hd3
    public final long f(fs fsVar, long j) {
        if (fsVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
        }
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        fs fsVar2 = this.a;
        if (fsVar2.b == 0 && this.b.f(fsVar2, 8192L) == -1) {
            return -1L;
        }
        return this.a.f(fsVar, Math.min(j, this.a.b));
    }

    @Override // defpackage.js, defpackage.is
    public final fs h() {
        return this.a;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.c;
    }

    @Override // defpackage.js
    public final byte[] p() {
        this.a.v(this.b);
        return this.a.p();
    }

    @Override // defpackage.js
    public final boolean q() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        return this.a.q() && this.b.f(this.a, 8192L) == -1;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        fs fsVar = this.a;
        if (fsVar.b == 0 && this.b.f(fsVar, 8192L) == -1) {
            return -1;
        }
        return this.a.read(byteBuffer);
    }

    @Override // defpackage.js
    public final byte readByte() throws EOFException {
        Q(1L);
        return this.a.readByte();
    }

    @Override // defpackage.js
    public final int readInt() throws EOFException {
        Q(4L);
        return this.a.readInt();
    }

    @Override // defpackage.js
    public final short readShort() throws EOFException {
        Q(2L);
        return this.a.readShort();
    }

    @Override // defpackage.js
    public final int s(rc2 rc2Var) throws EOFException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        do {
            int iI0 = this.a.i0(rc2Var, true);
            if (iI0 == -1) {
                return -1;
            }
            if (iI0 != -2) {
                this.a.skip(rc2Var.a[iI0].V());
                return iI0;
            }
        } while (this.b.f(this.a, 8192L) != -1);
        return -1;
    }

    @Override // defpackage.js
    public final void skip(long j) throws EOFException {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            fs fsVar = this.a;
            if (fsVar.b == 0 && this.b.f(fsVar, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.a.b);
            this.a.skip(jMin);
            j -= jMin;
        }
    }

    @Override // defpackage.hd3
    public final ll3 timeout() {
        return this.b.timeout();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("buffer(");
        sbA.append(this.b);
        sbA.append(")");
        return sbA.toString();
    }

    @Override // defpackage.js
    public final long z() throws EOFException {
        byte bN;
        Q(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!c(i2)) {
                break;
            }
            bN = this.a.N(i);
            if ((bN < 48 || bN > 57) && !(i == 0 && bN == 45)) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(bN)));
        }
        return this.a.z();
    }

    public class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            tq2 tq2Var = tq2.this;
            if (tq2Var.c) {
                throw new IOException("closed");
            }
            return (int) Math.min(tq2Var.a.b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            tq2.this.close();
        }

        @Override // java.io.InputStream
        public final int read() throws IOException {
            tq2 tq2Var = tq2.this;
            if (tq2Var.c) {
                throw new IOException("closed");
            }
            fs fsVar = tq2Var.a;
            if (fsVar.b == 0 && tq2Var.b.f(fsVar, 8192L) == -1) {
                return -1;
            }
            return tq2.this.a.readByte() & ExifInterface.MARKER;
        }

        public final String toString() {
            return tq2.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) throws IOException {
            if (!tq2.this.c) {
                qs3.a(bArr.length, i, i2);
                tq2 tq2Var = tq2.this;
                fs fsVar = tq2Var.a;
                if (fsVar.b == 0 && tq2Var.b.f(fsVar, 8192L) == -1) {
                    return -1;
                }
                return tq2.this.a.read(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }
}
