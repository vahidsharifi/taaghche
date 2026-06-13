package com.google.protobuf;

import androidx.exifinterface.media.ExifInterface;
import com.google.protobuf.Utf8;
import defpackage.it1;
import defpackage.jt;
import defpackage.zq3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public int a;
    public int b = 100;
    public int c = Integer.MAX_VALUE;
    public h d;

    public static final class a extends g {
        public final byte[] e;
        public final boolean f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l = Integer.MAX_VALUE;

        public a(byte[] bArr, int i, int i2, boolean z) {
            this.e = bArr;
            this.g = i2 + i;
            this.i = i;
            this.j = i;
            this.f = z;
        }

        @Override // com.google.protobuf.g
        public final int A() throws InvalidProtocolBufferException {
            if (e()) {
                this.k = 0;
                return 0;
            }
            int iG = G();
            this.k = iG;
            if ((iG >>> 3) != 0) {
                return iG;
            }
            throw InvalidProtocolBufferException.b();
        }

        @Override // com.google.protobuf.g
        public final int B() {
            return G();
        }

        @Override // com.google.protobuf.g
        public final long C() {
            return H();
        }

        @Override // com.google.protobuf.g
        public final boolean D(int i) throws InvalidProtocolBufferException {
            int iA;
            int i2 = i & 7;
            int i3 = 0;
            if (i2 == 0) {
                if (this.g - this.i >= 10) {
                    while (i3 < 10) {
                        byte[] bArr = this.e;
                        int i4 = this.i;
                        this.i = i4 + 1;
                        if (bArr[i4] < 0) {
                            i3++;
                        }
                    }
                    throw InvalidProtocolBufferException.g();
                }
                while (i3 < 10) {
                    int i5 = this.i;
                    if (i5 == this.g) {
                        throw InvalidProtocolBufferException.j();
                    }
                    byte[] bArr2 = this.e;
                    this.i = i5 + 1;
                    if (bArr2[i5] < 0) {
                        i3++;
                    }
                }
                throw InvalidProtocolBufferException.g();
                return true;
            }
            if (i2 == 1) {
                K(8);
                return true;
            }
            if (i2 == 2) {
                K(G());
                return true;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    return false;
                }
                if (i2 != 5) {
                    throw InvalidProtocolBufferException.d();
                }
                K(4);
                return true;
            }
            do {
                iA = A();
                if (iA == 0) {
                    break;
                }
            } while (D(iA));
            a(((i >>> 3) << 3) | 4);
            return true;
        }

        public final int E() throws InvalidProtocolBufferException {
            int i = this.i;
            if (this.g - i < 4) {
                throw InvalidProtocolBufferException.j();
            }
            byte[] bArr = this.e;
            this.i = i + 4;
            return ((bArr[i + 3] & ExifInterface.MARKER) << 24) | (bArr[i] & ExifInterface.MARKER) | ((bArr[i + 1] & ExifInterface.MARKER) << 8) | ((bArr[i + 2] & ExifInterface.MARKER) << 16);
        }

        public final long F() throws InvalidProtocolBufferException {
            int i = this.i;
            if (this.g - i < 8) {
                throw InvalidProtocolBufferException.j();
            }
            byte[] bArr = this.e;
            this.i = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        
            if (r2[r3] < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int G() {
            /*
                r5 = this;
                int r0 = r5.i
                int r1 = r5.g
                if (r1 != r0) goto L7
                goto L6a
            L7:
                byte[] r2 = r5.e
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L12
                r5.i = r3
                return r0
            L12:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L18
                goto L6a
            L18:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L24
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L70
            L24:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L31
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L2f:
                r1 = r3
                goto L70
            L31:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L3f
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L70
            L3f:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r4 = r1 << 28
                r0 = r0 ^ r4
                r4 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r4
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r2 = r2[r3]
                if (r2 >= 0) goto L70
            L6a:
                long r0 = r5.I()
                int r1 = (int) r0
                return r1
            L70:
                r5.i = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.g.a.G():int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x00b4, code lost:
        
            if (r2[r0] < 0) goto L41;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final long H() {
            /*
                r11 = this;
                int r0 = r11.i
                int r1 = r11.g
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                byte[] r2 = r11.e
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L14
                r11.i = r3
                long r0 = (long) r0
                return r0
            L14:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L1b
                goto Lb6
            L1b:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L29
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            L26:
                long r2 = (long) r0
                goto Lbd
            L29:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L3a
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
                long r0 = (long) r0
                r9 = r0
                r1 = r3
                r2 = r9
                goto Lbd
            L3a:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L48
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L26
            L48:
                long r3 = (long) r0
                int r0 = r1 + 1
                r1 = r2[r1]
                long r5 = (long) r1
                r1 = 28
                long r5 = r5 << r1
                long r3 = r3 ^ r5
                r5 = 0
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L5f
                r1 = 266354560(0xfe03f80, double:1.315966377E-315)
            L5b:
                long r1 = r1 ^ r3
                r2 = r1
                r1 = r0
                goto Lbd
            L5f:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 35
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L74
                r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L71:
                long r3 = r3 ^ r5
            L72:
                r2 = r3
                goto Lbd
            L74:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 42
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L87
                r1 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L5b
            L87:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 49
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L9a
                r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L71
            L9a:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 56
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                r7 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 >= 0) goto Lbb
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r0 >= 0) goto L72
            Lb6:
                long r0 = r11.I()
                return r0
            Lbb:
                r1 = r0
                goto L72
            Lbd:
                r11.i = r1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.g.a.H():long");
        }

        public final long I() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                int i2 = this.i;
                if (i2 == this.g) {
                    throw InvalidProtocolBufferException.j();
                }
                byte[] bArr = this.e;
                this.i = i2 + 1;
                byte b = bArr[i2];
                j |= ((long) (b & 127)) << i;
                if ((b & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        public final void J() {
            int i = this.g + this.h;
            this.g = i;
            int i2 = i - this.j;
            int i3 = this.l;
            if (i2 <= i3) {
                this.h = 0;
                return;
            }
            int i4 = i2 - i3;
            this.h = i4;
            this.g = i - i4;
        }

        public final void K(int i) throws InvalidProtocolBufferException {
            if (i >= 0) {
                int i2 = this.g;
                int i3 = this.i;
                if (i <= i2 - i3) {
                    this.i = i3 + i;
                    return;
                }
            }
            if (i >= 0) {
                throw InvalidProtocolBufferException.j();
            }
            throw InvalidProtocolBufferException.h();
        }

        @Override // com.google.protobuf.g
        public final void a(int i) throws InvalidProtocolBufferException {
            if (this.k != i) {
                throw InvalidProtocolBufferException.a();
            }
        }

        @Override // com.google.protobuf.g
        public final int d() {
            return this.i - this.j;
        }

        @Override // com.google.protobuf.g
        public final boolean e() {
            return this.i == this.g;
        }

        @Override // com.google.protobuf.g
        public final void i(int i) {
            this.l = i;
            J();
        }

        @Override // com.google.protobuf.g
        public final int j(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i2 = (this.i - this.j) + i;
            int i3 = this.l;
            if (i2 > i3) {
                throw InvalidProtocolBufferException.j();
            }
            this.l = i2;
            J();
            return i3;
        }

        @Override // com.google.protobuf.g
        public final boolean k() {
            return H() != 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
        @Override // com.google.protobuf.g
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final defpackage.jt l() throws com.google.protobuf.InvalidProtocolBufferException {
            /*
                r3 = this;
                int r0 = r3.G()
                if (r0 <= 0) goto L19
                int r1 = r3.g
                int r2 = r3.i
                int r1 = r1 - r2
                if (r0 > r1) goto L19
                byte[] r1 = r3.e
                jt r1 = defpackage.jt.d(r1, r2, r0)
                int r2 = r3.i
                int r2 = r2 + r0
                r3.i = r2
                return r1
            L19:
                if (r0 != 0) goto L1e
                jt$h r0 = defpackage.jt.b
                return r0
            L1e:
                if (r0 <= 0) goto L31
                int r1 = r3.g
                int r2 = r3.i
                int r1 = r1 - r2
                if (r0 > r1) goto L31
                int r0 = r0 + r2
                r3.i = r0
                byte[] r1 = r3.e
                byte[] r0 = java.util.Arrays.copyOfRange(r1, r2, r0)
                goto L37
            L31:
                if (r0 > 0) goto L44
                if (r0 != 0) goto L3f
                byte[] r0 = com.google.protobuf.r.b
            L37:
                jt$h r1 = defpackage.jt.b
                jt$h r1 = new jt$h
                r1.<init>(r0)
                return r1
            L3f:
                com.google.protobuf.InvalidProtocolBufferException r0 = com.google.protobuf.InvalidProtocolBufferException.h()
                throw r0
            L44:
                com.google.protobuf.InvalidProtocolBufferException r0 = com.google.protobuf.InvalidProtocolBufferException.j()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.g.a.l():jt");
        }

        @Override // com.google.protobuf.g
        public final double m() {
            return Double.longBitsToDouble(F());
        }

        @Override // com.google.protobuf.g
        public final int n() {
            return G();
        }

        @Override // com.google.protobuf.g
        public final int o() {
            return E();
        }

        @Override // com.google.protobuf.g
        public final long p() {
            return F();
        }

        @Override // com.google.protobuf.g
        public final float q() {
            return Float.intBitsToFloat(E());
        }

        @Override // com.google.protobuf.g
        public final int r() {
            return G();
        }

        @Override // com.google.protobuf.g
        public final long s() {
            return H();
        }

        @Override // com.google.protobuf.g
        public final int u() {
            return E();
        }

        @Override // com.google.protobuf.g
        public final long v() {
            return F();
        }

        @Override // com.google.protobuf.g
        public final int w() {
            return g.b(G());
        }

        @Override // com.google.protobuf.g
        public final long x() {
            return g.c(H());
        }

        @Override // com.google.protobuf.g
        public final String y() throws InvalidProtocolBufferException {
            int iG = G();
            if (iG > 0) {
                int i = this.g;
                int i2 = this.i;
                if (iG <= i - i2) {
                    String str = new String(this.e, i2, iG, r.a);
                    this.i += iG;
                    return str;
                }
            }
            if (iG == 0) {
                return "";
            }
            if (iG < 0) {
                throw InvalidProtocolBufferException.h();
            }
            throw InvalidProtocolBufferException.j();
        }

        @Override // com.google.protobuf.g
        public final String z() throws InvalidProtocolBufferException {
            int iG = G();
            if (iG > 0) {
                int i = this.g;
                int i2 = this.i;
                if (iG <= i - i2) {
                    String strB = Utf8.b(this.e, i2, iG);
                    this.i += iG;
                    return strB;
                }
            }
            if (iG == 0) {
                return "";
            }
            if (iG <= 0) {
                throw InvalidProtocolBufferException.h();
            }
            throw InvalidProtocolBufferException.j();
        }
    }

    public static final class b extends g {
        public final InputStream e;
        public final byte[] f;
        public int g;
        public int h;
        public int i;
        public int j;
        public int k;
        public int l = Integer.MAX_VALUE;

        public b(InputStream inputStream) {
            Charset charset = r.a;
            if (inputStream == null) {
                throw new NullPointerException("input");
            }
            this.e = inputStream;
            this.f = new byte[4096];
            this.g = 0;
            this.i = 0;
            this.k = 0;
        }

        @Override // com.google.protobuf.g
        public final int A() throws InvalidProtocolBufferException {
            if (e()) {
                this.j = 0;
                return 0;
            }
            int iK = K();
            this.j = iK;
            if ((iK >>> 3) != 0) {
                return iK;
            }
            throw InvalidProtocolBufferException.b();
        }

        @Override // com.google.protobuf.g
        public final int B() {
            return K();
        }

        @Override // com.google.protobuf.g
        public final long C() {
            return L();
        }

        @Override // com.google.protobuf.g
        public final boolean D(int i) throws InvalidProtocolBufferException {
            int iA;
            int i2 = i & 7;
            int i3 = 0;
            if (i2 == 0) {
                if (this.g - this.i < 10) {
                    while (i3 < 10) {
                        if (E() < 0) {
                            i3++;
                        }
                    }
                    throw InvalidProtocolBufferException.g();
                }
                while (i3 < 10) {
                    byte[] bArr = this.f;
                    int i4 = this.i;
                    this.i = i4 + 1;
                    if (bArr[i4] < 0) {
                        i3++;
                    }
                }
                throw InvalidProtocolBufferException.g();
                return true;
            }
            if (i2 == 1) {
                P(8);
                return true;
            }
            if (i2 == 2) {
                P(K());
                return true;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    return false;
                }
                if (i2 != 5) {
                    throw InvalidProtocolBufferException.d();
                }
                P(4);
                return true;
            }
            do {
                iA = A();
                if (iA == 0) {
                    break;
                }
            } while (D(iA));
            a(((i >>> 3) << 3) | 4);
            return true;
        }

        public final byte E() throws InvalidProtocolBufferException {
            if (this.i == this.g) {
                O(1);
            }
            byte[] bArr = this.f;
            int i = this.i;
            this.i = i + 1;
            return bArr[i];
        }

        public final byte[] F(int i) throws IOException {
            byte[] bArrG = G(i);
            if (bArrG != null) {
                return bArrG;
            }
            int i2 = this.i;
            int i3 = this.g;
            int length = i3 - i2;
            this.k += i3;
            this.i = 0;
            this.g = 0;
            List<byte[]> listH = H(i - length);
            byte[] bArr = new byte[i];
            System.arraycopy(this.f, i2, bArr, 0, length);
            for (byte[] bArr2 : (ArrayList) listH) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        public final byte[] G(int i) throws IOException {
            if (i == 0) {
                return r.b;
            }
            if (i < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i2 = this.k;
            int i3 = this.i;
            int i4 = i2 + i3 + i;
            if (i4 - this.c > 0) {
                throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            int i5 = this.l;
            if (i4 > i5) {
                P((i5 - i2) - i3);
                throw InvalidProtocolBufferException.j();
            }
            int i6 = this.g - i3;
            int i7 = i - i6;
            if (i7 >= 4096 && i7 > this.e.available()) {
                return null;
            }
            byte[] bArr = new byte[i];
            System.arraycopy(this.f, this.i, bArr, 0, i6);
            this.k += this.g;
            this.i = 0;
            this.g = 0;
            while (i6 < i) {
                int i8 = this.e.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw InvalidProtocolBufferException.j();
                }
                this.k += i8;
                i6 += i8;
            }
            return bArr;
        }

        public final List<byte[]> H(int i) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i > 0) {
                int iMin = Math.min(i, 4096);
                byte[] bArr = new byte[iMin];
                int i2 = 0;
                while (i2 < iMin) {
                    int i3 = this.e.read(bArr, i2, iMin - i2);
                    if (i3 == -1) {
                        throw InvalidProtocolBufferException.j();
                    }
                    this.k += i3;
                    i2 += i3;
                }
                i -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public final int I() throws InvalidProtocolBufferException {
            int i = this.i;
            if (this.g - i < 4) {
                O(4);
                i = this.i;
            }
            byte[] bArr = this.f;
            this.i = i + 4;
            return ((bArr[i + 3] & ExifInterface.MARKER) << 24) | (bArr[i] & ExifInterface.MARKER) | ((bArr[i + 1] & ExifInterface.MARKER) << 8) | ((bArr[i + 2] & ExifInterface.MARKER) << 16);
        }

        public final long J() throws InvalidProtocolBufferException {
            int i = this.i;
            if (this.g - i < 8) {
                O(8);
                i = this.i;
            }
            byte[] bArr = this.f;
            this.i = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
        
            if (r2[r3] < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int K() {
            /*
                r5 = this;
                int r0 = r5.i
                int r1 = r5.g
                if (r1 != r0) goto L7
                goto L6a
            L7:
                byte[] r2 = r5.f
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L12
                r5.i = r3
                return r0
            L12:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L18
                goto L6a
            L18:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L24
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L70
            L24:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L31
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L2f:
                r1 = r3
                goto L70
            L31:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L3f
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L70
            L3f:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r4 = r1 << 28
                r0 = r0 ^ r4
                r4 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r4
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r3 = r2[r3]
                if (r3 >= 0) goto L70
                int r3 = r1 + 1
                r1 = r2[r1]
                if (r1 >= 0) goto L2f
                int r1 = r3 + 1
                r2 = r2[r3]
                if (r2 >= 0) goto L70
            L6a:
                long r0 = r5.M()
                int r1 = (int) r0
                return r1
            L70:
                r5.i = r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.g.b.K():int");
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x00b4, code lost:
        
            if (r2[r0] < 0) goto L41;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final long L() {
            /*
                r11 = this;
                int r0 = r11.i
                int r1 = r11.g
                if (r1 != r0) goto L8
                goto Lb6
            L8:
                byte[] r2 = r11.f
                int r3 = r0 + 1
                r0 = r2[r0]
                if (r0 < 0) goto L14
                r11.i = r3
                long r0 = (long) r0
                return r0
            L14:
                int r1 = r1 - r3
                r4 = 9
                if (r1 >= r4) goto L1b
                goto Lb6
            L1b:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 7
                r0 = r0 ^ r3
                if (r0 >= 0) goto L29
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            L26:
                long r2 = (long) r0
                goto Lbd
            L29:
                int r3 = r1 + 1
                r1 = r2[r1]
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L3a
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
                long r0 = (long) r0
                r9 = r0
                r1 = r3
                r2 = r9
                goto Lbd
            L3a:
                int r1 = r3 + 1
                r3 = r2[r3]
                int r3 = r3 << 21
                r0 = r0 ^ r3
                if (r0 >= 0) goto L48
                r2 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L26
            L48:
                long r3 = (long) r0
                int r0 = r1 + 1
                r1 = r2[r1]
                long r5 = (long) r1
                r1 = 28
                long r5 = r5 << r1
                long r3 = r3 ^ r5
                r5 = 0
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L5f
                r1 = 266354560(0xfe03f80, double:1.315966377E-315)
            L5b:
                long r1 = r1 ^ r3
                r2 = r1
                r1 = r0
                goto Lbd
            L5f:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 35
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L74
                r5 = -34093383808(0xfffffff80fe03f80, double:NaN)
            L71:
                long r3 = r3 ^ r5
            L72:
                r2 = r3
                goto Lbd
            L74:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 42
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 < 0) goto L87
                r1 = 4363953127296(0x3f80fe03f80, double:2.1560793202584E-311)
                goto L5b
            L87:
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                r0 = 49
                long r7 = r7 << r0
                long r3 = r3 ^ r7
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 >= 0) goto L9a
                r5 = -558586000294016(0xfffe03f80fe03f80, double:NaN)
                goto L71
            L9a:
                int r0 = r1 + 1
                r1 = r2[r1]
                long r7 = (long) r1
                r1 = 56
                long r7 = r7 << r1
                long r3 = r3 ^ r7
                r7 = 71499008037633920(0xfe03f80fe03f80, double:6.838959413692434E-304)
                long r3 = r3 ^ r7
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 >= 0) goto Lbb
                int r1 = r0 + 1
                r0 = r2[r0]
                long r7 = (long) r0
                int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                if (r0 >= 0) goto L72
            Lb6:
                long r0 = r11.M()
                return r0
            Lbb:
                r1 = r0
                goto L72
            Lbd:
                r11.i = r1
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.g.b.L():long");
        }

        public final long M() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bE = E();
                j |= ((long) (bE & 127)) << i;
                if ((bE & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        public final void N() {
            int i = this.g + this.h;
            this.g = i;
            int i2 = this.k + i;
            int i3 = this.l;
            if (i2 <= i3) {
                this.h = 0;
                return;
            }
            int i4 = i2 - i3;
            this.h = i4;
            this.g = i - i4;
        }

        public final void O(int i) throws InvalidProtocolBufferException {
            if (Q(i)) {
                return;
            }
            if (i <= (this.c - this.k) - this.i) {
                throw InvalidProtocolBufferException.j();
            }
            throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }

        public final void P(int i) throws InvalidProtocolBufferException {
            int i2 = this.g;
            int i3 = this.i;
            if (i <= i2 - i3 && i >= 0) {
                this.i = i3 + i;
                return;
            }
            if (i < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i4 = this.k;
            int i5 = i4 + i3;
            int i6 = i5 + i;
            int i7 = this.l;
            if (i6 > i7) {
                P((i7 - i4) - i3);
                throw InvalidProtocolBufferException.j();
            }
            this.k = i5;
            int i8 = i2 - i3;
            this.g = 0;
            this.i = 0;
            while (i8 < i) {
                try {
                    long j = i - i8;
                    long jSkip = this.e.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        throw new IllegalStateException(this.e.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i8 += (int) jSkip;
                    }
                } finally {
                    this.k += i8;
                    N();
                }
            }
            if (i8 >= i) {
                return;
            }
            int i9 = this.g;
            int i10 = i9 - this.i;
            this.i = i9;
            O(1);
            while (true) {
                int i11 = i - i10;
                int i12 = this.g;
                if (i11 <= i12) {
                    this.i = i11;
                    return;
                } else {
                    i10 += i12;
                    this.i = i12;
                    O(1);
                }
            }
        }

        public final boolean Q(int i) throws IOException {
            int i2 = this.i;
            int i3 = i2 + i;
            int i4 = this.g;
            if (i3 <= i4) {
                throw new IllegalStateException(it1.a("refillBuffer() called when ", i, " bytes were already available in buffer"));
            }
            int i5 = this.c;
            int i6 = this.k;
            if (i > (i5 - i6) - i2 || i6 + i2 + i > this.l) {
                return false;
            }
            if (i2 > 0) {
                if (i4 > i2) {
                    byte[] bArr = this.f;
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                this.k += i2;
                this.g -= i2;
                this.i = 0;
            }
            InputStream inputStream = this.e;
            byte[] bArr2 = this.f;
            int i7 = this.g;
            int i8 = inputStream.read(bArr2, i7, Math.min(bArr2.length - i7, (this.c - this.k) - i7));
            if (i8 == 0 || i8 < -1 || i8 > this.f.length) {
                throw new IllegalStateException(this.e.getClass() + "#read(byte[]) returned invalid result: " + i8 + "\nThe InputStream implementation is buggy.");
            }
            if (i8 <= 0) {
                return false;
            }
            this.g += i8;
            N();
            if (this.g >= i) {
                return true;
            }
            return Q(i);
        }

        @Override // com.google.protobuf.g
        public final void a(int i) throws InvalidProtocolBufferException {
            if (this.j != i) {
                throw InvalidProtocolBufferException.a();
            }
        }

        @Override // com.google.protobuf.g
        public final int d() {
            return this.k + this.i;
        }

        @Override // com.google.protobuf.g
        public final boolean e() {
            return this.i == this.g && !Q(1);
        }

        @Override // com.google.protobuf.g
        public final void i(int i) {
            this.l = i;
            N();
        }

        @Override // com.google.protobuf.g
        public final int j(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int i2 = this.k + this.i + i;
            int i3 = this.l;
            if (i2 > i3) {
                throw InvalidProtocolBufferException.j();
            }
            this.l = i2;
            N();
            return i3;
        }

        @Override // com.google.protobuf.g
        public final boolean k() {
            return L() != 0;
        }

        @Override // com.google.protobuf.g
        public final jt l() throws IOException {
            int iK = K();
            int i = this.g;
            int i2 = this.i;
            if (iK <= i - i2 && iK > 0) {
                jt jtVarD = jt.d(this.f, i2, iK);
                this.i += iK;
                return jtVarD;
            }
            if (iK == 0) {
                return jt.b;
            }
            byte[] bArrG = G(iK);
            if (bArrG != null) {
                jt.h hVar = jt.b;
                return jt.d(bArrG, 0, bArrG.length);
            }
            int i3 = this.i;
            int i4 = this.g;
            int length = i4 - i3;
            this.k += i4;
            this.i = 0;
            this.g = 0;
            List<byte[]> listH = H(iK - length);
            byte[] bArr = new byte[iK];
            System.arraycopy(this.f, i3, bArr, 0, length);
            for (byte[] bArr2 : (ArrayList) listH) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            jt.h hVar2 = jt.b;
            return new jt.h(bArr);
        }

        @Override // com.google.protobuf.g
        public final double m() {
            return Double.longBitsToDouble(J());
        }

        @Override // com.google.protobuf.g
        public final int n() {
            return K();
        }

        @Override // com.google.protobuf.g
        public final int o() {
            return I();
        }

        @Override // com.google.protobuf.g
        public final long p() {
            return J();
        }

        @Override // com.google.protobuf.g
        public final float q() {
            return Float.intBitsToFloat(I());
        }

        @Override // com.google.protobuf.g
        public final int r() {
            return K();
        }

        @Override // com.google.protobuf.g
        public final long s() {
            return L();
        }

        @Override // com.google.protobuf.g
        public final int u() {
            return I();
        }

        @Override // com.google.protobuf.g
        public final long v() {
            return J();
        }

        @Override // com.google.protobuf.g
        public final int w() {
            return g.b(K());
        }

        @Override // com.google.protobuf.g
        public final long x() {
            return g.c(L());
        }

        @Override // com.google.protobuf.g
        public final String y() throws InvalidProtocolBufferException {
            int iK = K();
            if (iK > 0) {
                int i = this.g;
                int i2 = this.i;
                if (iK <= i - i2) {
                    String str = new String(this.f, i2, iK, r.a);
                    this.i += iK;
                    return str;
                }
            }
            if (iK == 0) {
                return "";
            }
            if (iK > this.g) {
                return new String(F(iK), r.a);
            }
            O(iK);
            String str2 = new String(this.f, this.i, iK, r.a);
            this.i += iK;
            return str2;
        }

        @Override // com.google.protobuf.g
        public final String z() throws IOException {
            byte[] bArrF;
            byte[] bArr;
            int iK = K();
            int i = this.i;
            int i2 = this.g;
            if (iK <= i2 - i && iK > 0) {
                bArr = this.f;
                this.i = i + iK;
            } else {
                if (iK == 0) {
                    return "";
                }
                if (iK <= i2) {
                    O(iK);
                    bArrF = this.f;
                    this.i = iK + 0;
                } else {
                    bArrF = F(iK);
                }
                bArr = bArrF;
                i = 0;
            }
            return Utf8.b(bArr, i, iK);
        }
    }

    public static final class c extends g {
        public final ByteBuffer e;
        public final boolean f;
        public final long g;
        public long h;
        public long i;
        public long j;
        public int k;
        public int l;
        public int m = Integer.MAX_VALUE;

        public c(ByteBuffer byteBuffer, boolean z) {
            this.e = byteBuffer;
            long jB = zq3.b(byteBuffer);
            this.g = jB;
            this.h = ((long) byteBuffer.limit()) + jB;
            long jPosition = jB + ((long) byteBuffer.position());
            this.i = jPosition;
            this.j = jPosition;
            this.f = z;
        }

        @Override // com.google.protobuf.g
        public final int A() throws InvalidProtocolBufferException {
            if (e()) {
                this.l = 0;
                return 0;
            }
            int iH = H();
            this.l = iH;
            if ((iH >>> 3) != 0) {
                return iH;
            }
            throw InvalidProtocolBufferException.b();
        }

        @Override // com.google.protobuf.g
        public final int B() {
            return H();
        }

        @Override // com.google.protobuf.g
        public final long C() {
            return I();
        }

        @Override // com.google.protobuf.g
        public final boolean D(int i) throws InvalidProtocolBufferException {
            int iA;
            int i2 = i & 7;
            int i3 = 0;
            if (i2 == 0) {
                if (L() < 10) {
                    while (i3 < 10) {
                        if (E() < 0) {
                            i3++;
                        }
                    }
                    throw InvalidProtocolBufferException.g();
                }
                while (i3 < 10) {
                    long j = this.i;
                    this.i = 1 + j;
                    if (zq3.i(j) < 0) {
                        i3++;
                    }
                }
                throw InvalidProtocolBufferException.g();
                return true;
            }
            if (i2 == 1) {
                M(8);
                return true;
            }
            if (i2 == 2) {
                M(H());
                return true;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    return false;
                }
                if (i2 != 5) {
                    throw InvalidProtocolBufferException.d();
                }
                M(4);
                return true;
            }
            do {
                iA = A();
                if (iA == 0) {
                    break;
                }
            } while (D(iA));
            a(((i >>> 3) << 3) | 4);
            return true;
        }

        public final byte E() throws InvalidProtocolBufferException {
            long j = this.i;
            if (j == this.h) {
                throw InvalidProtocolBufferException.j();
            }
            this.i = 1 + j;
            return zq3.i(j);
        }

        public final int F() throws InvalidProtocolBufferException {
            long j = this.i;
            if (this.h - j < 4) {
                throw InvalidProtocolBufferException.j();
            }
            this.i = 4 + j;
            return ((zq3.i(j + 3) & ExifInterface.MARKER) << 24) | (zq3.i(j) & ExifInterface.MARKER) | ((zq3.i(1 + j) & ExifInterface.MARKER) << 8) | ((zq3.i(2 + j) & ExifInterface.MARKER) << 16);
        }

        public final long G() throws InvalidProtocolBufferException {
            long j = this.i;
            if (this.h - j < 8) {
                throw InvalidProtocolBufferException.j();
            }
            this.i = 8 + j;
            return ((((long) zq3.i(j + 7)) & 255) << 56) | (((long) zq3.i(j)) & 255) | ((((long) zq3.i(1 + j)) & 255) << 8) | ((((long) zq3.i(2 + j)) & 255) << 16) | ((((long) zq3.i(3 + j)) & 255) << 24) | ((((long) zq3.i(4 + j)) & 255) << 32) | ((((long) zq3.i(5 + j)) & 255) << 40) | ((((long) zq3.i(6 + j)) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x0083, code lost:
        
            if (defpackage.zq3.i(r4) < 0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int H() {
            /*
                r10 = this;
                long r0 = r10.i
                long r2 = r10.h
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r4 != 0) goto La
                goto L85
            La:
                r2 = 1
                long r4 = r0 + r2
                byte r0 = defpackage.zq3.i(r0)
                if (r0 < 0) goto L17
                r10.i = r4
                return r0
            L17:
                long r6 = r10.h
                long r6 = r6 - r4
                r8 = 9
                int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r1 >= 0) goto L21
                goto L85
            L21:
                long r6 = r4 + r2
                byte r1 = defpackage.zq3.i(r4)
                int r1 = r1 << 7
                r0 = r0 ^ r1
                if (r0 >= 0) goto L2f
                r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L8b
            L2f:
                long r4 = r6 + r2
                byte r1 = defpackage.zq3.i(r6)
                int r1 = r1 << 14
                r0 = r0 ^ r1
                if (r0 < 0) goto L3e
                r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
            L3c:
                r6 = r4
                goto L8b
            L3e:
                long r6 = r4 + r2
                byte r1 = defpackage.zq3.i(r4)
                int r1 = r1 << 21
                r0 = r0 ^ r1
                if (r0 >= 0) goto L4e
                r1 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r1
                goto L8b
            L4e:
                long r4 = r6 + r2
                byte r1 = defpackage.zq3.i(r6)
                int r6 = r1 << 28
                r0 = r0 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r0 = r0 ^ r6
                if (r1 >= 0) goto L3c
                long r6 = r4 + r2
                byte r1 = defpackage.zq3.i(r4)
                if (r1 >= 0) goto L8b
                long r4 = r6 + r2
                byte r1 = defpackage.zq3.i(r6)
                if (r1 >= 0) goto L3c
                long r6 = r4 + r2
                byte r1 = defpackage.zq3.i(r4)
                if (r1 >= 0) goto L8b
                long r4 = r6 + r2
                byte r1 = defpackage.zq3.i(r6)
                if (r1 >= 0) goto L3c
                long r6 = r4 + r2
                byte r1 = defpackage.zq3.i(r4)
                if (r1 >= 0) goto L8b
            L85:
                long r0 = r10.J()
                int r1 = (int) r0
                return r1
            L8b:
                r10.i = r6
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.g.c.H():int");
        }

        public final long I() {
            long jI;
            long j;
            long j2;
            int i;
            long j3 = this.i;
            if (this.h != j3) {
                long j4 = j3 + 1;
                byte bI = zq3.i(j3);
                if (bI >= 0) {
                    this.i = j4;
                    return bI;
                }
                if (this.h - j4 >= 9) {
                    long j5 = j4 + 1;
                    int i2 = bI ^ (zq3.i(j4) << 7);
                    if (i2 >= 0) {
                        long j6 = j5 + 1;
                        int i3 = i2 ^ (zq3.i(j5) << 14);
                        if (i3 >= 0) {
                            jI = i3 ^ 16256;
                        } else {
                            j5 = j6 + 1;
                            int i4 = i3 ^ (zq3.i(j6) << 21);
                            if (i4 < 0) {
                                i = i4 ^ (-2080896);
                            } else {
                                j6 = j5 + 1;
                                long jI2 = ((long) i4) ^ (((long) zq3.i(j5)) << 28);
                                if (jI2 < 0) {
                                    long j7 = j6 + 1;
                                    long jI3 = jI2 ^ (((long) zq3.i(j6)) << 35);
                                    if (jI3 < 0) {
                                        j = -34093383808L;
                                    } else {
                                        j6 = j7 + 1;
                                        jI2 = jI3 ^ (((long) zq3.i(j7)) << 42);
                                        if (jI2 >= 0) {
                                            j2 = 4363953127296L;
                                        } else {
                                            j7 = j6 + 1;
                                            jI3 = jI2 ^ (((long) zq3.i(j6)) << 49);
                                            if (jI3 >= 0) {
                                                j6 = j7 + 1;
                                                jI = (jI3 ^ (((long) zq3.i(j7)) << 56)) ^ 71499008037633920L;
                                                if (jI < 0) {
                                                    long j8 = 1 + j6;
                                                    if (zq3.i(j6) >= 0) {
                                                        j5 = j8;
                                                    }
                                                }
                                                this.i = j5;
                                                return jI;
                                            }
                                            j = -558586000294016L;
                                        }
                                    }
                                    jI = jI3 ^ j;
                                    j5 = j7;
                                    this.i = j5;
                                    return jI;
                                }
                                j2 = 266354560;
                                jI = jI2 ^ j2;
                            }
                        }
                        j5 = j6;
                        this.i = j5;
                        return jI;
                    }
                    i = i2 ^ (-128);
                    jI = i;
                    this.i = j5;
                    return jI;
                }
            }
            return J();
        }

        public final long J() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bE = E();
                j |= ((long) (bE & 127)) << i;
                if ((bE & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        public final void K() {
            long j = this.h + ((long) this.k);
            this.h = j;
            int i = (int) (j - this.j);
            int i2 = this.m;
            if (i <= i2) {
                this.k = 0;
                return;
            }
            int i3 = i - i2;
            this.k = i3;
            this.h = j - ((long) i3);
        }

        public final int L() {
            return (int) (this.h - this.i);
        }

        public final void M(int i) throws InvalidProtocolBufferException {
            if (i >= 0 && i <= L()) {
                this.i += (long) i;
            } else {
                if (i >= 0) {
                    throw InvalidProtocolBufferException.j();
                }
                throw InvalidProtocolBufferException.h();
            }
        }

        @Override // com.google.protobuf.g
        public final void a(int i) throws InvalidProtocolBufferException {
            if (this.l != i) {
                throw InvalidProtocolBufferException.a();
            }
        }

        @Override // com.google.protobuf.g
        public final int d() {
            return (int) (this.i - this.j);
        }

        @Override // com.google.protobuf.g
        public final boolean e() {
            return this.i == this.h;
        }

        @Override // com.google.protobuf.g
        public final void i(int i) {
            this.m = i;
            K();
        }

        @Override // com.google.protobuf.g
        public final int j(int i) throws InvalidProtocolBufferException {
            if (i < 0) {
                throw InvalidProtocolBufferException.h();
            }
            int iD = d() + i;
            int i2 = this.m;
            if (iD > i2) {
                throw InvalidProtocolBufferException.j();
            }
            this.m = iD;
            K();
            return i2;
        }

        @Override // com.google.protobuf.g
        public final boolean k() {
            return I() != 0;
        }

        @Override // com.google.protobuf.g
        public final jt l() throws InvalidProtocolBufferException {
            int iH = H();
            if (iH <= 0 || iH > L()) {
                if (iH == 0) {
                    return jt.b;
                }
                if (iH < 0) {
                    throw InvalidProtocolBufferException.h();
                }
                throw InvalidProtocolBufferException.j();
            }
            byte[] bArr = new byte[iH];
            long j = iH;
            zq3.d.c(this.i, bArr, j);
            this.i += j;
            jt.h hVar = jt.b;
            return new jt.h(bArr);
        }

        @Override // com.google.protobuf.g
        public final double m() {
            return Double.longBitsToDouble(G());
        }

        @Override // com.google.protobuf.g
        public final int n() {
            return H();
        }

        @Override // com.google.protobuf.g
        public final int o() {
            return F();
        }

        @Override // com.google.protobuf.g
        public final long p() {
            return G();
        }

        @Override // com.google.protobuf.g
        public final float q() {
            return Float.intBitsToFloat(F());
        }

        @Override // com.google.protobuf.g
        public final int r() {
            return H();
        }

        @Override // com.google.protobuf.g
        public final long s() {
            return I();
        }

        @Override // com.google.protobuf.g
        public final int u() {
            return F();
        }

        @Override // com.google.protobuf.g
        public final long v() {
            return G();
        }

        @Override // com.google.protobuf.g
        public final int w() {
            return g.b(H());
        }

        @Override // com.google.protobuf.g
        public final long x() {
            return g.c(I());
        }

        @Override // com.google.protobuf.g
        public final String y() throws InvalidProtocolBufferException {
            int iH = H();
            if (iH <= 0 || iH > L()) {
                if (iH == 0) {
                    return "";
                }
                if (iH < 0) {
                    throw InvalidProtocolBufferException.h();
                }
                throw InvalidProtocolBufferException.j();
            }
            byte[] bArr = new byte[iH];
            long j = iH;
            zq3.d.c(this.i, bArr, j);
            String str = new String(bArr, r.a);
            this.i += j;
            return str;
        }

        @Override // com.google.protobuf.g
        public final String z() throws InvalidProtocolBufferException {
            int iH = H();
            if (iH <= 0 || iH > L()) {
                if (iH == 0) {
                    return "";
                }
                if (iH <= 0) {
                    throw InvalidProtocolBufferException.h();
                }
                throw InvalidProtocolBufferException.j();
            }
            int i = (int) (this.i - this.g);
            ByteBuffer byteBuffer = this.e;
            Utf8.b bVar = Utf8.a;
            bVar.getClass();
            String strA = byteBuffer.hasArray() ? bVar.a(byteBuffer.array(), byteBuffer.arrayOffset() + i, iH) : byteBuffer.isDirect() ? bVar.c(byteBuffer, i, iH) : bVar.b(byteBuffer, i, iH);
            this.i += (long) iH;
            return strA;
        }
    }

    public static int b(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static g f(InputStream inputStream) {
        if (inputStream != null) {
            return new b(inputStream);
        }
        byte[] bArr = r.b;
        return h(bArr, 0, bArr.length, false);
    }

    public static g g(ByteBuffer byteBuffer, boolean z) {
        if (byteBuffer.hasArray()) {
            return h(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), z);
        }
        if (byteBuffer.isDirect() && zq3.e) {
            return new c(byteBuffer, z);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return h(bArr, 0, iRemaining, true);
    }

    public static g h(byte[] bArr, int i, int i2, boolean z) {
        a aVar = new a(bArr, i, i2, z);
        try {
            aVar.j(i2);
            return aVar;
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static int t(int i, InputStream inputStream) throws IOException {
        if ((i & 128) == 0) {
            return i;
        }
        int i2 = i & 127;
        int i3 = 7;
        while (i3 < 32) {
            int i4 = inputStream.read();
            if (i4 == -1) {
                throw InvalidProtocolBufferException.j();
            }
            i2 |= (i4 & 127) << i3;
            if ((i4 & 128) == 0) {
                return i2;
            }
            i3 += 7;
        }
        while (i3 < 64) {
            int i5 = inputStream.read();
            if (i5 == -1) {
                throw InvalidProtocolBufferException.j();
            }
            if ((i5 & 128) == 0) {
                return i2;
            }
            i3 += 7;
        }
        throw InvalidProtocolBufferException.g();
    }

    public abstract int A();

    public abstract int B();

    public abstract long C();

    public abstract boolean D(int i);

    public abstract void a(int i);

    public abstract int d();

    public abstract boolean e();

    public abstract void i(int i);

    public abstract int j(int i);

    public abstract boolean k();

    public abstract jt l();

    public abstract double m();

    public abstract int n();

    public abstract int o();

    public abstract long p();

    public abstract float q();

    public abstract int r();

    public abstract long s();

    public abstract int u();

    public abstract long v();

    public abstract int w();

    public abstract long x();

    public abstract String y();

    public abstract String z();
}
