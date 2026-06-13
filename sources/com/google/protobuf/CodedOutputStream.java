package com.google.protobuf;

import com.google.protobuf.Utf8;
import defpackage.jt;
import defpackage.m5;
import defpackage.th3;
import defpackage.tj1;
import defpackage.zq3;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CodedOutputStream extends tj1 {
    public static final Logger c = Logger.getLogger(CodedOutputStream.class.getName());
    public static final boolean d = zq3.f;
    public i b;

    public static abstract class b extends CodedOutputStream {
        public final byte[] e;
        public final int f;
        public int g;

        public b(int i) {
            super(null);
            if (i < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i, 20)];
            this.e = bArr;
            this.f = bArr.length;
        }

        public final void j0(int i) {
            byte[] bArr = this.e;
            int i2 = this.g;
            int i3 = i2 + 1;
            this.g = i3;
            bArr[i2] = (byte) (i & 255);
            int i4 = i3 + 1;
            this.g = i4;
            bArr[i3] = (byte) ((i >> 8) & 255);
            int i5 = i4 + 1;
            this.g = i5;
            bArr[i4] = (byte) ((i >> 16) & 255);
            this.g = i5 + 1;
            bArr[i5] = (byte) ((i >> 24) & 255);
        }

        public final void k0(long j) {
            byte[] bArr = this.e;
            int i = this.g;
            int i2 = i + 1;
            this.g = i2;
            bArr[i] = (byte) (j & 255);
            int i3 = i2 + 1;
            this.g = i3;
            bArr[i2] = (byte) ((j >> 8) & 255);
            int i4 = i3 + 1;
            this.g = i4;
            bArr[i3] = (byte) ((j >> 16) & 255);
            int i5 = i4 + 1;
            this.g = i5;
            bArr[i4] = (byte) (255 & (j >> 24));
            int i6 = i5 + 1;
            this.g = i6;
            bArr[i5] = (byte) (((int) (j >> 32)) & 255);
            int i7 = i6 + 1;
            this.g = i7;
            bArr[i6] = (byte) (((int) (j >> 40)) & 255);
            int i8 = i7 + 1;
            this.g = i8;
            bArr[i7] = (byte) (((int) (j >> 48)) & 255);
            this.g = i8 + 1;
            bArr[i8] = (byte) (((int) (j >> 56)) & 255);
        }

        public final void l0(int i, int i2) {
            m0((i << 3) | i2);
        }

        public final void m0(int i) {
            if (CodedOutputStream.d) {
                while ((i & (-128)) != 0) {
                    byte[] bArr = this.e;
                    int i2 = this.g;
                    this.g = i2 + 1;
                    zq3.s(bArr, i2, (byte) ((i & 127) | 128));
                    i >>>= 7;
                }
                byte[] bArr2 = this.e;
                int i3 = this.g;
                this.g = i3 + 1;
                zq3.s(bArr2, i3, (byte) i);
                return;
            }
            while ((i & (-128)) != 0) {
                byte[] bArr3 = this.e;
                int i4 = this.g;
                this.g = i4 + 1;
                bArr3[i4] = (byte) ((i & 127) | 128);
                i >>>= 7;
            }
            byte[] bArr4 = this.e;
            int i5 = this.g;
            this.g = i5 + 1;
            bArr4[i5] = (byte) i;
        }

        public final void n0(long j) {
            if (CodedOutputStream.d) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.e;
                    int i = this.g;
                    this.g = i + 1;
                    zq3.s(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.e;
                int i2 = this.g;
                this.g = i2 + 1;
                zq3.s(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                byte[] bArr3 = this.e;
                int i3 = this.g;
                this.g = i3 + 1;
                bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                j >>>= 7;
            }
            byte[] bArr4 = this.e;
            int i4 = this.g;
            this.g = i4 + 1;
            bArr4[i4] = (byte) j;
        }
    }

    public static class c extends CodedOutputStream {
        public final byte[] e;
        public final int f;
        public int g;

        public c(byte[] bArr, int i) {
            super(null);
            int i2 = i + 0;
            if ((i | 0 | (bArr.length - i2)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i)));
            }
            this.e = bArr;
            this.g = 0;
            this.f = i2;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void N(byte b) throws OutOfSpaceException {
            try {
                byte[] bArr = this.e;
                int i = this.g;
                this.g = i + 1;
                bArr[i] = b;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void O(int i, boolean z) throws OutOfSpaceException {
            e0(i, 0);
            N(z ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void P(byte[] bArr, int i) throws OutOfSpaceException {
            g0(i);
            j0(bArr, 0, i);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void Q(int i, jt jtVar) throws OutOfSpaceException {
            e0(i, 2);
            R(jtVar);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void R(jt jtVar) throws OutOfSpaceException {
            g0(jtVar.size());
            jtVar.o0(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void S(int i, int i2) throws OutOfSpaceException {
            e0(i, 5);
            T(i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void T(int i) throws OutOfSpaceException {
            try {
                byte[] bArr = this.e;
                int i2 = this.g;
                int i3 = i2 + 1;
                this.g = i3;
                bArr[i2] = (byte) (i & 255);
                int i4 = i3 + 1;
                this.g = i4;
                bArr[i3] = (byte) ((i >> 8) & 255);
                int i5 = i4 + 1;
                this.g = i5;
                bArr[i4] = (byte) ((i >> 16) & 255);
                this.g = i5 + 1;
                bArr[i5] = (byte) ((i >> 24) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void U(int i, long j) throws OutOfSpaceException {
            e0(i, 1);
            V(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void V(long j) throws OutOfSpaceException {
            try {
                byte[] bArr = this.e;
                int i = this.g;
                int i2 = i + 1;
                this.g = i2;
                bArr[i] = (byte) (((int) j) & 255);
                int i3 = i2 + 1;
                this.g = i3;
                bArr[i2] = (byte) (((int) (j >> 8)) & 255);
                int i4 = i3 + 1;
                this.g = i4;
                bArr[i3] = (byte) (((int) (j >> 16)) & 255);
                int i5 = i4 + 1;
                this.g = i5;
                bArr[i4] = (byte) (((int) (j >> 24)) & 255);
                int i6 = i5 + 1;
                this.g = i6;
                bArr[i5] = (byte) (((int) (j >> 32)) & 255);
                int i7 = i6 + 1;
                this.g = i7;
                bArr[i6] = (byte) (((int) (j >> 40)) & 255);
                int i8 = i7 + 1;
                this.g = i8;
                bArr[i7] = (byte) (((int) (j >> 48)) & 255);
                this.g = i8 + 1;
                bArr[i8] = (byte) (((int) (j >> 56)) & 255);
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void W(int i, int i2) throws OutOfSpaceException {
            e0(i, 0);
            X(i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void X(int i) throws OutOfSpaceException {
            if (i >= 0) {
                g0(i);
            } else {
                i0(i);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void Y(int i, b0 b0Var, i0 i0Var) throws OutOfSpaceException {
            e0(i, 2);
            g0(((com.google.protobuf.a) b0Var).getSerializedSize(i0Var));
            i0Var.e(b0Var, this.b);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void Z(b0 b0Var) throws OutOfSpaceException {
            g0(b0Var.getSerializedSize());
            b0Var.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void a0(int i, b0 b0Var) throws OutOfSpaceException {
            e0(1, 3);
            f0(2, i);
            e0(3, 2);
            g0(b0Var.getSerializedSize());
            b0Var.writeTo(this);
            e0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void b0(int i, jt jtVar) throws OutOfSpaceException {
            e0(1, 3);
            f0(2, i);
            Q(3, jtVar);
            e0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void c0(int i, String str) throws OutOfSpaceException {
            e0(i, 2);
            d0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void d0(String str) throws OutOfSpaceException {
            int i = this.g;
            try {
                int I = CodedOutputStream.I(str.length() * 3);
                int I2 = CodedOutputStream.I(str.length());
                if (I2 == I) {
                    int i2 = i + I2;
                    this.g = i2;
                    int iC = Utf8.c(str, this.e, i2, this.f - i2);
                    this.g = i;
                    g0((iC - i) - I2);
                    this.g = iC;
                } else {
                    g0(Utf8.d(str));
                    byte[] bArr = this.e;
                    int i3 = this.g;
                    this.g = Utf8.c(str, bArr, i3, this.f - i3);
                }
            } catch (Utf8.UnpairedSurrogateException e) {
                this.g = i;
                M(str, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new OutOfSpaceException(e2);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void e0(int i, int i2) throws OutOfSpaceException {
            g0((i << 3) | i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void f0(int i, int i2) throws OutOfSpaceException {
            e0(i, 0);
            g0(i2);
        }

        @Override // defpackage.tj1
        public final void g(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            j0(bArr, i, i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void g0(int i) throws OutOfSpaceException {
            if (CodedOutputStream.d && !m5.a()) {
                int i2 = this.f;
                int i3 = this.g;
                if (i2 - i3 >= 5) {
                    if ((i & (-128)) == 0) {
                        byte[] bArr = this.e;
                        this.g = i3 + 1;
                        zq3.s(bArr, i3, (byte) i);
                        return;
                    }
                    byte[] bArr2 = this.e;
                    this.g = i3 + 1;
                    zq3.s(bArr2, i3, (byte) (i | 128));
                    int i4 = i >>> 7;
                    if ((i4 & (-128)) == 0) {
                        byte[] bArr3 = this.e;
                        int i5 = this.g;
                        this.g = i5 + 1;
                        zq3.s(bArr3, i5, (byte) i4);
                        return;
                    }
                    byte[] bArr4 = this.e;
                    int i6 = this.g;
                    this.g = i6 + 1;
                    zq3.s(bArr4, i6, (byte) (i4 | 128));
                    int i7 = i4 >>> 7;
                    if ((i7 & (-128)) == 0) {
                        byte[] bArr5 = this.e;
                        int i8 = this.g;
                        this.g = i8 + 1;
                        zq3.s(bArr5, i8, (byte) i7);
                        return;
                    }
                    byte[] bArr6 = this.e;
                    int i9 = this.g;
                    this.g = i9 + 1;
                    zq3.s(bArr6, i9, (byte) (i7 | 128));
                    int i10 = i7 >>> 7;
                    if ((i10 & (-128)) == 0) {
                        byte[] bArr7 = this.e;
                        int i11 = this.g;
                        this.g = i11 + 1;
                        zq3.s(bArr7, i11, (byte) i10);
                        return;
                    }
                    byte[] bArr8 = this.e;
                    int i12 = this.g;
                    this.g = i12 + 1;
                    zq3.s(bArr8, i12, (byte) (i10 | 128));
                    byte[] bArr9 = this.e;
                    int i13 = this.g;
                    this.g = i13 + 1;
                    zq3.s(bArr9, i13, (byte) (i10 >>> 7));
                    return;
                }
            }
            while ((i & (-128)) != 0) {
                try {
                    byte[] bArr10 = this.e;
                    int i14 = this.g;
                    this.g = i14 + 1;
                    bArr10[i14] = (byte) ((i & 127) | 128);
                    i >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e);
                }
            }
            byte[] bArr11 = this.e;
            int i15 = this.g;
            this.g = i15 + 1;
            bArr11[i15] = (byte) i;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void h0(int i, long j) throws OutOfSpaceException {
            e0(i, 0);
            i0(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void i0(long j) throws OutOfSpaceException {
            if (CodedOutputStream.d && this.f - this.g >= 10) {
                while ((j & (-128)) != 0) {
                    byte[] bArr = this.e;
                    int i = this.g;
                    this.g = i + 1;
                    zq3.s(bArr, i, (byte) ((((int) j) & 127) | 128));
                    j >>>= 7;
                }
                byte[] bArr2 = this.e;
                int i2 = this.g;
                this.g = i2 + 1;
                zq3.s(bArr2, i2, (byte) j);
                return;
            }
            while ((j & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.e;
                    int i3 = this.g;
                    this.g = i3 + 1;
                    bArr3[i3] = (byte) ((((int) j) & 127) | 128);
                    j >>>= 7;
                } catch (IndexOutOfBoundsException e) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), 1), e);
                }
            }
            byte[] bArr4 = this.e;
            int i4 = this.g;
            this.g = i4 + 1;
            bArr4[i4] = (byte) j;
        }

        public final void j0(byte[] bArr, int i, int i2) throws OutOfSpaceException {
            try {
                System.arraycopy(bArr, i, this.e, this.g, i2);
                this.g += i2;
            } catch (IndexOutOfBoundsException e) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.g), Integer.valueOf(this.f), Integer.valueOf(i2)), e);
            }
        }
    }

    public static final class d extends b {
        public final OutputStream h;

        public d(OutputStream outputStream, int i) {
            super(i);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.h = outputStream;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void N(byte b) throws IOException {
            if (this.g == this.f) {
                o0();
            }
            byte[] bArr = this.e;
            int i = this.g;
            this.g = i + 1;
            bArr[i] = b;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void O(int i, boolean z) throws IOException {
            p0(11);
            l0(i, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            byte[] bArr = this.e;
            int i2 = this.g;
            this.g = i2 + 1;
            bArr[i2] = b;
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void P(byte[] bArr, int i) throws IOException {
            g0(i);
            q0(bArr, 0, i);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void Q(int i, jt jtVar) throws IOException {
            e0(i, 2);
            R(jtVar);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void R(jt jtVar) throws IOException {
            g0(jtVar.size());
            jtVar.o0(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void S(int i, int i2) throws IOException {
            p0(14);
            l0(i, 5);
            j0(i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void T(int i) throws IOException {
            p0(4);
            j0(i);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void U(int i, long j) throws IOException {
            p0(18);
            l0(i, 1);
            k0(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void V(long j) throws IOException {
            p0(8);
            k0(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void W(int i, int i2) throws IOException {
            p0(20);
            l0(i, 0);
            if (i2 >= 0) {
                m0(i2);
            } else {
                n0(i2);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void X(int i) throws IOException {
            if (i >= 0) {
                g0(i);
            } else {
                i0(i);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void Y(int i, b0 b0Var, i0 i0Var) throws IOException {
            e0(i, 2);
            g0(((com.google.protobuf.a) b0Var).getSerializedSize(i0Var));
            i0Var.e(b0Var, this.b);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void Z(b0 b0Var) throws IOException {
            g0(b0Var.getSerializedSize());
            b0Var.writeTo(this);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void a0(int i, b0 b0Var) throws IOException {
            e0(1, 3);
            f0(2, i);
            e0(3, 2);
            g0(b0Var.getSerializedSize());
            b0Var.writeTo(this);
            e0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void b0(int i, jt jtVar) throws IOException {
            e0(1, 3);
            f0(2, i);
            Q(3, jtVar);
            e0(1, 4);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void c0(int i, String str) throws IOException {
            e0(i, 2);
            d0(str);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void d0(String str) throws IOException {
            try {
                int length = str.length() * 3;
                int I = CodedOutputStream.I(length);
                int i = I + length;
                int i2 = this.f;
                if (i > i2) {
                    byte[] bArr = new byte[length];
                    int iC = Utf8.c(str, bArr, 0, length);
                    g0(iC);
                    q0(bArr, 0, iC);
                    return;
                }
                if (i > i2 - this.g) {
                    o0();
                }
                int I2 = CodedOutputStream.I(str.length());
                int i3 = this.g;
                try {
                    if (I2 == I) {
                        int i4 = i3 + I2;
                        this.g = i4;
                        int iC2 = Utf8.c(str, this.e, i4, this.f - i4);
                        this.g = i3;
                        m0((iC2 - i3) - I2);
                        this.g = iC2;
                    } else {
                        int iD = Utf8.d(str);
                        m0(iD);
                        this.g = Utf8.c(str, this.e, this.g, iD);
                    }
                } catch (Utf8.UnpairedSurrogateException e) {
                    this.g = i3;
                    throw e;
                } catch (ArrayIndexOutOfBoundsException e2) {
                    throw new OutOfSpaceException(e2);
                }
            } catch (Utf8.UnpairedSurrogateException e3) {
                M(str, e3);
            }
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void e0(int i, int i2) throws IOException {
            g0((i << 3) | i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void f0(int i, int i2) throws IOException {
            p0(20);
            l0(i, 0);
            m0(i2);
        }

        @Override // defpackage.tj1
        public final void g(byte[] bArr, int i, int i2) throws IOException {
            q0(bArr, i, i2);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void g0(int i) throws IOException {
            p0(5);
            m0(i);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void h0(int i, long j) throws IOException {
            p0(20);
            l0(i, 0);
            n0(j);
        }

        @Override // com.google.protobuf.CodedOutputStream
        public final void i0(long j) throws IOException {
            p0(10);
            n0(j);
        }

        public final void o0() throws IOException {
            this.h.write(this.e, 0, this.g);
            this.g = 0;
        }

        public final void p0(int i) throws IOException {
            if (this.f - this.g < i) {
                o0();
            }
        }

        public final void q0(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.f;
            int i4 = this.g;
            int i5 = i3 - i4;
            if (i5 >= i2) {
                System.arraycopy(bArr, i, this.e, i4, i2);
                this.g += i2;
                return;
            }
            System.arraycopy(bArr, i, this.e, i4, i5);
            int i6 = i + i5;
            int i7 = i2 - i5;
            this.g = this.f;
            o0();
            if (i7 > this.f) {
                this.h.write(bArr, i6, i7);
            } else {
                System.arraycopy(bArr, i6, this.e, 0, i7);
                this.g = i7;
            }
        }
    }

    public CodedOutputStream() {
    }

    public static int A(int i, int i2) {
        return B(i2) + G(i);
    }

    public static int B(int i) {
        return I((i >> 31) ^ (i << 1));
    }

    public static int C(int i, long j) {
        return D(j) + G(i);
    }

    public static int D(long j) {
        return K(L(j));
    }

    public static int E(int i, String str) {
        return F(str) + G(i);
    }

    public static int F(String str) {
        int length;
        try {
            length = Utf8.d(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(r.a).length;
        }
        return I(length) + length;
    }

    public static int G(int i) {
        return I((i << 3) | 0);
    }

    public static int H(int i, int i2) {
        return I(i2) + G(i);
    }

    public static int I(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int J(int i, long j) {
        return K(j) + G(i);
    }

    public static int K(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            i = 6;
            j >>>= 28;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static long L(long j) {
        return (j >> 63) ^ (j << 1);
    }

    public static int l(int i) {
        return G(i) + 1;
    }

    public static int m(int i, jt jtVar) {
        int iG = G(i);
        int size = jtVar.size();
        return I(size) + size + iG;
    }

    public static int n(jt jtVar) {
        int size = jtVar.size();
        return I(size) + size;
    }

    public static int o(int i) {
        return G(i) + 8;
    }

    public static int p(int i, int i2) {
        return v(i2) + G(i);
    }

    public static int q(int i) {
        return G(i) + 4;
    }

    public static int r(int i) {
        return G(i) + 8;
    }

    public static int s(int i) {
        return G(i) + 4;
    }

    @Deprecated
    public static int t(int i, b0 b0Var, i0 i0Var) {
        return ((com.google.protobuf.a) b0Var).getSerializedSize(i0Var) + (G(i) * 2);
    }

    public static int u(int i, int i2) {
        return v(i2) + G(i);
    }

    public static int v(int i) {
        if (i >= 0) {
            return I(i);
        }
        return 10;
    }

    public static int w(int i, long j) {
        return K(j) + G(i);
    }

    public static int x(t tVar) {
        int size = tVar.b != null ? tVar.b.size() : tVar.a != null ? tVar.a.getSerializedSize() : 0;
        return I(size) + size;
    }

    public static int y(int i) {
        return G(i) + 4;
    }

    public static int z(int i) {
        return G(i) + 8;
    }

    public final void M(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws OutOfSpaceException {
        c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(r.a);
        try {
            g0(bytes.length);
            g(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new OutOfSpaceException(e2);
        }
    }

    public abstract void N(byte b2);

    public abstract void O(int i, boolean z);

    public abstract void P(byte[] bArr, int i);

    public abstract void Q(int i, jt jtVar);

    public abstract void R(jt jtVar);

    public abstract void S(int i, int i2);

    public abstract void T(int i);

    public abstract void U(int i, long j);

    public abstract void V(long j);

    public abstract void W(int i, int i2);

    public abstract void X(int i);

    public abstract void Y(int i, b0 b0Var, i0 i0Var);

    public abstract void Z(b0 b0Var);

    public abstract void a0(int i, b0 b0Var);

    public abstract void b0(int i, jt jtVar);

    public abstract void c0(int i, String str);

    public abstract void d0(String str);

    public abstract void e0(int i, int i2);

    public abstract void f0(int i, int i2);

    public abstract void g0(int i);

    public abstract void h0(int i, long j);

    public abstract void i0(long j);

    public CodedOutputStream(a aVar) {
    }

    public static class OutOfSpaceException extends IOException {
        public OutOfSpaceException(String str, Throwable th) {
            super(th3.a("CodedOutputStream was writing to a flat byte array and ran out of space.: ", str), th);
        }

        public OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        public OutOfSpaceException(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }
}
