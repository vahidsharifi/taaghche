package com.google.protobuf;

import androidx.exifinterface.media.ExifInterface;
import com.google.protobuf.p;
import com.google.protobuf.r;
import defpackage.jt;
import defpackage.p12;
import defpackage.rl2;
import defpackage.xw3;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    public static final class a {
        public int a;
        public long b;
        public Object c;
        public final k d;

        public a(k kVar) {
            kVar.getClass();
            this.d = kVar;
        }
    }

    public static int a(byte[] bArr, int i, a aVar) {
        int iU = u(bArr, i, aVar);
        int i2 = aVar.a;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.h();
        }
        if (i2 > bArr.length - iU) {
            throw InvalidProtocolBufferException.j();
        }
        if (i2 == 0) {
            aVar.c = jt.b;
            return iU;
        }
        aVar.c = jt.d(bArr, iU, i2);
        return iU + i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int b(int i, byte[] bArr, int i2, int i3, p.c<?, ?> cVar, p.e<?, ?> eVar, m0<n0, n0> m0Var, a aVar) {
        Object objValueOf;
        Object objValueOf2;
        Object objG;
        n<p.d> nVar = cVar.extensions;
        int i4 = i >>> 3;
        p.d dVar = eVar.d;
        if (dVar.d && dVar.e) {
            switch (dVar.c.ordinal()) {
                case 0:
                    j jVar = new j();
                    int i5 = i(bArr, i2, jVar, aVar);
                    nVar.o(eVar.d, jVar);
                    return i5;
                case 1:
                    o oVar = new o();
                    int iL = l(bArr, i2, oVar, aVar);
                    nVar.o(eVar.d, oVar);
                    return iL;
                case 2:
                case 3:
                    w wVar = new w();
                    int iP = p(bArr, i2, wVar, aVar);
                    nVar.o(eVar.d, wVar);
                    return iP;
                case 4:
                case 12:
                    q qVar = new q();
                    int iO = o(bArr, i2, qVar, aVar);
                    nVar.o(eVar.d, qVar);
                    return iO;
                case 5:
                case 15:
                    w wVar2 = new w();
                    int iK = k(bArr, i2, wVar2, aVar);
                    nVar.o(eVar.d, wVar2);
                    return iK;
                case 6:
                case 14:
                    q qVar2 = new q();
                    int iJ = j(bArr, i2, qVar2, aVar);
                    nVar.o(eVar.d, qVar2);
                    return iJ;
                case 7:
                    f fVar = new f();
                    int iH = h(bArr, i2, fVar, aVar);
                    nVar.o(eVar.d, fVar);
                    return iH;
                case 8:
                case 9:
                case 10:
                case 11:
                default:
                    StringBuilder sbA = p12.a("Type cannot be packed: ");
                    sbA.append(eVar.d.c);
                    throw new IllegalStateException(sbA.toString());
                case 13:
                    q qVar3 = new q();
                    int iO2 = o(bArr, i2, qVar3, aVar);
                    n0 n0Var = cVar.unknownFields;
                    n0 n0Var2 = (n0) j0.y(i4, qVar3, eVar.d.a, n0Var != n0.f ? n0Var : null, m0Var);
                    if (n0Var2 != null) {
                        cVar.unknownFields = n0Var2;
                    }
                    nVar.o(eVar.d, qVar3);
                    return iO2;
                case 16:
                    q qVar4 = new q();
                    int iM = m(bArr, i2, qVar4, aVar);
                    nVar.o(eVar.d, qVar4);
                    return iM;
                case 17:
                    w wVar3 = new w();
                    int iN = n(bArr, i2, wVar3, aVar);
                    nVar.o(eVar.d, wVar3);
                    return iN;
            }
        }
        xw3 xw3Var = dVar.c;
        if (xw3Var != xw3.p) {
            switch (xw3Var.ordinal()) {
                case 0:
                    objValueOf = Double.valueOf(Double.longBitsToDouble(d(bArr, i2)));
                    objValueOf = objValueOf;
                    i2 += 8;
                    break;
                case 1:
                    objValueOf2 = Float.valueOf(Float.intBitsToFloat(c(bArr, i2)));
                    objValueOf = objValueOf2;
                    i2 += 4;
                    break;
                case 2:
                case 3:
                    i2 = w(bArr, i2, aVar);
                    objValueOf = Long.valueOf(aVar.b);
                    break;
                case 4:
                case 12:
                    i2 = u(bArr, i2, aVar);
                    objValueOf = Integer.valueOf(aVar.a);
                    break;
                case 5:
                case 15:
                    objValueOf = Long.valueOf(d(bArr, i2));
                    objValueOf = objValueOf;
                    i2 += 8;
                    break;
                case 6:
                case 14:
                    objValueOf2 = Integer.valueOf(c(bArr, i2));
                    objValueOf = objValueOf2;
                    i2 += 4;
                    break;
                case 7:
                    i2 = w(bArr, i2, aVar);
                    objValueOf = Boolean.valueOf(aVar.b != 0);
                    break;
                case 8:
                    i2 = q(bArr, i2, aVar);
                    objValueOf = aVar.c;
                    break;
                case 9:
                    i2 = e(rl2.c.a(eVar.c.getClass()), bArr, i2, i3, (i4 << 3) | 4, aVar);
                    objValueOf = aVar.c;
                    break;
                case 10:
                    i2 = f(rl2.c.a(eVar.c.getClass()), bArr, i2, i3, aVar);
                    objValueOf = aVar.c;
                    break;
                case 11:
                    i2 = a(bArr, i2, aVar);
                    objValueOf = aVar.c;
                    break;
                case 13:
                    throw new IllegalStateException("Shouldn't reach here.");
                case 16:
                    i2 = u(bArr, i2, aVar);
                    objValueOf = Integer.valueOf(g.b(aVar.a));
                    break;
                case 17:
                    i2 = w(bArr, i2, aVar);
                    objValueOf = Long.valueOf(g.c(aVar.b));
                    break;
            }
        } else {
            i2 = u(bArr, i2, aVar);
            if (eVar.d.a.findValueByNumber(aVar.a) == null) {
                n0 n0Var3 = cVar.unknownFields;
                if (n0Var3 == n0.f) {
                    n0Var3 = new n0();
                    cVar.unknownFields = n0Var3;
                }
                j0.D(i4, aVar.a, n0Var3, m0Var);
                return i2;
            }
            objValueOf = Integer.valueOf(aVar.a);
        }
        p.d dVar2 = eVar.d;
        if (dVar2.d) {
            nVar.a(dVar2, objValueOf);
        } else {
            int iOrdinal = dVar2.c.ordinal();
            if ((iOrdinal == 9 || iOrdinal == 10) && (objG = nVar.g(eVar.d)) != null) {
                objValueOf = r.c(objG, objValueOf);
            }
            nVar.o(eVar.d, objValueOf);
        }
        return i2;
    }

    public static int c(byte[] bArr, int i) {
        return ((bArr[i + 3] & ExifInterface.MARKER) << 24) | (bArr[i] & ExifInterface.MARKER) | ((bArr[i + 1] & ExifInterface.MARKER) << 8) | ((bArr[i + 2] & ExifInterface.MARKER) << 16);
    }

    public static long d(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static int e(i0 i0Var, byte[] bArr, int i, int i2, int i3, a aVar) {
        d0 d0Var = (d0) i0Var;
        Object objB = d0Var.b();
        int iK = d0Var.K(objB, bArr, i, i2, i3, aVar);
        d0Var.f(objB);
        aVar.c = objB;
        return iK;
    }

    public static int f(i0 i0Var, byte[] bArr, int i, int i2, a aVar) {
        int iT = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iT = t(i3, bArr, iT, aVar);
            i3 = aVar.a;
        }
        int i4 = iT;
        if (i3 < 0 || i3 > i2 - i4) {
            throw InvalidProtocolBufferException.j();
        }
        Object objB = i0Var.b();
        int i5 = i3 + i4;
        i0Var.i(objB, bArr, i4, i5, aVar);
        i0Var.f(objB);
        aVar.c = objB;
        return i5;
    }

    public static int g(i0<?> i0Var, int i, byte[] bArr, int i2, int i3, r.j<?> jVar, a aVar) {
        int iF = f(i0Var, bArr, i2, i3, aVar);
        jVar.add(aVar.c);
        while (iF < i3) {
            int iU = u(bArr, iF, aVar);
            if (i != aVar.a) {
                break;
            }
            iF = f(i0Var, bArr, iU, i3, aVar);
            jVar.add(aVar.c);
        }
        return iF;
    }

    public static int h(byte[] bArr, int i, r.j<?> jVar, a aVar) throws InvalidProtocolBufferException {
        f fVar = (f) jVar;
        int iU = u(bArr, i, aVar);
        int i2 = aVar.a + iU;
        while (iU < i2) {
            iU = w(bArr, iU, aVar);
            fVar.b(aVar.b != 0);
        }
        if (iU == i2) {
            return iU;
        }
        throw InvalidProtocolBufferException.j();
    }

    public static int i(byte[] bArr, int i, r.j<?> jVar, a aVar) throws InvalidProtocolBufferException {
        j jVar2 = (j) jVar;
        int iU = u(bArr, i, aVar);
        int i2 = aVar.a + iU;
        while (iU < i2) {
            jVar2.b(Double.longBitsToDouble(d(bArr, iU)));
            iU += 8;
        }
        if (iU == i2) {
            return iU;
        }
        throw InvalidProtocolBufferException.j();
    }

    public static int j(byte[] bArr, int i, r.j<?> jVar, a aVar) throws InvalidProtocolBufferException {
        q qVar = (q) jVar;
        int iU = u(bArr, i, aVar);
        int i2 = aVar.a + iU;
        while (iU < i2) {
            qVar.b(c(bArr, iU));
            iU += 4;
        }
        if (iU == i2) {
            return iU;
        }
        throw InvalidProtocolBufferException.j();
    }

    public static int k(byte[] bArr, int i, r.j<?> jVar, a aVar) throws InvalidProtocolBufferException {
        w wVar = (w) jVar;
        int iU = u(bArr, i, aVar);
        int i2 = aVar.a + iU;
        while (iU < i2) {
            wVar.b(d(bArr, iU));
            iU += 8;
        }
        if (iU == i2) {
            return iU;
        }
        throw InvalidProtocolBufferException.j();
    }

    public static int l(byte[] bArr, int i, r.j<?> jVar, a aVar) throws InvalidProtocolBufferException {
        o oVar = (o) jVar;
        int iU = u(bArr, i, aVar);
        int i2 = aVar.a + iU;
        while (iU < i2) {
            oVar.b(Float.intBitsToFloat(c(bArr, iU)));
            iU += 4;
        }
        if (iU == i2) {
            return iU;
        }
        throw InvalidProtocolBufferException.j();
    }

    public static int m(byte[] bArr, int i, r.j<?> jVar, a aVar) throws InvalidProtocolBufferException {
        q qVar = (q) jVar;
        int iU = u(bArr, i, aVar);
        int i2 = aVar.a + iU;
        while (iU < i2) {
            iU = u(bArr, iU, aVar);
            qVar.b(g.b(aVar.a));
        }
        if (iU == i2) {
            return iU;
        }
        throw InvalidProtocolBufferException.j();
    }

    public static int n(byte[] bArr, int i, r.j<?> jVar, a aVar) throws InvalidProtocolBufferException {
        w wVar = (w) jVar;
        int iU = u(bArr, i, aVar);
        int i2 = aVar.a + iU;
        while (iU < i2) {
            iU = w(bArr, iU, aVar);
            wVar.b(g.c(aVar.b));
        }
        if (iU == i2) {
            return iU;
        }
        throw InvalidProtocolBufferException.j();
    }

    public static int o(byte[] bArr, int i, r.j<?> jVar, a aVar) {
        q qVar = (q) jVar;
        int iU = u(bArr, i, aVar);
        int i2 = aVar.a + iU;
        while (iU < i2) {
            iU = u(bArr, iU, aVar);
            qVar.b(aVar.a);
        }
        if (iU == i2) {
            return iU;
        }
        throw InvalidProtocolBufferException.j();
    }

    public static int p(byte[] bArr, int i, r.j<?> jVar, a aVar) throws InvalidProtocolBufferException {
        w wVar = (w) jVar;
        int iU = u(bArr, i, aVar);
        int i2 = aVar.a + iU;
        while (iU < i2) {
            iU = w(bArr, iU, aVar);
            wVar.b(aVar.b);
        }
        if (iU == i2) {
            return iU;
        }
        throw InvalidProtocolBufferException.j();
    }

    public static int q(byte[] bArr, int i, a aVar) throws InvalidProtocolBufferException {
        int iU = u(bArr, i, aVar);
        int i2 = aVar.a;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.h();
        }
        if (i2 == 0) {
            aVar.c = "";
            return iU;
        }
        aVar.c = new String(bArr, iU, i2, r.a);
        return iU + i2;
    }

    public static int r(byte[] bArr, int i, a aVar) throws InvalidProtocolBufferException {
        int iU = u(bArr, i, aVar);
        int i2 = aVar.a;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.h();
        }
        if (i2 == 0) {
            aVar.c = "";
            return iU;
        }
        aVar.c = Utf8.b(bArr, iU, i2);
        return iU + i2;
    }

    public static int s(int i, byte[] bArr, int i2, int i3, n0 n0Var, a aVar) {
        if ((i >>> 3) == 0) {
            throw InvalidProtocolBufferException.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iW = w(bArr, i2, aVar);
            n0Var.e(i, Long.valueOf(aVar.b));
            return iW;
        }
        if (i4 == 1) {
            n0Var.e(i, Long.valueOf(d(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iU = u(bArr, i2, aVar);
            int i5 = aVar.a;
            if (i5 < 0) {
                throw InvalidProtocolBufferException.h();
            }
            if (i5 > bArr.length - iU) {
                throw InvalidProtocolBufferException.j();
            }
            if (i5 == 0) {
                n0Var.e(i, jt.b);
            } else {
                n0Var.e(i, jt.d(bArr, iU, i5));
            }
            return iU + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            n0Var.e(i, Integer.valueOf(c(bArr, i2)));
            return i2 + 4;
        }
        n0 n0Var2 = new n0();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iU2 = u(bArr, i2, aVar);
            int i8 = aVar.a;
            if (i8 == i6) {
                i7 = i8;
                i2 = iU2;
                break;
            }
            i7 = i8;
            i2 = s(i8, bArr, iU2, i3, n0Var2, aVar);
        }
        if (i2 > i3 || i7 != i6) {
            throw InvalidProtocolBufferException.i();
        }
        n0Var.e(i, n0Var2);
        return i2;
    }

    public static int t(int i, byte[] bArr, int i2, a aVar) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            aVar.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            aVar.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            aVar.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            aVar.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                aVar.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int u(byte[] bArr, int i, a aVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return t(b, bArr, i2, aVar);
        }
        aVar.a = b;
        return i2;
    }

    public static int v(int i, byte[] bArr, int i2, int i3, r.j<?> jVar, a aVar) {
        q qVar = (q) jVar;
        int iU = u(bArr, i2, aVar);
        qVar.b(aVar.a);
        while (iU < i3) {
            int iU2 = u(bArr, iU, aVar);
            if (i != aVar.a) {
                break;
            }
            iU = u(bArr, iU2, aVar);
            qVar.b(aVar.a);
        }
        return iU;
    }

    public static int w(byte[] bArr, int i, a aVar) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            aVar.b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b = bArr[i2];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        aVar.b = j2;
        return i3;
    }

    public static int x(int i, byte[] bArr, int i2, int i3, a aVar) {
        if ((i >>> 3) == 0) {
            throw InvalidProtocolBufferException.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return w(bArr, i2, aVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return u(bArr, i2, aVar) + aVar.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw InvalidProtocolBufferException.b();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = u(bArr, i2, aVar);
            i6 = aVar.a;
            if (i6 == i5) {
                break;
            }
            i2 = x(i6, bArr, i2, i3, aVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw InvalidProtocolBufferException.i();
        }
        return i2;
    }
}
