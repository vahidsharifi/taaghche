package com.google.protobuf;

import androidx.exifinterface.media.ExifInterface;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.x;
import defpackage.jq1;
import defpackage.jt;
import defpackage.rl2;
import defpackage.xw3;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e implements h0 {

    public static final class a extends e {
        public final boolean a = true;
        public final byte[] b;
        public int c;
        public int d;
        public int e;
        public int f;

        public a(ByteBuffer byteBuffer) {
            this.b = byteBuffer.array();
            this.c = byteBuffer.position() + byteBuffer.arrayOffset();
            this.d = byteBuffer.limit() + byteBuffer.arrayOffset();
        }

        @Override // com.google.protobuf.h0
        public final <T> T A(Class<T> cls, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(3);
            return (T) S(rl2.c.a(cls), kVar);
        }

        @Override // com.google.protobuf.h0
        public final int B() throws InvalidProtocolBufferException {
            if (Q()) {
                return Integer.MAX_VALUE;
            }
            int iA0 = a0();
            this.e = iA0;
            if (iA0 == this.f) {
                return Integer.MAX_VALUE;
            }
            return iA0 >>> 3;
        }

        @Override // com.google.protobuf.h0
        public final void C(List<String> list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            Z(list, false);
        }

        @Override // com.google.protobuf.h0
        public final <T> T D(i0<T> i0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(2);
            return (T) X(i0Var, kVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.h0
        public final <K, V> void E(Map<K, V> map, x.a<K, V> aVar, k kVar) throws InvalidProtocolBufferException {
            f0(2);
            int iA0 = a0();
            d0(iA0);
            int i = this.d;
            this.d = this.c + iA0;
            try {
                Object objR = aVar.b;
                Object objR2 = aVar.d;
                while (true) {
                    int iB = B();
                    if (iB == Integer.MAX_VALUE) {
                        map.put(objR, objR2);
                        return;
                    }
                    if (iB == 1) {
                        objR = R(aVar.a, null, null);
                    } else if (iB != 2) {
                        try {
                            if (!J()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!J()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        objR2 = R(aVar.c, aVar.d.getClass(), kVar);
                    }
                }
            } finally {
                this.d = i;
            }
        }

        @Override // com.google.protobuf.h0
        public final void F(List<String> list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            Z(list, true);
        }

        @Override // com.google.protobuf.h0
        public final jt G() throws InvalidProtocolBufferException {
            jt jtVarD;
            f0(2);
            int iA0 = a0();
            if (iA0 == 0) {
                return jt.b;
            }
            d0(iA0);
            if (this.a) {
                byte[] bArr = this.b;
                int i = this.c;
                jt.h hVar = jt.b;
                jtVarD = new jt.d(bArr, i, iA0);
            } else {
                jtVarD = jt.d(this.b, this.c, iA0);
            }
            this.c += iA0;
            return jtVarD;
        }

        @Override // com.google.protobuf.h0
        public final void H(List<Float> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof o)) {
                int i3 = this.e & 7;
                if (i3 == 2) {
                    int iA0 = a0();
                    h0(iA0);
                    int i4 = this.c + iA0;
                    while (this.c < i4) {
                        list.add(Float.valueOf(Float.intBitsToFloat(U())));
                    }
                    return;
                }
                if (i3 != 5) {
                    throw InvalidProtocolBufferException.d();
                }
                do {
                    list.add(Float.valueOf(readFloat()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (a0() == this.e);
                this.c = i;
                return;
            }
            o oVar = (o) list;
            int i5 = this.e & 7;
            if (i5 == 2) {
                int iA02 = a0();
                h0(iA02);
                int i6 = this.c + iA02;
                while (this.c < i6) {
                    oVar.b(Float.intBitsToFloat(U()));
                }
                return;
            }
            if (i5 != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                oVar.b(readFloat());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (a0() == this.e);
            this.c = i2;
        }

        @Override // com.google.protobuf.h0
        public final int I() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(0);
            return a0();
        }

        /* JADX WARN: Removed duplicated region for block: B:44:0x0076  */
        @Override // com.google.protobuf.h0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean J() throws com.google.protobuf.InvalidProtocolBufferException {
            /*
                r7 = this;
                boolean r0 = r7.Q()
                r1 = 0
                if (r0 != 0) goto L94
                int r0 = r7.e
                int r2 = r7.f
                if (r0 != r2) goto Lf
                goto L94
            Lf:
                r3 = r0 & 7
                r4 = 1
                if (r3 == 0) goto L59
                if (r3 == r4) goto L53
                r1 = 2
                if (r3 == r1) goto L4b
                r1 = 4
                r5 = 3
                if (r3 == r5) goto L29
                r0 = 5
                if (r3 != r0) goto L24
                r7.g0(r1)
                return r4
            L24:
                com.google.protobuf.InvalidProtocolBufferException$InvalidWireTypeException r0 = com.google.protobuf.InvalidProtocolBufferException.d()
                throw r0
            L29:
                int r0 = r0 >>> r5
                int r0 = r0 << r5
                r0 = r0 | r1
                r7.f = r0
            L2e:
                int r0 = r7.B()
                r1 = 2147483647(0x7fffffff, float:NaN)
                if (r0 == r1) goto L3d
                boolean r0 = r7.J()
                if (r0 != 0) goto L2e
            L3d:
                int r0 = r7.e
                int r1 = r7.f
                if (r0 != r1) goto L46
                r7.f = r2
                return r4
            L46:
                com.google.protobuf.InvalidProtocolBufferException r0 = com.google.protobuf.InvalidProtocolBufferException.i()
                throw r0
            L4b:
                int r0 = r7.a0()
                r7.g0(r0)
                return r4
            L53:
                r0 = 8
                r7.g0(r0)
                return r4
            L59:
                int r0 = r7.d
                int r2 = r7.c
                int r0 = r0 - r2
                r3 = 10
                if (r0 < r3) goto L74
                byte[] r0 = r7.b
                r5 = 0
            L65:
                if (r5 >= r3) goto L74
                int r6 = r2 + 1
                r2 = r0[r2]
                if (r2 < 0) goto L70
                r7.c = r6
                goto L86
            L70:
                int r5 = r5 + 1
                r2 = r6
                goto L65
            L74:
                if (r1 >= r3) goto L8f
                int r0 = r7.c
                int r2 = r7.d
                if (r0 == r2) goto L8a
                byte[] r2 = r7.b
                int r5 = r0 + 1
                r7.c = r5
                r0 = r2[r0]
                if (r0 < 0) goto L87
            L86:
                return r4
            L87:
                int r1 = r1 + 1
                goto L74
            L8a:
                com.google.protobuf.InvalidProtocolBufferException r0 = com.google.protobuf.InvalidProtocolBufferException.j()
                throw r0
            L8f:
                com.google.protobuf.InvalidProtocolBufferException r0 = com.google.protobuf.InvalidProtocolBufferException.g()
                throw r0
            L94:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.e.a.J():boolean");
        }

        @Override // com.google.protobuf.h0
        public final int K() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(5);
            return T();
        }

        @Override // com.google.protobuf.h0
        public final void L(List<jt> list) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i;
            if ((this.e & 7) != 2) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                list.add(G());
                if (Q()) {
                    return;
                } else {
                    i = this.c;
                }
            } while (a0() == this.e);
            this.c = i;
        }

        @Override // com.google.protobuf.h0
        public final void M(List<Double> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof j)) {
                int i3 = this.e & 7;
                if (i3 == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (a0() == this.e);
                    this.c = i;
                    return;
                }
                if (i3 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iA0 = a0();
                i0(iA0);
                int i4 = this.c + iA0;
                while (this.c < i4) {
                    list.add(Double.valueOf(Double.longBitsToDouble(W())));
                }
                return;
            }
            j jVar = (j) list;
            int i5 = this.e & 7;
            if (i5 == 1) {
                do {
                    jVar.b(readDouble());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (a0() == this.e);
                this.c = i2;
                return;
            }
            if (i5 != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iA02 = a0();
            i0(iA02);
            int i6 = this.c + iA02;
            while (this.c < i6) {
                jVar.b(Double.longBitsToDouble(W()));
            }
        }

        @Override // com.google.protobuf.h0
        public final long N() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(0);
            return b0();
        }

        @Override // com.google.protobuf.h0
        public final String O() {
            return Y(true);
        }

        @Override // com.google.protobuf.h0
        public final void P(List<Long> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int i3 = this.e & 7;
                if (i3 == 1) {
                    do {
                        list.add(Long.valueOf(c()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (a0() == this.e);
                    this.c = i;
                    return;
                }
                if (i3 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iA0 = a0();
                i0(iA0);
                int i4 = this.c + iA0;
                while (this.c < i4) {
                    list.add(Long.valueOf(W()));
                }
                return;
            }
            w wVar = (w) list;
            int i5 = this.e & 7;
            if (i5 == 1) {
                do {
                    wVar.b(c());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (a0() == this.e);
                this.c = i2;
                return;
            }
            if (i5 != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iA02 = a0();
            i0(iA02);
            int i6 = this.c + iA02;
            while (this.c < i6) {
                wVar.b(W());
            }
        }

        public final boolean Q() {
            return this.c == this.d;
        }

        public final Object R(xw3 xw3Var, Class<?> cls, k kVar) {
            switch (xw3Var.ordinal()) {
                case 0:
                    return Double.valueOf(readDouble());
                case 1:
                    return Float.valueOf(readFloat());
                case 2:
                    return Long.valueOf(N());
                case 3:
                    return Long.valueOf(b());
                case 4:
                    return Integer.valueOf(I());
                case 5:
                    return Long.valueOf(c());
                case 6:
                    return Integer.valueOf(j());
                case 7:
                    return Boolean.valueOf(k());
                case 8:
                    return Y(true);
                case 9:
                default:
                    throw new RuntimeException("unsupported field type.");
                case 10:
                    return i(cls, kVar);
                case 11:
                    return G();
                case 12:
                    return Integer.valueOf(p());
                case 13:
                    return Integer.valueOf(u());
                case 14:
                    return Integer.valueOf(K());
                case 15:
                    return Long.valueOf(m());
                case 16:
                    return Integer.valueOf(w());
                case 17:
                    return Long.valueOf(x());
            }
        }

        public final <T> T S(i0<T> i0Var, k kVar) {
            int i = this.f;
            this.f = ((this.e >>> 3) << 3) | 4;
            try {
                T tB = i0Var.b();
                i0Var.h(tB, this, kVar);
                i0Var.f(tB);
                if (this.e == this.f) {
                    return tB;
                }
                throw InvalidProtocolBufferException.i();
            } finally {
                this.f = i;
            }
        }

        public final int T() throws InvalidProtocolBufferException {
            d0(4);
            return U();
        }

        public final int U() {
            int i = this.c;
            byte[] bArr = this.b;
            this.c = i + 4;
            return ((bArr[i + 3] & ExifInterface.MARKER) << 24) | (bArr[i] & ExifInterface.MARKER) | ((bArr[i + 1] & ExifInterface.MARKER) << 8) | ((bArr[i + 2] & ExifInterface.MARKER) << 16);
        }

        public final long V() throws InvalidProtocolBufferException {
            d0(8);
            return W();
        }

        public final long W() {
            int i = this.c;
            byte[] bArr = this.b;
            this.c = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        public final <T> T X(i0<T> i0Var, k kVar) throws InvalidProtocolBufferException {
            int iA0 = a0();
            d0(iA0);
            int i = this.d;
            int i2 = this.c + iA0;
            this.d = i2;
            try {
                T tB = i0Var.b();
                i0Var.h(tB, this, kVar);
                i0Var.f(tB);
                if (this.c == i2) {
                    return tB;
                }
                throw InvalidProtocolBufferException.i();
            } finally {
                this.d = i;
            }
        }

        public final String Y(boolean z) throws InvalidProtocolBufferException {
            f0(2);
            int iA0 = a0();
            if (iA0 == 0) {
                return "";
            }
            d0(iA0);
            if (z) {
                byte[] bArr = this.b;
                int i = this.c;
                if (!Utf8.g(bArr, i, i + iA0)) {
                    throw InvalidProtocolBufferException.c();
                }
            }
            String str = new String(this.b, this.c, iA0, r.a);
            this.c += iA0;
            return str;
        }

        public final void Z(List<String> list, boolean z) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i;
            int i2;
            if ((this.e & 7) != 2) {
                throw InvalidProtocolBufferException.d();
            }
            if (!(list instanceof jq1) || z) {
                do {
                    list.add(Y(z));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (a0() == this.e);
                this.c = i;
                return;
            }
            jq1 jq1Var = (jq1) list;
            do {
                jq1Var.a0(G());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (a0() == this.e);
            this.c = i2;
        }

        @Override // com.google.protobuf.h0
        public final void a(List<Integer> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof q)) {
                int i3 = this.e & 7;
                if (i3 != 0) {
                    if (i3 != 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int iA0 = this.c + a0();
                    while (this.c < iA0) {
                        list.add(Integer.valueOf(g.b(a0())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(w()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (a0() == this.e);
                this.c = i;
                return;
            }
            q qVar = (q) list;
            int i4 = this.e & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iA02 = this.c + a0();
                while (this.c < iA02) {
                    qVar.b(g.b(a0()));
                }
                return;
            }
            do {
                qVar.b(w());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (a0() == this.e);
            this.c = i2;
        }

        public final int a0() throws InvalidProtocolBufferException {
            int i;
            int i2 = this.c;
            int i3 = this.d;
            if (i3 == i2) {
                throw InvalidProtocolBufferException.j();
            }
            byte[] bArr = this.b;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.c = i4;
                return b;
            }
            if (i3 - i4 < 9) {
                return (int) c0();
            }
            int i5 = i4 + 1;
            int i6 = b ^ (bArr[i4] << 7);
            if (i6 < 0) {
                i = i6 ^ (-128);
            } else {
                int i7 = i5 + 1;
                int i8 = i6 ^ (bArr[i5] << 14);
                if (i8 >= 0) {
                    i = i8 ^ 16256;
                } else {
                    i5 = i7 + 1;
                    int i9 = i8 ^ (bArr[i7] << 21);
                    if (i9 < 0) {
                        i = i9 ^ (-2080896);
                    } else {
                        i7 = i5 + 1;
                        byte b2 = bArr[i5];
                        i = (i9 ^ (b2 << 28)) ^ 266354560;
                        if (b2 < 0) {
                            i5 = i7 + 1;
                            if (bArr[i7] < 0) {
                                i7 = i5 + 1;
                                if (bArr[i5] < 0) {
                                    i5 = i7 + 1;
                                    if (bArr[i7] < 0) {
                                        i7 = i5 + 1;
                                        if (bArr[i5] < 0) {
                                            i5 = i7 + 1;
                                            if (bArr[i7] < 0) {
                                                throw InvalidProtocolBufferException.g();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i5 = i7;
            }
            this.c = i5;
            return i;
        }

        @Override // com.google.protobuf.h0
        public final long b() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(0);
            return b0();
        }

        public final long b0() throws InvalidProtocolBufferException {
            long j;
            long j2;
            long j3;
            long j4;
            int i;
            int i2 = this.c;
            int i3 = this.d;
            if (i3 == i2) {
                throw InvalidProtocolBufferException.j();
            }
            byte[] bArr = this.b;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.c = i4;
                return b;
            }
            if (i3 - i4 < 9) {
                return c0();
            }
            int i5 = i4 + 1;
            int i6 = b ^ (bArr[i4] << 7);
            if (i6 >= 0) {
                int i7 = i5 + 1;
                int i8 = i6 ^ (bArr[i5] << 14);
                if (i8 >= 0) {
                    i5 = i7;
                    j4 = i8 ^ 16256;
                } else {
                    i5 = i7 + 1;
                    int i9 = i8 ^ (bArr[i7] << 21);
                    if (i9 < 0) {
                        i = i9 ^ (-2080896);
                    } else {
                        long j5 = i9;
                        int i10 = i5 + 1;
                        long j6 = j5 ^ (((long) bArr[i5]) << 28);
                        if (j6 >= 0) {
                            j3 = 266354560;
                        } else {
                            i5 = i10 + 1;
                            long j7 = j6 ^ (((long) bArr[i10]) << 35);
                            if (j7 < 0) {
                                j2 = -34093383808L;
                            } else {
                                i10 = i5 + 1;
                                j6 = j7 ^ (((long) bArr[i5]) << 42);
                                if (j6 >= 0) {
                                    j3 = 4363953127296L;
                                } else {
                                    i5 = i10 + 1;
                                    j7 = j6 ^ (((long) bArr[i10]) << 49);
                                    if (j7 < 0) {
                                        j2 = -558586000294016L;
                                    } else {
                                        int i11 = i5 + 1;
                                        j = (j7 ^ (((long) bArr[i5]) << 56)) ^ 71499008037633920L;
                                        if (j < 0) {
                                            i5 = i11 + 1;
                                            if (bArr[i11] < 0) {
                                                throw InvalidProtocolBufferException.g();
                                            }
                                        } else {
                                            i5 = i11;
                                        }
                                        j4 = j;
                                    }
                                }
                            }
                            j = j7 ^ j2;
                            j4 = j;
                        }
                        j4 = j3 ^ j6;
                        i5 = i10;
                    }
                }
                this.c = i5;
                return j4;
            }
            i = i6 ^ (-128);
            j4 = i;
            this.c = i5;
            return j4;
        }

        @Override // com.google.protobuf.h0
        public final long c() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(1);
            return V();
        }

        public final long c0() throws InvalidProtocolBufferException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                int i2 = this.c;
                if (i2 == this.d) {
                    throw InvalidProtocolBufferException.j();
                }
                byte[] bArr = this.b;
                this.c = i2 + 1;
                byte b = bArr[i2];
                j |= ((long) (b & 127)) << i;
                if ((b & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.g();
        }

        @Override // com.google.protobuf.h0
        public final void d(List<Integer> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof q)) {
                int i3 = this.e & 7;
                if (i3 == 2) {
                    int iA0 = a0();
                    h0(iA0);
                    int i4 = this.c + iA0;
                    while (this.c < i4) {
                        list.add(Integer.valueOf(U()));
                    }
                    return;
                }
                if (i3 != 5) {
                    throw InvalidProtocolBufferException.d();
                }
                do {
                    list.add(Integer.valueOf(K()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (a0() == this.e);
                this.c = i;
                return;
            }
            q qVar = (q) list;
            int i5 = this.e & 7;
            if (i5 == 2) {
                int iA02 = a0();
                h0(iA02);
                int i6 = this.c + iA02;
                while (this.c < i6) {
                    qVar.b(U());
                }
                return;
            }
            if (i5 != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                qVar.b(K());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (a0() == this.e);
            this.c = i2;
        }

        public final void d0(int i) throws InvalidProtocolBufferException {
            if (i < 0 || i > this.d - this.c) {
                throw InvalidProtocolBufferException.j();
            }
        }

        @Override // com.google.protobuf.h0
        public final int e() {
            return this.e;
        }

        public final void e0(int i) throws InvalidProtocolBufferException {
            if (this.c != i) {
                throw InvalidProtocolBufferException.j();
            }
        }

        @Override // com.google.protobuf.h0
        public final void f(List<Long> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int i3 = this.e & 7;
                if (i3 != 0) {
                    if (i3 != 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int iA0 = this.c + a0();
                    while (this.c < iA0) {
                        list.add(Long.valueOf(g.c(b0())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(x()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (a0() == this.e);
                this.c = i;
                return;
            }
            w wVar = (w) list;
            int i4 = this.e & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iA02 = this.c + a0();
                while (this.c < iA02) {
                    wVar.b(g.c(b0()));
                }
                return;
            }
            do {
                wVar.b(x());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (a0() == this.e);
            this.c = i2;
        }

        public final void f0(int i) throws InvalidProtocolBufferException.InvalidWireTypeException {
            if ((this.e & 7) != i) {
                throw InvalidProtocolBufferException.d();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.h0
        public final <T> void g(List<T> list, i0<T> i0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i;
            int i2 = this.e;
            if ((i2 & 7) != 3) {
                int i3 = InvalidProtocolBufferException.a;
                throw new InvalidProtocolBufferException.InvalidWireTypeException();
            }
            do {
                list.add(S(i0Var, kVar));
                if (Q()) {
                    return;
                } else {
                    i = this.c;
                }
            } while (a0() == i2);
            this.c = i;
        }

        public final void g0(int i) throws InvalidProtocolBufferException {
            d0(i);
            this.c += i;
        }

        @Override // com.google.protobuf.h0
        public final void h(List<Integer> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof q)) {
                int i3 = this.e & 7;
                if (i3 != 0) {
                    if (i3 != 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int iA0 = this.c + a0();
                    while (this.c < iA0) {
                        list.add(Integer.valueOf(a0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(p()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (a0() == this.e);
                this.c = i;
                return;
            }
            q qVar = (q) list;
            int i4 = this.e & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iA02 = this.c + a0();
                while (this.c < iA02) {
                    qVar.b(a0());
                }
                return;
            }
            do {
                qVar.b(p());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (a0() == this.e);
            this.c = i2;
        }

        public final void h0(int i) throws InvalidProtocolBufferException {
            d0(i);
            if ((i & 3) != 0) {
                throw InvalidProtocolBufferException.i();
            }
        }

        @Override // com.google.protobuf.h0
        public final <T> T i(Class<T> cls, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(2);
            return (T) X(rl2.c.a(cls), kVar);
        }

        public final void i0(int i) throws InvalidProtocolBufferException {
            d0(i);
            if ((i & 7) != 0) {
                throw InvalidProtocolBufferException.i();
            }
        }

        @Override // com.google.protobuf.h0
        public final int j() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(5);
            return T();
        }

        @Override // com.google.protobuf.h0
        public final boolean k() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(0);
            return a0() != 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.h0
        public final <T> void l(List<T> list, i0<T> i0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
            int i;
            int i2 = this.e;
            if ((i2 & 7) != 2) {
                int i3 = InvalidProtocolBufferException.a;
                throw new InvalidProtocolBufferException.InvalidWireTypeException();
            }
            do {
                list.add(X(i0Var, kVar));
                if (Q()) {
                    return;
                } else {
                    i = this.c;
                }
            } while (a0() == i2);
            this.c = i;
        }

        @Override // com.google.protobuf.h0
        public final long m() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(1);
            return V();
        }

        @Override // com.google.protobuf.h0
        public final void n(List<Long> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int i3 = this.e & 7;
                if (i3 == 0) {
                    do {
                        list.add(Long.valueOf(b()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (a0() == this.e);
                    this.c = i;
                    return;
                }
                if (i3 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iA0 = this.c + a0();
                while (this.c < iA0) {
                    list.add(Long.valueOf(b0()));
                }
                e0(iA0);
                return;
            }
            w wVar = (w) list;
            int i4 = this.e & 7;
            if (i4 == 0) {
                do {
                    wVar.b(b());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (a0() == this.e);
                this.c = i2;
                return;
            }
            if (i4 != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iA02 = this.c + a0();
            while (this.c < iA02) {
                wVar.b(b0());
            }
            e0(iA02);
        }

        @Override // com.google.protobuf.h0
        public final <T> T o(i0<T> i0Var, k kVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(3);
            return (T) S(i0Var, kVar);
        }

        @Override // com.google.protobuf.h0
        public final int p() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(0);
            return a0();
        }

        @Override // com.google.protobuf.h0
        public final void q(List<Long> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int i3 = this.e & 7;
                if (i3 == 0) {
                    do {
                        list.add(Long.valueOf(N()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (a0() == this.e);
                    this.c = i;
                    return;
                }
                if (i3 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iA0 = this.c + a0();
                while (this.c < iA0) {
                    list.add(Long.valueOf(b0()));
                }
                e0(iA0);
                return;
            }
            w wVar = (w) list;
            int i4 = this.e & 7;
            if (i4 == 0) {
                do {
                    wVar.b(N());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (a0() == this.e);
                this.c = i2;
                return;
            }
            if (i4 != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iA02 = this.c + a0();
            while (this.c < iA02) {
                wVar.b(b0());
            }
            e0(iA02);
        }

        @Override // com.google.protobuf.h0
        public final void r(List<Long> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int i3 = this.e & 7;
                if (i3 == 1) {
                    do {
                        list.add(Long.valueOf(m()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (a0() == this.e);
                    this.c = i;
                    return;
                }
                if (i3 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iA0 = a0();
                i0(iA0);
                int i4 = this.c + iA0;
                while (this.c < i4) {
                    list.add(Long.valueOf(W()));
                }
                return;
            }
            w wVar = (w) list;
            int i5 = this.e & 7;
            if (i5 == 1) {
                do {
                    wVar.b(m());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (a0() == this.e);
                this.c = i2;
                return;
            }
            if (i5 != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iA02 = a0();
            i0(iA02);
            int i6 = this.c + iA02;
            while (this.c < i6) {
                wVar.b(W());
            }
        }

        @Override // com.google.protobuf.h0
        public final double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(1);
            return Double.longBitsToDouble(V());
        }

        @Override // com.google.protobuf.h0
        public final float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(5);
            return Float.intBitsToFloat(T());
        }

        @Override // com.google.protobuf.h0
        public final void s(List<Integer> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof q)) {
                int i3 = this.e & 7;
                if (i3 == 0) {
                    do {
                        list.add(Integer.valueOf(I()));
                        if (Q()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (a0() == this.e);
                    this.c = i;
                    return;
                }
                if (i3 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iA0 = this.c + a0();
                while (this.c < iA0) {
                    list.add(Integer.valueOf(a0()));
                }
                e0(iA0);
                return;
            }
            q qVar = (q) list;
            int i4 = this.e & 7;
            if (i4 == 0) {
                do {
                    qVar.b(I());
                    if (Q()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (a0() == this.e);
                this.c = i2;
                return;
            }
            if (i4 != 2) {
                throw InvalidProtocolBufferException.d();
            }
            int iA02 = this.c + a0();
            while (this.c < iA02) {
                qVar.b(a0());
            }
            e0(iA02);
        }

        @Override // com.google.protobuf.h0
        public final void t(List<Integer> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof q)) {
                int i3 = this.e & 7;
                if (i3 != 0) {
                    if (i3 != 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int iA0 = this.c + a0();
                    while (this.c < iA0) {
                        list.add(Integer.valueOf(a0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(u()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (a0() == this.e);
                this.c = i;
                return;
            }
            q qVar = (q) list;
            int i4 = this.e & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iA02 = this.c + a0();
                while (this.c < iA02) {
                    qVar.b(a0());
                }
                return;
            }
            do {
                qVar.b(u());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (a0() == this.e);
            this.c = i2;
        }

        @Override // com.google.protobuf.h0
        public final int u() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(0);
            return a0();
        }

        @Override // com.google.protobuf.h0
        public final void v(List<Integer> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof q)) {
                int i3 = this.e & 7;
                if (i3 == 2) {
                    int iA0 = a0();
                    h0(iA0);
                    int i4 = this.c + iA0;
                    while (this.c < i4) {
                        list.add(Integer.valueOf(U()));
                    }
                    return;
                }
                if (i3 != 5) {
                    throw InvalidProtocolBufferException.d();
                }
                do {
                    list.add(Integer.valueOf(j()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (a0() == this.e);
                this.c = i;
                return;
            }
            q qVar = (q) list;
            int i5 = this.e & 7;
            if (i5 == 2) {
                int iA02 = a0();
                h0(iA02);
                int i6 = this.c + iA02;
                while (this.c < i6) {
                    qVar.b(U());
                }
                return;
            }
            if (i5 != 5) {
                throw InvalidProtocolBufferException.d();
            }
            do {
                qVar.b(j());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (a0() == this.e);
            this.c = i2;
        }

        @Override // com.google.protobuf.h0
        public final int w() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(0);
            return g.b(a0());
        }

        @Override // com.google.protobuf.h0
        public final long x() throws InvalidProtocolBufferException.InvalidWireTypeException {
            f0(0);
            return g.c(b0());
        }

        @Override // com.google.protobuf.h0
        public final void y(List<Boolean> list) throws InvalidProtocolBufferException {
            int i;
            int i2;
            if (!(list instanceof f)) {
                int i3 = this.e & 7;
                if (i3 != 0) {
                    if (i3 != 2) {
                        throw InvalidProtocolBufferException.d();
                    }
                    int iA0 = this.c + a0();
                    while (this.c < iA0) {
                        list.add(Boolean.valueOf(a0() != 0));
                    }
                    e0(iA0);
                    return;
                }
                do {
                    list.add(Boolean.valueOf(k()));
                    if (Q()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (a0() == this.e);
                this.c = i;
                return;
            }
            f fVar = (f) list;
            int i4 = this.e & 7;
            if (i4 != 0) {
                if (i4 != 2) {
                    throw InvalidProtocolBufferException.d();
                }
                int iA02 = this.c + a0();
                while (this.c < iA02) {
                    fVar.b(a0() != 0);
                }
                e0(iA02);
                return;
            }
            do {
                fVar.b(k());
                if (Q()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (a0() == this.e);
            this.c = i2;
        }

        @Override // com.google.protobuf.h0
        public final String z() {
            return Y(false);
        }
    }
}
