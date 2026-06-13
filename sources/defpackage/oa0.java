package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.gms.internal.measurement.b;
import com.google.android.gms.internal.measurement.zziy;
import com.google.android.gms.internal.measurement.zzjz;
import com.google.android.gms.internal.measurement.zzkg;
import com.google.android.gms.internal.measurement.zzkh;
import com.google.android.gms.internal.measurement.zzkj;
import com.google.android.gms.internal.measurement.zzmj;
import com.google.android.gms.internal.places.zzbk;
import defpackage.jj1;
import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class oa0 implements ix2, uo2 {
    public static final oa0 a = new oa0();
    public static final di3 b = new di3("UNLOCK_FAIL");
    public static final di3 c;
    public static final di3 d;
    public static final up0 e;
    public static final up0 f;
    public static final di3 g;
    public static Thread h;

    static {
        di3 di3Var = new di3("LOCKED");
        c = di3Var;
        di3 di3Var2 = new di3("UNLOCKED");
        d = di3Var2;
        e = new up0(di3Var);
        f = new up0(di3Var2);
        g = new di3("NULL");
    }

    public static int A(int i, byte[] bArr, int i2, int i3, zzkg zzkgVar, am4 am4Var) {
        eo4 eo4Var = (eo4) zzkgVar;
        int iY = y(bArr, i2, am4Var);
        eo4Var.zzh(am4Var.a);
        while (iY < i3) {
            int iY2 = y(bArr, iY, am4Var);
            if (i != am4Var.a) {
                break;
            }
            iY = y(bArr, iY2, am4Var);
            eo4Var.zzh(am4Var.a);
        }
        return iY;
    }

    public static int B(byte[] bArr, int i, am4 am4Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            am4Var.b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        long j2 = (j & 127) | (((long) (b2 & 127)) << 7);
        int i4 = 7;
        while (b2 < 0) {
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            i4 += 7;
            j2 |= ((long) (b3 & 127)) << i4;
            b2 = b3;
            i3 = i5;
        }
        am4Var.b = j2;
        return i3;
    }

    public static long C(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    public static x52 b() {
        return new y52(false);
    }

    public static final void c(int i) {
        if (!(i >= 1)) {
            throw new IllegalArgumentException(ad0.d("Expected positive parallelism level, but got ", i).toString());
        }
    }

    public static final int e(int i, int i2) {
        if (i2 >= 0) {
            if (i < 0) {
                return 0;
            }
            return i > i2 ? i2 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i2 + " is less than minimum 0.");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int f(int r4, defpackage.p40 r5) {
        /*
            java.lang.String r0 = "range"
            defpackage.kb.f(r5, r0)
            boolean r0 = r5 instanceof defpackage.o40
            r1 = 46
            java.lang.String r2 = "Cannot coerce value to an empty range: "
            if (r0 == 0) goto L6a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            o40 r5 = (defpackage.o40) r5
            java.lang.String r0 = "<this>"
            defpackage.kb.f(r4, r0)
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L52
            r5.getStart()
            boolean r0 = r5.a()
            if (r0 == 0) goto L35
            r5.getStart()
            boolean r0 = r5.a()
            if (r0 != 0) goto L35
            java.lang.Comparable r4 = r5.getStart()
            goto L4b
        L35:
            r5.getEndInclusive()
            boolean r0 = r5.a()
            if (r0 == 0) goto L4b
            r5.getEndInclusive()
            boolean r0 = r5.a()
            if (r0 != 0) goto L4b
            java.lang.Comparable r4 = r5.getEndInclusive()
        L4b:
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            return r4
        L52:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            r0.append(r5)
            r0.append(r1)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        L6a:
            r0 = r5
            jj1 r0 = (defpackage.jj1) r0
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L99
            java.lang.Integer r5 = r0.getStart()
            int r5 = r5.intValue()
            if (r4 >= r5) goto L86
            java.lang.Integer r4 = r0.getStart()
            int r4 = r4.intValue()
            goto L98
        L86:
            java.lang.Integer r5 = r0.getEndInclusive()
            int r5 = r5.intValue()
            if (r4 <= r5) goto L98
            java.lang.Integer r4 = r0.getEndInclusive()
            int r4 = r4.intValue()
        L98:
            return r4
        L99:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            r0.append(r5)
            r0.append(r1)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oa0.f(int, p40):int");
    }

    public static final hj1 g(int i, int i2) {
        return new hj1(i, i2, -1);
    }

    public static final jj1 i(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new jj1(i, i2 - 1);
        }
        jj1.a aVar = jj1.d;
        return jj1.e;
    }

    public static int j(byte[] bArr, int i, am4 am4Var) throws zzkj {
        int iY = y(bArr, i, am4Var);
        int i2 = am4Var.a;
        if (i2 < 0) {
            throw zzkj.b();
        }
        if (i2 > bArr.length - iY) {
            throw zzkj.d();
        }
        if (i2 == 0) {
            am4Var.c = zziy.zzb;
            return iY;
        }
        am4Var.c = zziy.zzl(bArr, iY, i2);
        return iY + i2;
    }

    public static int k(byte[] bArr, int i) {
        return ((bArr[i + 3] & ExifInterface.MARKER) << 24) | (bArr[i] & ExifInterface.MARKER) | ((bArr[i + 1] & ExifInterface.MARKER) << 8) | ((bArr[i + 2] & ExifInterface.MARKER) << 16);
    }

    public static int m(sp4 sp4Var, byte[] bArr, int i, int i2, int i3, am4 am4Var) {
        kp4 kp4Var = (kp4) sp4Var;
        Object objJ = ((zzjz) kp4Var.e).j(4);
        int iU = kp4Var.u(objJ, bArr, i, i2, i3, am4Var);
        kp4Var.zzf(objJ);
        am4Var.c = objJ;
        return iU;
    }

    public static void n(byte b2, byte b3, byte b4, byte b5, char[] cArr, int i) throws zzbk {
        if (!w(b3)) {
            if ((((b3 + 112) + (b2 << 28)) >> 30) == 0 && !w(b4) && !w(b5)) {
                int i2 = ((b2 & 7) << 18) | ((b3 & 63) << 12) | ((b4 & 63) << 6) | (b5 & 63);
                cArr[i] = (char) ((i2 >>> 10) + 55232);
                cArr[i + 1] = (char) ((i2 & 1023) + 56320);
                return;
            }
        }
        throw zzbk.g();
    }

    public static void o(byte b2, byte b3, byte b4, char[] cArr, int i) throws zzbk {
        if (w(b3) || ((b2 == -32 && b3 < -96) || ((b2 == -19 && b3 >= -96) || w(b4)))) {
            throw zzbk.g();
        }
        cArr[i] = (char) (((b2 & 15) << 12) | ((b3 & 63) << 6) | (b4 & 63));
    }

    public static void p(byte b2, byte b3, char[] cArr, int i) throws zzbk {
        if (b2 < -62 || w(b3)) {
            throw zzbk.g();
        }
        cArr[i] = (char) (((b2 & 31) << 6) | (b3 & 63));
    }

    public static int q(sp4 sp4Var, byte[] bArr, int i, int i2, am4 am4Var) throws zzkj {
        int iZ = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZ = z(i3, bArr, iZ, am4Var);
            i3 = am4Var.a;
        }
        int i4 = iZ;
        if (i3 < 0 || i3 > i2 - i4) {
            throw zzkj.d();
        }
        Object objZze = sp4Var.zze();
        int i5 = i3 + i4;
        sp4Var.d(objZze, bArr, i4, i5, am4Var);
        sp4Var.zzf(objZze);
        am4Var.c = objZze;
        return i5;
    }

    public static int r(sp4 sp4Var, int i, byte[] bArr, int i2, int i3, zzkg zzkgVar, am4 am4Var) throws zzkj {
        int iQ = q(sp4Var, bArr, i2, i3, am4Var);
        zzkgVar.add(am4Var.c);
        while (iQ < i3) {
            int iY = y(bArr, iQ, am4Var);
            if (i != am4Var.a) {
                break;
            }
            iQ = q(sp4Var, bArr, iY, i3, am4Var);
            zzkgVar.add(am4Var.c);
        }
        return iQ;
    }

    public static boolean s(byte b2) {
        return b2 > -65;
    }

    public static int t(byte[] bArr, int i, zzkg zzkgVar, am4 am4Var) throws zzkj {
        eo4 eo4Var = (eo4) zzkgVar;
        int iY = y(bArr, i, am4Var);
        int i2 = am4Var.a + iY;
        while (iY < i2) {
            iY = y(bArr, iY, am4Var);
            eo4Var.zzh(am4Var.a);
        }
        if (iY == i2) {
            return iY;
        }
        throw zzkj.d();
    }

    public static int u(byte[] bArr, int i, am4 am4Var) throws zzkj {
        int iY = y(bArr, i, am4Var);
        int i2 = am4Var.a;
        if (i2 < 0) {
            throw zzkj.b();
        }
        if (i2 == 0) {
            am4Var.c = "";
            return iY;
        }
        am4Var.c = new String(bArr, iY, i2, zzkh.a);
        return iY + i2;
    }

    public static int v(byte[] bArr, int i, am4 am4Var) throws zzkj {
        int iY = y(bArr, i, am4Var);
        int i2 = am4Var.a;
        if (i2 < 0) {
            throw zzkj.b();
        }
        if (i2 == 0) {
            am4Var.c = "";
            return iY;
        }
        oa0 oa0Var = b.a;
        int length = bArr.length;
        if ((iY | i2 | ((length - iY) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(iY), Integer.valueOf(i2)));
        }
        int i3 = iY + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (iY < i3) {
            byte b2 = bArr[iY];
            if (!(b2 >= 0)) {
                break;
            }
            iY++;
            cArr[i4] = (char) b2;
            i4++;
        }
        while (iY < i3) {
            int i5 = iY + 1;
            byte b3 = bArr[iY];
            if (b3 >= 0) {
                int i6 = i4 + 1;
                cArr[i4] = (char) b3;
                iY = i5;
                while (true) {
                    i4 = i6;
                    if (iY >= i3) {
                        break;
                    }
                    byte b4 = bArr[iY];
                    if (!(b4 >= 0)) {
                        break;
                    }
                    iY++;
                    i6 = i4 + 1;
                    cArr[i4] = (char) b4;
                }
            } else if (b3 < -32) {
                if (i5 >= i3) {
                    throw zzkj.a();
                }
                int i7 = i5 + 1;
                int i8 = i4 + 1;
                byte b5 = bArr[i5];
                if (b3 < -62 || s(b5)) {
                    throw zzkj.a();
                }
                cArr[i4] = (char) (((b3 & 31) << 6) | (b5 & 63));
                iY = i7;
                i4 = i8;
            } else {
                if (b3 < -16) {
                    if (i5 >= i3 - 1) {
                        throw zzkj.a();
                    }
                    int i9 = i5 + 1;
                    int i10 = i9 + 1;
                    int i11 = i4 + 1;
                    byte b6 = bArr[i5];
                    byte b7 = bArr[i9];
                    if (!s(b6)) {
                        if (b3 == -32) {
                            if (b6 >= -96) {
                                b3 = -32;
                            }
                        }
                        if (b3 == -19) {
                            if (b6 < -96) {
                                b3 = -19;
                            }
                        }
                        if (!s(b7)) {
                            cArr[i4] = (char) (((b3 & 15) << 12) | ((b6 & 63) << 6) | (b7 & 63));
                            iY = i10;
                            i4 = i11;
                        }
                    }
                    throw zzkj.a();
                }
                if (i5 >= i3 - 2) {
                    throw zzkj.a();
                }
                int i12 = i5 + 1;
                int i13 = i12 + 1;
                int i14 = i13 + 1;
                byte b8 = bArr[i5];
                byte b9 = bArr[i12];
                byte b10 = bArr[i13];
                if (s(b8) || (((b8 + 112) + (b3 << 28)) >> 30) != 0 || s(b9) || s(b10)) {
                    throw zzkj.a();
                }
                int i15 = ((b3 & 7) << 18) | ((b8 & 63) << 12) | ((b9 & 63) << 6) | (b10 & 63);
                cArr[i4] = (char) ((i15 >>> 10) + 55232);
                cArr[i4 + 1] = (char) ((i15 & 1023) + 56320);
                i4 += 2;
                iY = i14;
            }
        }
        am4Var.c = new String(cArr, 0, i4);
        return i3;
    }

    public static boolean w(byte b2) {
        return b2 > -65;
    }

    public static int x(int i, byte[] bArr, int i2, int i3, zzmj zzmjVar, am4 am4Var) throws zzkj {
        if ((i >>> 3) == 0) {
            throw new zzkj("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iB = B(bArr, i2, am4Var);
            zzmjVar.b(i, Long.valueOf(am4Var.b));
            return iB;
        }
        if (i4 == 1) {
            zzmjVar.b(i, Long.valueOf(C(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iY = y(bArr, i2, am4Var);
            int i5 = am4Var.a;
            if (i5 < 0) {
                throw zzkj.b();
            }
            if (i5 > bArr.length - iY) {
                throw zzkj.d();
            }
            if (i5 == 0) {
                zzmjVar.b(i, zziy.zzb);
            } else {
                zzmjVar.b(i, zziy.zzl(bArr, iY, i5));
            }
            return iY + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzkj("Protocol message contained an invalid tag (zero).");
            }
            zzmjVar.b(i, Integer.valueOf(k(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzmj zzmjVarA = zzmj.a();
        int i7 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iY2 = y(bArr, i2, am4Var);
            int i8 = am4Var.a;
            if (i8 == i6) {
                i7 = i8;
                i2 = iY2;
                break;
            }
            i7 = i8;
            i2 = x(i8, bArr, iY2, i3, zzmjVarA, am4Var);
        }
        if (i2 > i3 || i7 != i6) {
            throw zzkj.c();
        }
        zzmjVar.b(i, zzmjVarA);
        return i2;
    }

    public static int y(byte[] bArr, int i, am4 am4Var) {
        int i2 = i + 1;
        byte b2 = bArr[i];
        if (b2 < 0) {
            return z(b2, bArr, i2, am4Var);
        }
        am4Var.a = b2;
        return i2;
    }

    public static int z(int i, byte[] bArr, int i2, am4 am4Var) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 >= 0) {
            am4Var.a = i3 | (b2 << 7);
            return i4;
        }
        int i5 = i3 | ((b2 & 127) << 7);
        int i6 = i4 + 1;
        byte b3 = bArr[i4];
        if (b3 >= 0) {
            am4Var.a = i5 | (b3 << 14);
            return i6;
        }
        int i7 = i5 | ((b3 & 127) << 14);
        int i8 = i6 + 1;
        byte b4 = bArr[i6];
        if (b4 >= 0) {
            am4Var.a = i7 | (b4 << 21);
            return i8;
        }
        int i9 = i7 | ((b4 & 127) << 21);
        int i10 = i8 + 1;
        byte b5 = bArr[i8];
        if (b5 >= 0) {
            am4Var.a = i9 | (b5 << 28);
            return i10;
        }
        int i11 = i9 | ((b5 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                am4Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    @Override // defpackage.ix2
    @Nullable
    public xw2 a(@NonNull xw2 xw2Var, @NonNull sc2 sc2Var) {
        return xw2Var;
    }

    public void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public void h(@NonNull u93 u93Var, float f2, float f3) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean l(byte[] bArr, int i, int i2) {
        int iA;
        while (i < i2 && bArr[i] >= 0) {
            i++;
        }
        if (i >= i2) {
            iA = 0;
        } else {
            while (i < i2) {
                int i3 = i + 1;
                iA = bArr[i];
                if (iA < 0) {
                    if (iA >= -32) {
                        if (iA >= -16) {
                            if (i3 < i2 - 2) {
                                int i4 = i3 + 1;
                                int i5 = bArr[i3];
                                if (i5 <= -65) {
                                    if ((((i5 + 112) + (iA << 28)) >> 30) == 0) {
                                        int i6 = i4 + 1;
                                        if (bArr[i4] <= -65) {
                                            i3 = i6 + 1;
                                            if (bArr[i6] > -65) {
                                            }
                                        }
                                    }
                                }
                                iA = -1;
                                break;
                            }
                            iA = b.a(bArr, i3, i2);
                            break;
                        }
                        if (i3 < i2 - 1) {
                            int i7 = i3 + 1;
                            char c2 = bArr[i3];
                            if (c2 <= -65 && ((iA != -32 || c2 >= -96) && (iA != -19 || c2 < -96))) {
                                i = i7 + 1;
                                if (bArr[i7] > -65) {
                                }
                            }
                            iA = -1;
                            break;
                        }
                        iA = b.a(bArr, i3, i2);
                        break;
                    }
                    if (i3 < i2) {
                        if (iA >= -62) {
                            i = i3 + 1;
                            if (bArr[i3] > -65) {
                            }
                        }
                        iA = -1;
                        break;
                    }
                    break;
                }
                i = i3;
            }
            iA = 0;
        }
        return iA == 0;
    }
}
