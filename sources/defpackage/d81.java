package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.logging.Logger;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes3.dex */
public final class d81 implements hd3 {
    public final tq2 b;
    public final Inflater c;
    public final hi1 d;
    public int a = 0;
    public final CRC32 e = new CRC32();

    public d81(hd3 hd3Var) {
        if (hd3Var == null) {
            throw new IllegalArgumentException("source == null");
        }
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        Logger logger = sb2.a;
        tq2 tq2Var = new tq2(hd3Var);
        this.b = tq2Var;
        this.d = new hi1(tq2Var, inflater);
    }

    public final void a(String str, int i, int i2) throws IOException {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", str, Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public final void b(fs fsVar, long j, long j2) {
        t53 t53Var = fsVar.a;
        while (true) {
            int i = t53Var.c;
            int i2 = t53Var.b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            t53Var = t53Var.f;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) t53Var.b) + j);
            int iMin = (int) Math.min(t53Var.c - i3, j2);
            this.e.update(t53Var.a, i3, iMin);
            j2 -= (long) iMin;
            t53Var = t53Var.f;
            j = 0;
        }
    }

    @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.close();
    }

    @Override // defpackage.hd3
    public final long f(fs fsVar, long j) throws IOException {
        long j2;
        if (j < 0) {
            throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
        }
        if (j == 0) {
            return 0L;
        }
        if (this.a == 0) {
            this.b.Q(10L);
            byte bN = this.b.a.N(3L);
            boolean z = ((bN >> 1) & 1) == 1;
            if (z) {
                b(this.b.a, 0L, 10L);
            }
            a("ID1ID2", 8075, this.b.readShort());
            this.b.skip(8L);
            if (((bN >> 2) & 1) == 1) {
                this.b.Q(2L);
                if (z) {
                    b(this.b.a, 0L, 2L);
                }
                long jC0 = this.b.a.c0();
                this.b.Q(jC0);
                if (z) {
                    j2 = jC0;
                    b(this.b.a, 0L, jC0);
                } else {
                    j2 = jC0;
                }
                this.b.skip(j2);
            }
            if (((bN >> 3) & 1) == 1) {
                long jA = this.b.a((byte) 0, 0L, Long.MAX_VALUE);
                if (jA == -1) {
                    throw new EOFException();
                }
                if (z) {
                    b(this.b.a, 0L, jA + 1);
                }
                this.b.skip(jA + 1);
            }
            if (((bN >> 4) & 1) == 1) {
                long jA2 = this.b.a((byte) 0, 0L, Long.MAX_VALUE);
                if (jA2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    b(this.b.a, 0L, jA2 + 1);
                }
                this.b.skip(jA2 + 1);
            }
            if (z) {
                tq2 tq2Var = this.b;
                tq2Var.Q(2L);
                a("FHCRC", tq2Var.a.c0(), (short) this.e.getValue());
                this.e.reset();
            }
            this.a = 1;
        }
        if (this.a == 1) {
            long j3 = fsVar.b;
            long jF = this.d.f(fsVar, j);
            if (jF != -1) {
                b(fsVar, j3, jF);
                return jF;
            }
            this.a = 2;
        }
        if (this.a == 2) {
            tq2 tq2Var2 = this.b;
            tq2Var2.Q(4L);
            a("CRC", tq2Var2.a.b0(), (int) this.e.getValue());
            tq2 tq2Var3 = this.b;
            tq2Var3.Q(4L);
            a("ISIZE", tq2Var3.a.b0(), (int) this.c.getBytesWritten());
            this.a = 3;
            if (!this.b.q()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // defpackage.hd3
    public final ll3 timeout() {
        return this.b.timeout();
    }
}
