package com.google.android.gms.internal.places;

import androidx.exifinterface.media.ExifInterface;
import defpackage.es4;
import defpackage.ia4;
import defpackage.sb4;
import defpackage.y74;

/* JADX INFO: loaded from: classes2.dex */
public final class i {
    public static int a(int i, byte[] bArr, int i2, int i3, zzbh<?> zzbhVar, es4 es4Var) {
        y74 y74Var = (y74) zzbhVar;
        int iJ = j(bArr, i2, es4Var);
        y74Var.c(es4Var.a);
        while (iJ < i3) {
            int iJ2 = j(bArr, iJ, es4Var);
            if (i != es4Var.a) {
                break;
            }
            iJ = j(bArr, iJ2, es4Var);
            y74Var.c(es4Var.a);
        }
        return iJ;
    }

    public static int b(int i, byte[] bArr, int i2, int i3, zzdr zzdrVar, es4 es4Var) throws zzbk {
        if ((i >>> 3) == 0) {
            throw zzbk.c();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iK = k(bArr, i2, es4Var);
            zzdrVar.a(i, Long.valueOf(es4Var.b));
            return iK;
        }
        if (i4 == 1) {
            zzdrVar.a(i, Long.valueOf(l(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iJ = j(bArr, i2, es4Var);
            int i5 = es4Var.a;
            if (i5 < 0) {
                throw zzbk.b();
            }
            if (i5 > bArr.length - iJ) {
                throw zzbk.a();
            }
            if (i5 == 0) {
                zzdrVar.a(i, zzw.zzeg);
            } else {
                zzdrVar.a(i, zzw.zzc(bArr, iJ, i5));
            }
            return iJ + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw zzbk.c();
            }
            zzdrVar.a(i, Integer.valueOf(h(bArr, i2)));
            return i2 + 4;
        }
        zzdr zzdrVar2 = new zzdr();
        int i6 = (i & (-8)) | 4;
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iJ2 = j(bArr, i2, es4Var);
            int i8 = es4Var.a;
            if (i8 == i6) {
                i7 = i8;
                i2 = iJ2;
                break;
            }
            i7 = i8;
            i2 = b(i8, bArr, iJ2, i3, zzdrVar2, es4Var);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzbk.d();
        }
        zzdrVar.a(i, zzdrVar2);
        return i2;
    }

    public static int c(int i, byte[] bArr, int i2, int i3, es4 es4Var) throws zzbk {
        if ((i >>> 3) == 0) {
            throw zzbk.c();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return k(bArr, i2, es4Var);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return j(bArr, i2, es4Var) + es4Var.a;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw zzbk.c();
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = j(bArr, i2, es4Var);
            i6 = es4Var.a;
            if (i6 == i5) {
                break;
            }
            i2 = c(i6, bArr, i2, i3, es4Var);
        }
        if (i2 > i3 || i6 != i5) {
            throw zzbk.d();
        }
        return i2;
    }

    public static int d(int i, byte[] bArr, int i2, es4 es4Var) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            es4Var.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            es4Var.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            es4Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            es4Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                es4Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int e(sb4<?> sb4Var, int i, byte[] bArr, int i2, int i3, zzbh<?> zzbhVar, es4 es4Var) throws zzbk {
        int iG = g(sb4Var, bArr, i2, i3, es4Var);
        zzbhVar.add(es4Var.c);
        while (iG < i3) {
            int iJ = j(bArr, iG, es4Var);
            if (i != es4Var.a) {
                break;
            }
            iG = g(sb4Var, bArr, iJ, i3, es4Var);
            zzbhVar.add(es4Var.c);
        }
        return iG;
    }

    public static int f(sb4 sb4Var, byte[] bArr, int i, int i2, int i3, es4 es4Var) {
        ia4 ia4Var = (ia4) sb4Var;
        Object objA = ia4Var.k.a(ia4Var.e);
        int iR = ia4Var.r(objA, bArr, i, i2, i3, es4Var);
        ia4Var.f(objA);
        es4Var.c = objA;
        return iR;
    }

    public static int g(sb4 sb4Var, byte[] bArr, int i, int i2, es4 es4Var) throws zzbk {
        int iD = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iD = d(i3, bArr, iD, es4Var);
            i3 = es4Var.a;
        }
        int i4 = iD;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzbk.a();
        }
        Object objB = sb4Var.b();
        int i5 = i3 + i4;
        sb4Var.g(objB, bArr, i4, i5, es4Var);
        sb4Var.f(objB);
        es4Var.c = objB;
        return i5;
    }

    public static int h(byte[] bArr, int i) {
        return ((bArr[i + 3] & ExifInterface.MARKER) << 24) | (bArr[i] & ExifInterface.MARKER) | ((bArr[i + 1] & ExifInterface.MARKER) << 8) | ((bArr[i + 2] & ExifInterface.MARKER) << 16);
    }

    public static int i(byte[] bArr, int i, zzbh<?> zzbhVar, es4 es4Var) throws zzbk {
        y74 y74Var = (y74) zzbhVar;
        int iJ = j(bArr, i, es4Var);
        int i2 = es4Var.a + iJ;
        while (iJ < i2) {
            iJ = j(bArr, iJ, es4Var);
            y74Var.c(es4Var.a);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw zzbk.a();
    }

    public static int j(byte[] bArr, int i, es4 es4Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return d(b, bArr, i2, es4Var);
        }
        es4Var.a = b;
        return i2;
    }

    public static int k(byte[] bArr, int i, es4 es4Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            es4Var.b = j;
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
        es4Var.b = j2;
        return i3;
    }

    public static long l(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static int m(byte[] bArr, int i, es4 es4Var) throws zzbk {
        int iJ = j(bArr, i, es4Var);
        int i2 = es4Var.a;
        if (i2 < 0) {
            throw zzbk.b();
        }
        if (i2 == 0) {
            es4Var.c = "";
            return iJ;
        }
        es4Var.c = new String(bArr, iJ, i2, zzbd.a);
        return iJ + i2;
    }

    public static int n(byte[] bArr, int i, es4 es4Var) throws zzbk {
        int iJ = j(bArr, i, es4Var);
        int i2 = es4Var.a;
        if (i2 < 0) {
            throw zzbk.b();
        }
        if (i2 == 0) {
            es4Var.c = "";
            return iJ;
        }
        es4Var.c = e.a.k(bArr, iJ, i2);
        return iJ + i2;
    }

    public static int o(byte[] bArr, int i, es4 es4Var) throws zzbk {
        int iJ = j(bArr, i, es4Var);
        int i2 = es4Var.a;
        if (i2 < 0) {
            throw zzbk.b();
        }
        if (i2 > bArr.length - iJ) {
            throw zzbk.a();
        }
        if (i2 == 0) {
            es4Var.c = zzw.zzeg;
            return iJ;
        }
        es4Var.c = zzw.zzc(bArr, iJ, i2);
        return iJ + i2;
    }
}
