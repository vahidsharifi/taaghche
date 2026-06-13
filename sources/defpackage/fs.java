package defpackage;

import androidx.exifinterface.media.ExifInterface;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.MediaPeriodQueue;
import com.google.android.exoplayer2.extractor.mp3.IndexSeeker;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class fs implements js, is, Cloneable, ByteChannel {
    public static final byte[] c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    public t53 a;
    public long b;

    public class a extends OutputStream {
        public a() {
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public final void flush() {
        }

        public final String toString() {
            return fs.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public final void write(int i) {
            fs.this.o0((byte) i);
        }

        @Override // java.io.OutputStream
        public final void write(byte[] bArr, int i, int i2) {
            fs.this.n0(bArr, i, i2);
        }
    }

    public class b extends InputStream {
        public b() {
        }

        @Override // java.io.InputStream
        public final int available() {
            return (int) Math.min(fs.this.b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.InputStream
        public final int read() {
            fs fsVar = fs.this;
            if (fsVar.b > 0) {
                return fsVar.readByte() & ExifInterface.MARKER;
            }
            return -1;
        }

        public final String toString() {
            return fs.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) {
            return fs.this.read(bArr, i, i2);
        }
    }

    @Override // defpackage.js
    public final String A(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException(v1.c("limit < 0: ", j));
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jR = R((byte) 10, 0L, j2);
        if (jR != -1) {
            return h0(jR);
        }
        if (j2 < this.b && N(j2 - 1) == 13 && N(j2) == 10) {
            return h0(j2);
        }
        fs fsVar = new fs();
        I(fsVar, 0L, Math.min(32L, this.b));
        StringBuilder sbA = p12.a("\\n not found: limit=");
        sbA.append(Math.min(this.b, j));
        sbA.append(" content=");
        sbA.append(fsVar.Z().l());
        sbA.append((char) 8230);
        throw new EOFException(sbA.toString());
    }

    @Override // defpackage.is
    public final is C(String str) {
        v0(str, 0, str.length());
        return this;
    }

    @Override // defpackage.js
    public final long D(dc3 dc3Var) {
        long j = this.b;
        if (j > 0) {
            ((fs) dc3Var).write(this, j);
        }
        return j;
    }

    @Override // defpackage.js
    public final String F(Charset charset) {
        try {
            return d0(this.b, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.is
    public final /* bridge */ /* synthetic */ is G(kt ktVar) {
        l0(ktVar);
        return this;
    }

    public final fs I(fs fsVar, long j, long j2) {
        if (fsVar == null) {
            throw new IllegalArgumentException("out == null");
        }
        qs3.a(this.b, j, j2);
        if (j2 == 0) {
            return this;
        }
        fsVar.b += j2;
        t53 t53Var = this.a;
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
            t53 t53VarC = t53Var.c();
            int i3 = (int) (((long) t53VarC.b) + j);
            t53VarC.b = i3;
            t53VarC.c = Math.min(i3 + ((int) j2), t53VarC.c);
            t53 t53Var2 = fsVar.a;
            if (t53Var2 == null) {
                t53VarC.g = t53VarC;
                t53VarC.f = t53VarC;
                fsVar.a = t53VarC;
            } else {
                t53Var2.g.b(t53VarC);
            }
            j2 -= (long) (t53VarC.c - t53VarC.b);
            t53Var = t53Var.f;
            j = 0;
        }
        return this;
    }

    @Override // defpackage.js
    public final long J(kt ktVar) {
        return V(ktVar, 0L);
    }

    @Override // defpackage.js
    public final String K() {
        return A(Long.MAX_VALUE);
    }

    public final byte N(long j) {
        int i;
        qs3.a(this.b, j, 1L);
        long j2 = this.b;
        if (j2 - j <= j) {
            long j3 = j - j2;
            t53 t53Var = this.a;
            do {
                t53Var = t53Var.g;
                int i2 = t53Var.c;
                i = t53Var.b;
                j3 += (long) (i2 - i);
            } while (j3 < 0);
            return t53Var.a[i + ((int) j3)];
        }
        t53 t53Var2 = this.a;
        while (true) {
            int i3 = t53Var2.c;
            int i4 = t53Var2.b;
            long j4 = i3 - i4;
            if (j < j4) {
                return t53Var2.a[i4 + ((int) j)];
            }
            j -= j4;
            t53Var2 = t53Var2.f;
        }
    }

    @Override // defpackage.js
    public final void Q(long j) throws EOFException {
        if (this.b < j) {
            throw new EOFException();
        }
    }

    public final long R(byte b2, long j, long j2) {
        t53 t53Var;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.b), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.b;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (t53Var = this.a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                t53Var = t53Var.g;
                j4 -= (long) (t53Var.c - t53Var.b);
            }
        } else {
            while (true) {
                long j6 = ((long) (t53Var.c - t53Var.b)) + j3;
                if (j6 >= j) {
                    break;
                }
                t53Var = t53Var.f;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = t53Var.a;
            int iMin = (int) Math.min(t53Var.c, (((long) t53Var.b) + j5) - j4);
            for (int i = (int) ((((long) t53Var.b) + j7) - j4); i < iMin; i++) {
                if (bArr[i] == b2) {
                    return ((long) (i - t53Var.b)) + j4;
                }
            }
            j4 += (long) (t53Var.c - t53Var.b);
            t53Var = t53Var.f;
            j7 = j4;
        }
        return -1L;
    }

    @Override // defpackage.is
    public final OutputStream T() {
        return new a();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009b A[EDGE_INSN: B:45:0x009b->B:38:0x009b BREAK  A[LOOP:0: B:5:0x000b->B:47:?], SYNTHETIC] */
    @Override // defpackage.js
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long U() {
        /*
            r15 = this;
            long r0 = r15.b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto La2
            r0 = 0
            r1 = 0
            r4 = r2
        Lb:
            t53 r6 = r15.a
            byte[] r7 = r6.a
            int r8 = r6.b
            int r9 = r6.c
        L13:
            if (r8 >= r9) goto L87
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L39
        L22:
            r11 = 97
            if (r10 < r11) goto L2d
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2d
            int r11 = r10 + (-97)
            goto L37
        L2d:
            r11 = 65
            if (r10 < r11) goto L6c
            r11 = 70
            if (r10 > r11) goto L6c
            int r11 = r10 + (-65)
        L37:
            int r11 = r11 + 10
        L39:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L49
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L49:
            fs r0 = new fs
            r0.<init>()
            fs r0 = r0.H(r4)
            r0.o0(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r2 = "Number too large: "
            java.lang.StringBuilder r2 = defpackage.p12.a(r2)
            java.lang.String r0 = r0.e0()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L6c:
            if (r0 == 0) goto L70
            r1 = 1
            goto L87
        L70:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.StringBuilder r1 = defpackage.p12.a(r1)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L87:
            if (r8 != r9) goto L93
            t53 r7 = r6.a()
            r15.a = r7
            defpackage.y53.k(r6)
            goto L95
        L93:
            r6.b = r8
        L95:
            if (r1 != 0) goto L9b
            t53 r6 = r15.a
            if (r6 != 0) goto Lb
        L9b:
            long r1 = r15.b
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.b = r1
            return r4
        La2:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            goto Lab
        Laa:
            throw r0
        Lab:
            goto Laa
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs.U():long");
    }

    public final long V(kt ktVar, long j) {
        int i;
        int i2;
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        t53 t53Var = this.a;
        if (t53Var == null) {
            return -1L;
        }
        long j3 = this.b;
        if (j3 - j < j) {
            while (j3 > j) {
                t53Var = t53Var.g;
                j3 -= (long) (t53Var.c - t53Var.b);
            }
        } else {
            while (true) {
                long j4 = ((long) (t53Var.c - t53Var.b)) + j2;
                if (j4 >= j) {
                    break;
                }
                t53Var = t53Var.f;
                j2 = j4;
            }
            j3 = j2;
        }
        if (ktVar.V() == 2) {
            byte bJ = ktVar.j(0);
            byte bJ2 = ktVar.j(1);
            while (j3 < this.b) {
                byte[] bArr = t53Var.a;
                i = (int) ((((long) t53Var.b) + j) - j3);
                int i3 = t53Var.c;
                while (i < i3) {
                    byte b2 = bArr[i];
                    if (b2 == bJ || b2 == bJ2) {
                        i2 = t53Var.b;
                        return ((long) (i - i2)) + j3;
                    }
                    i++;
                }
                j3 += (long) (t53Var.c - t53Var.b);
                t53Var = t53Var.f;
                j = j3;
            }
            return -1L;
        }
        byte[] bArrX = ktVar.x();
        while (j3 < this.b) {
            byte[] bArr2 = t53Var.a;
            i = (int) ((((long) t53Var.b) + j) - j3);
            int i4 = t53Var.c;
            while (i < i4) {
                byte b3 = bArr2[i];
                for (byte b4 : bArrX) {
                    if (b3 == b4) {
                        i2 = t53Var.b;
                        return ((long) (i - i2)) + j3;
                    }
                }
                i++;
            }
            j3 += (long) (t53Var.c - t53Var.b);
            t53Var = t53Var.f;
            j = j3;
        }
        return -1L;
    }

    @Override // defpackage.js
    public final boolean W(kt ktVar) {
        byte[] bArr = ktVar.a;
        int length = bArr.length;
        if (length < 0 || this.b - 0 < length || bArr.length - 0 < length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (N(((long) i) + 0) != ktVar.a[0 + i]) {
                return false;
            }
        }
        return true;
    }

    public final byte[] X(long j) throws EOFException {
        qs3.a(this.b, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException(v1.c("byteCount > Integer.MAX_VALUE: ", j));
        }
        byte[] bArr = new byte[(int) j];
        a0(bArr);
        return bArr;
    }

    @Override // defpackage.js
    public final InputStream Y() {
        return new b();
    }

    public final kt Z() {
        return new kt(p());
    }

    public final void a0(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int i2 = read(bArr, i, bArr.length - i);
            if (i2 == -1) {
                throw new EOFException();
            }
            i += i2;
        }
    }

    public final void b() {
        try {
            skip(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final int b0() {
        int i = readInt();
        Charset charset = qs3.a;
        return ((i & 255) << 24) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((65280 & i) << 8);
    }

    @Override // defpackage.js
    public final boolean c(long j) {
        return this.b >= j;
    }

    public final short c0() {
        short s = readShort();
        Charset charset = qs3.a;
        int i = s & 65535;
        return (short) (((i & 255) << 8) | ((65280 & i) >>> 8));
    }

    @Override // defpackage.hd3, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.js
    public final kt d(long j) {
        return new kt(X(j));
    }

    public final String d0(long j, Charset charset) {
        qs3.a(this.b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException(v1.c("byteCount > Integer.MAX_VALUE: ", j));
        }
        if (j == 0) {
            return "";
        }
        t53 t53Var = this.a;
        int i = t53Var.b;
        if (((long) i) + j > t53Var.c) {
            return new String(X(j), charset);
        }
        String str = new String(t53Var.a, i, (int) j, charset);
        int i2 = (int) (((long) t53Var.b) + j);
        t53Var.b = i2;
        this.b -= j;
        if (i2 == t53Var.c) {
            this.a = t53Var.a();
            y53.k(t53Var);
        }
        return str;
    }

    public final String e0() {
        try {
            return d0(this.b, qs3.a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs)) {
            return false;
        }
        fs fsVar = (fs) obj;
        long j = this.b;
        if (j != fsVar.b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        t53 t53Var = this.a;
        t53 t53Var2 = fsVar.a;
        int i = t53Var.b;
        int i2 = t53Var2.b;
        while (j2 < this.b) {
            long jMin = Math.min(t53Var.c - i, t53Var2.c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (t53Var.a[i] != t53Var2.a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == t53Var.c) {
                t53Var = t53Var.f;
                i = t53Var.b;
            }
            if (i2 == t53Var2.c) {
                t53Var2 = t53Var2.f;
                i2 = t53Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // defpackage.hd3
    public final long f(fs fsVar, long j) {
        if (fsVar == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException(v1.c("byteCount < 0: ", j));
        }
        long j2 = this.b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        fsVar.write(this, j);
        return j;
    }

    public final String f0(long j) {
        return d0(j, qs3.a);
    }

    @Override // defpackage.is, defpackage.dc3, java.io.Flushable
    public final void flush() {
    }

    public final int g0() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.b == 0) {
            throw new EOFException();
        }
        byte bN = N(0L);
        if ((bN & 128) == 0) {
            i = bN & 127;
            i2 = 1;
            i3 = 0;
        } else if ((bN & 224) == 192) {
            i = bN & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bN & 240) == 224) {
            i = bN & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bN & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i = bN & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (this.b < j) {
            StringBuilder sbE = wc0.e("size < ", i2, ": ");
            sbE.append(this.b);
            sbE.append(" (to read code point prefixed 0x");
            sbE.append(Integer.toHexString(bN));
            sbE.append(")");
            throw new EOFException(sbE.toString());
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bN2 = N(j2);
            if ((bN2 & 192) != 128) {
                skip(j2);
                return 65533;
            }
            i = (i << 6) | (bN2 & 63);
        }
        skip(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((i < 55296 || i > 57343) && i >= i3) {
            return i;
        }
        return 65533;
    }

    @Override // defpackage.js, defpackage.is
    public final fs h() {
        return this;
    }

    public final String h0(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (N(j2) == 13) {
                String strF0 = f0(j2);
                skip(2L);
                return strF0;
            }
        }
        String strF02 = f0(j);
        skip(1L);
        return strF02;
    }

    public final int hashCode() {
        t53 t53Var = this.a;
        if (t53Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = t53Var.c;
            for (int i3 = t53Var.b; i3 < i2; i3++) {
                i = (i * 31) + t53Var.a[i3];
            }
            t53Var = t53Var.f;
        } while (t53Var != this.a);
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        if (r19 == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        return r11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int i0(defpackage.rc2 r18, boolean r19) {
        /*
            r17 = this;
            r0 = r18
            r1 = r17
            t53 r2 = r1.a
            r3 = -2
            if (r2 != 0) goto L13
            if (r19 == 0) goto Lc
            return r3
        Lc:
            kt r2 = defpackage.kt.e
            int r0 = r0.indexOf(r2)
            return r0
        L13:
            byte[] r4 = r2.a
            int r5 = r2.b
            int r6 = r2.c
            int[] r0 = r0.b
            r7 = 0
            r8 = -1
            r10 = r2
            r9 = 0
            r11 = -1
        L20:
            int r12 = r9 + 1
            r9 = r0[r9]
            int r13 = r12 + 1
            r12 = r0[r12]
            if (r12 == r8) goto L2b
            r11 = r12
        L2b:
            if (r10 != 0) goto L2e
            goto L55
        L2e:
            r12 = 0
            if (r9 >= 0) goto L75
            int r9 = r9 * (-1)
            int r14 = r9 + r13
        L35:
            int r9 = r5 + 1
            r5 = r4[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r15 = r13 + 1
            r13 = r0[r13]
            if (r5 == r13) goto L42
            return r11
        L42:
            if (r15 != r14) goto L46
            r5 = 1
            goto L47
        L46:
            r5 = 0
        L47:
            if (r9 != r6) goto L62
            t53 r4 = r10.f
            int r6 = r4.b
            byte[] r9 = r4.a
            int r10 = r4.c
            if (r4 != r2) goto L5c
            if (r5 != 0) goto L59
        L55:
            if (r19 == 0) goto L58
            return r3
        L58:
            return r11
        L59:
            r4 = r9
            r9 = r12
            goto L68
        L5c:
            r16 = r9
            r9 = r4
            r4 = r16
            goto L68
        L62:
            r16 = r10
            r10 = r6
            r6 = r9
            r9 = r16
        L68:
            if (r5 == 0) goto L70
            r5 = r0[r15]
            r3 = r6
            r6 = r10
            r10 = r9
            goto L96
        L70:
            r5 = r6
            r6 = r10
            r13 = r15
            r10 = r9
            goto L35
        L75:
            int r14 = r5 + 1
            r5 = r4[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r15 = r13 + r9
        L7d:
            if (r13 != r15) goto L80
            return r11
        L80:
            r3 = r0[r13]
            if (r5 != r3) goto L9d
            int r13 = r13 + r9
            r5 = r0[r13]
            if (r14 != r6) goto L95
            t53 r10 = r10.f
            int r3 = r10.b
            byte[] r4 = r10.a
            int r6 = r10.c
            if (r10 != r2) goto L96
            r10 = r12
            goto L96
        L95:
            r3 = r14
        L96:
            if (r5 < 0) goto L99
            return r5
        L99:
            int r9 = -r5
            r5 = r3
            r3 = -2
            goto L20
        L9d:
            int r13 = r13 + 1
            r3 = -2
            goto L7d
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs.i0(rc2, boolean):int");
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final kt j0() {
        long j = this.b;
        if (j <= 2147483647L) {
            int i = (int) j;
            return i == 0 ? kt.e : new a63(this, i);
        }
        StringBuilder sbA = p12.a("size > Integer.MAX_VALUE: ");
        sbA.append(this.b);
        throw new IllegalArgumentException(sbA.toString());
    }

    public final t53 k0(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        t53 t53Var = this.a;
        if (t53Var == null) {
            t53 t53VarQ = y53.q();
            this.a = t53VarQ;
            t53VarQ.g = t53VarQ;
            t53VarQ.f = t53VarQ;
            return t53VarQ;
        }
        t53 t53Var2 = t53Var.g;
        if (t53Var2.c + i <= 8192 && t53Var2.e) {
            return t53Var2;
        }
        t53 t53VarQ2 = y53.q();
        t53Var2.b(t53VarQ2);
        return t53VarQ2;
    }

    public final fs l0(kt ktVar) {
        if (ktVar == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        ktVar.p0(this);
        return this;
    }

    @Override // defpackage.is
    public final is m() {
        return this;
    }

    public final fs m0(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        n0(bArr, 0, bArr.length);
        return this;
    }

    @Override // defpackage.is
    public final /* bridge */ /* synthetic */ is n(int i) {
        s0(i);
        return this;
    }

    public final fs n0(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        qs3.a(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            t53 t53VarK0 = k0(1);
            int iMin = Math.min(i3 - i, 8192 - t53VarK0.c);
            System.arraycopy(bArr, i, t53VarK0.a, t53VarK0.c, iMin);
            i += iMin;
            t53VarK0.c += iMin;
        }
        this.b += j;
        return this;
    }

    @Override // defpackage.is
    public final /* bridge */ /* synthetic */ is o(int i) {
        r0(i);
        return this;
    }

    public final fs o0(int i) {
        t53 t53VarK0 = k0(1);
        byte[] bArr = t53VarK0.a;
        int i2 = t53VarK0.c;
        t53VarK0.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.b++;
        return this;
    }

    @Override // defpackage.js
    public final byte[] p() {
        try {
            return X(this.b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // defpackage.is
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public final fs S(long j) {
        if (j == 0) {
            o0(48);
            return this;
        }
        boolean z = false;
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                v0("-9223372036854775808", 0, 20);
                return this;
            }
            z = true;
        }
        if (j >= 100000000) {
            i = j < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US ? j < 10000000000L ? j < C.NANOS_PER_SECOND ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= WorkRequest.MIN_BACKOFF_MILLIS) {
            i = j < 1000000 ? j < IndexSeeker.MIN_TIME_BETWEEN_POINTS_US ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        t53 t53VarK0 = k0(i);
        byte[] bArr = t53VarK0.a;
        int i2 = t53VarK0.c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = c[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        t53VarK0.c += i;
        this.b += (long) i;
        return this;
    }

    @Override // defpackage.js
    public final boolean q() {
        return this.b == 0;
    }

    @Override // defpackage.is
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public final fs H(long j) {
        if (j == 0) {
            o0(48);
            return this;
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        t53 t53VarK0 = k0(iNumberOfTrailingZeros);
        byte[] bArr = t53VarK0.a;
        int i = t53VarK0.c;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = c[(int) (15 & j)];
            j >>>= 4;
        }
        t53VarK0.c += iNumberOfTrailingZeros;
        this.b += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // defpackage.is
    public final /* bridge */ /* synthetic */ is r(int i) {
        o0(i);
        return this;
    }

    public final fs r0(int i) {
        t53 t53VarK0 = k0(4);
        byte[] bArr = t53VarK0.a;
        int i2 = t53VarK0.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        t53VarK0.c = i5 + 1;
        this.b += 4;
        return this;
    }

    public final int read(byte[] bArr, int i, int i2) {
        qs3.a(bArr.length, i, i2);
        t53 t53Var = this.a;
        if (t53Var == null) {
            return -1;
        }
        int iMin = Math.min(i2, t53Var.c - t53Var.b);
        System.arraycopy(t53Var.a, t53Var.b, bArr, i, iMin);
        int i3 = t53Var.b + iMin;
        t53Var.b = i3;
        this.b -= (long) iMin;
        if (i3 == t53Var.c) {
            this.a = t53Var.a();
            y53.k(t53Var);
        }
        return iMin;
    }

    @Override // defpackage.js
    public final byte readByte() {
        long j = this.b;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        t53 t53Var = this.a;
        int i = t53Var.b;
        int i2 = t53Var.c;
        int i3 = i + 1;
        byte b2 = t53Var.a[i];
        this.b = j - 1;
        if (i3 == i2) {
            this.a = t53Var.a();
            y53.k(t53Var);
        } else {
            t53Var.b = i3;
        }
        return b2;
    }

    @Override // defpackage.js
    public final int readInt() {
        long j = this.b;
        if (j < 4) {
            StringBuilder sbA = p12.a("size < 4: ");
            sbA.append(this.b);
            throw new IllegalStateException(sbA.toString());
        }
        t53 t53Var = this.a;
        int i = t53Var.b;
        int i2 = t53Var.c;
        if (i2 - i < 4) {
            return ((readByte() & ExifInterface.MARKER) << 24) | ((readByte() & ExifInterface.MARKER) << 16) | ((readByte() & ExifInterface.MARKER) << 8) | (readByte() & ExifInterface.MARKER);
        }
        byte[] bArr = t53Var.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & ExifInterface.MARKER) << 24) | ((bArr[i3] & ExifInterface.MARKER) << 16);
        int i6 = i4 + 1;
        int i7 = i5 | ((bArr[i4] & ExifInterface.MARKER) << 8);
        int i8 = i6 + 1;
        int i9 = i7 | (bArr[i6] & ExifInterface.MARKER);
        this.b = j - 4;
        if (i8 == i2) {
            this.a = t53Var.a();
            y53.k(t53Var);
        } else {
            t53Var.b = i8;
        }
        return i9;
    }

    @Override // defpackage.js
    public final short readShort() {
        long j = this.b;
        if (j < 2) {
            StringBuilder sbA = p12.a("size < 2: ");
            sbA.append(this.b);
            throw new IllegalStateException(sbA.toString());
        }
        t53 t53Var = this.a;
        int i = t53Var.b;
        int i2 = t53Var.c;
        if (i2 - i < 2) {
            return (short) (((readByte() & ExifInterface.MARKER) << 8) | (readByte() & ExifInterface.MARKER));
        }
        byte[] bArr = t53Var.a;
        int i3 = i + 1;
        int i4 = i3 + 1;
        int i5 = ((bArr[i] & ExifInterface.MARKER) << 8) | (bArr[i3] & ExifInterface.MARKER);
        this.b = j - 2;
        if (i4 == i2) {
            this.a = t53Var.a();
            y53.k(t53Var);
        } else {
            t53Var.b = i4;
        }
        return (short) i5;
    }

    @Override // defpackage.js
    public final int s(rc2 rc2Var) {
        int iI0 = i0(rc2Var, false);
        if (iI0 == -1) {
            return -1;
        }
        try {
            skip(rc2Var.a[iI0].V());
            return iI0;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    public final fs s0(int i) {
        t53 t53VarK0 = k0(2);
        byte[] bArr = t53VarK0.a;
        int i2 = t53VarK0.c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        t53VarK0.c = i3 + 1;
        this.b += 2;
        return this;
    }

    @Override // defpackage.js
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            if (this.a == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, r0.c - r0.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            t53 t53Var = this.a;
            int i = t53Var.b + iMin;
            t53Var.b = i;
            if (i == t53Var.c) {
                this.a = t53Var.a();
                y53.k(t53Var);
            }
        }
    }

    public final fs t0(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError(ad0.d("beginIndex < 0: ", i));
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            StringBuilder sbE = wc0.e("endIndex > string.length: ", i2, " > ");
            sbE.append(str.length());
            throw new IllegalArgumentException(sbE.toString());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(qs3.a)) {
            v0(str, i, i2);
            return this;
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        n0(bytes, 0, bytes.length);
        return this;
    }

    @Override // defpackage.hd3
    public final ll3 timeout() {
        return ll3.d;
    }

    public final String toString() {
        return j0().toString();
    }

    public final fs u0(String str) {
        v0(str, 0, str.length());
        return this;
    }

    @Override // defpackage.is
    public final long v(hd3 hd3Var) {
        if (hd3Var == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jF = hd3Var.f(this, 8192L);
            if (jF == -1) {
                return j;
            }
            j += jF;
        }
    }

    public final fs v0(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException(ad0.d("beginIndex < 0: ", i));
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            StringBuilder sbE = wc0.e("endIndex > string.length: ", i2, " > ");
            sbE.append(str.length());
            throw new IllegalArgumentException(sbE.toString());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                t53 t53VarK0 = k0(1);
                byte[] bArr = t53VarK0.a;
                int i3 = t53VarK0.c - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = t53VarK0.c;
                int i6 = (i3 + i) - i5;
                t53VarK0.c = i5 + i6;
                this.b += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    o0((cCharAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                    o0((cCharAt2 & '?') | 128);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    o0((cCharAt2 >> '\f') | 224);
                    o0(((cCharAt2 >> 6) & 63) | 128);
                    o0((cCharAt2 & '?') | 128);
                } else {
                    int i7 = i + 1;
                    char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        o0(63);
                        i = i7;
                    } else {
                        int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        o0((i8 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        o0(((i8 >> 12) & 63) | 128);
                        o0(((i8 >> 6) & 63) | 128);
                        o0((i8 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    @Override // defpackage.is
    public final is w() {
        return this;
    }

    public final fs w0(int i) {
        if (i < 128) {
            o0(i);
        } else if (i < 2048) {
            o0((i >> 6) | PsExtractor.AUDIO_STREAM);
            o0((i & 63) | 128);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                o0((i >> 12) | 224);
                o0(((i >> 6) & 63) | 128);
                o0((i & 63) | 128);
            } else {
                o0(63);
            }
        } else {
            if (i > 1114111) {
                StringBuilder sbA = p12.a("Unexpected code point: ");
                sbA.append(Integer.toHexString(i));
                throw new IllegalArgumentException(sbA.toString());
            }
            o0((i >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            o0(((i >> 12) & 63) | 128);
            o0(((i >> 6) & 63) | 128);
            o0((i & 63) | 128);
        }
        return this;
    }

    @Override // defpackage.is
    public final /* bridge */ /* synthetic */ is write(byte[] bArr) {
        m0(bArr);
        return this;
    }

    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public final fs clone() {
        fs fsVar = new fs();
        if (this.b == 0) {
            return fsVar;
        }
        t53 t53VarC = this.a.c();
        fsVar.a = t53VarC;
        t53VarC.g = t53VarC;
        t53VarC.f = t53VarC;
        t53 t53Var = this.a;
        while (true) {
            t53Var = t53Var.f;
            if (t53Var == this.a) {
                fsVar.b = this.b;
                return fsVar;
            }
            fsVar.a.g.b(t53Var.c());
        }
    }

    public final long y() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        t53 t53Var = this.a.g;
        int i = t53Var.c;
        return (i >= 8192 || !t53Var.e) ? j : j - ((long) (i - t53Var.b));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        r1 = new defpackage.fs().p0(r3);
        r1.o0(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
    
        if (r8 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        r1.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        r3 = defpackage.p12.a("Number too large: ");
        r3.append(r1.e0());
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0066, code lost:
    
        throw new java.lang.NumberFormatException(r3.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3  */
    @Override // defpackage.js
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long z() {
        /*
            r17 = this;
            r0 = r17
            long r1 = r0.b
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto Lbe
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            r5 = -7
            r7 = 0
            r8 = 0
            r9 = 0
        L14:
            t53 r10 = r0.a
            byte[] r11 = r10.a
            int r12 = r10.b
            int r13 = r10.c
        L1c:
            if (r12 >= r13) goto L97
            r14 = r11[r12]
            r15 = 48
            if (r14 < r15) goto L67
            r15 = 57
            if (r14 > r15) goto L67
            int r15 = 48 - r14
            int r16 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r16 < 0) goto L3f
            int r16 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r16 != 0) goto L38
            long r1 = (long) r15
            int r16 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r16 >= 0) goto L38
            goto L3f
        L38:
            r1 = 10
            long r3 = r3 * r1
            long r1 = (long) r15
            long r3 = r3 + r1
            goto L71
        L3f:
            fs r1 = new fs
            r1.<init>()
            fs r1 = r1.S(r3)
            r1.o0(r14)
            if (r8 != 0) goto L50
            r1.readByte()
        L50:
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.String r3 = "Number too large: "
            java.lang.StringBuilder r3 = defpackage.p12.a(r3)
            java.lang.String r1 = r1.e0()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L67:
            r1 = 45
            if (r14 != r1) goto L7b
            if (r7 != 0) goto L7b
            r1 = 1
            long r5 = r5 - r1
            r8 = 1
        L71:
            int r12 = r12 + 1
            int r7 = r7 + 1
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            goto L1c
        L7b:
            if (r7 == 0) goto L80
            r1 = 1
            r9 = 1
            goto L97
        L80:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r2 = "Expected leading [0-9] or '-' character but was 0x"
            java.lang.StringBuilder r2 = defpackage.p12.a(r2)
            java.lang.String r3 = java.lang.Integer.toHexString(r14)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L97:
            if (r12 != r13) goto La3
            t53 r1 = r10.a()
            r0.a = r1
            defpackage.y53.k(r10)
            goto La5
        La3:
            r10.b = r12
        La5:
            if (r9 != 0) goto Lb3
            t53 r1 = r0.a
            if (r1 != 0) goto Lac
            goto Lb3
        Lac:
            r1 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            goto L14
        Lb3:
            long r1 = r0.b
            long r5 = (long) r7
            long r1 = r1 - r5
            r0.b = r1
            if (r8 == 0) goto Lbc
            goto Lbd
        Lbc:
            long r3 = -r3
        Lbd:
            return r3
        Lbe:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "size == 0"
            r1.<init>(r2)
            goto Lc7
        Lc6:
            throw r1
        Lc7:
            goto Lc6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs.z():long");
    }

    @Override // defpackage.is
    public final /* bridge */ /* synthetic */ is write(byte[] bArr, int i, int i2) {
        n0(bArr, i, i2);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int iRemaining = byteBuffer.remaining();
            int i = iRemaining;
            while (i > 0) {
                t53 t53VarK0 = k0(1);
                int iMin = Math.min(i, 8192 - t53VarK0.c);
                byteBuffer.get(t53VarK0.a, t53VarK0.c, iMin);
                i -= iMin;
                t53VarK0.c += iMin;
            }
            this.b += (long) iRemaining;
            return iRemaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        t53 t53Var = this.a;
        if (t53Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), t53Var.c - t53Var.b);
        byteBuffer.put(t53Var.a, t53Var.b, iMin);
        int i = t53Var.b + iMin;
        t53Var.b = i;
        this.b -= (long) iMin;
        if (i == t53Var.c) {
            this.a = t53Var.a();
            y53.k(t53Var);
        }
        return iMin;
    }

    @Override // defpackage.dc3
    public final void write(fs fsVar, long j) {
        t53 t53VarQ;
        if (fsVar == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (fsVar != this) {
            qs3.a(fsVar.b, 0L, j);
            while (j > 0) {
                t53 t53Var = fsVar.a;
                if (j < t53Var.c - t53Var.b) {
                    t53 t53Var2 = this.a;
                    t53 t53Var3 = t53Var2 != null ? t53Var2.g : null;
                    if (t53Var3 != null && t53Var3.e) {
                        if ((((long) t53Var3.c) + j) - ((long) (t53Var3.d ? 0 : t53Var3.b)) <= 8192) {
                            t53Var.d(t53Var3, (int) j);
                            fsVar.b -= j;
                            this.b += j;
                            return;
                        }
                    }
                    int i = (int) j;
                    t53Var.getClass();
                    if (i > 0 && i <= t53Var.c - t53Var.b) {
                        if (i >= 1024) {
                            t53VarQ = t53Var.c();
                        } else {
                            t53VarQ = y53.q();
                            System.arraycopy(t53Var.a, t53Var.b, t53VarQ.a, 0, i);
                        }
                        t53VarQ.c = t53VarQ.b + i;
                        t53Var.b += i;
                        t53Var.g.b(t53VarQ);
                        fsVar.a = t53VarQ;
                    } else {
                        throw new IllegalArgumentException();
                    }
                }
                t53 t53Var4 = fsVar.a;
                long j2 = t53Var4.c - t53Var4.b;
                fsVar.a = t53Var4.a();
                t53 t53Var5 = this.a;
                if (t53Var5 == null) {
                    this.a = t53Var4;
                    t53Var4.g = t53Var4;
                    t53Var4.f = t53Var4;
                } else {
                    t53Var5.g.b(t53Var4);
                    t53 t53Var6 = t53Var4.g;
                    if (t53Var6 != t53Var4) {
                        if (t53Var6.e) {
                            int i2 = t53Var4.c - t53Var4.b;
                            if (i2 <= (8192 - t53Var6.c) + (t53Var6.d ? 0 : t53Var6.b)) {
                                t53Var4.d(t53Var6, i2);
                                t53Var4.a();
                                y53.k(t53Var4);
                            }
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                }
                fsVar.b -= j2;
                this.b += j2;
                j -= j2;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }
}
