package defpackage;

import com.google.android.gms.internal.places.e;
import com.google.android.gms.internal.places.i;
import com.google.android.gms.internal.places.zzai;
import com.google.android.gms.internal.places.zzaj;
import com.google.android.gms.internal.places.zzaw;
import com.google.android.gms.internal.places.zzax;
import com.google.android.gms.internal.places.zzbc;
import com.google.android.gms.internal.places.zzbd;
import com.google.android.gms.internal.places.zzbf;
import com.google.android.gms.internal.places.zzbh;
import com.google.android.gms.internal.places.zzbk;
import com.google.android.gms.internal.places.zzck;
import com.google.android.gms.internal.places.zzdr;
import com.google.android.gms.internal.places.zzw;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class ia4<T> implements sb4<T> {
    public static final int[] p = new int[0];
    public static final Unsafe q = zd4.k();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final zzck e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final na4 k;
    public final w84 l;
    public final md4<?, ?> m;
    public final k64<?> n;
    public final u94 o;

    public ia4(int[] iArr, Object[] objArr, int i, int i2, zzck zzckVar, boolean z, int[] iArr2, int i3, int i4, na4 na4Var, w84 w84Var, md4 md4Var, k64 k64Var, u94 u94Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        boolean z2 = zzckVar instanceof zzbc;
        this.g = z;
        this.f = k64Var != null && k64Var.g(zzckVar);
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.k = na4Var;
        this.l = w84Var;
        this.m = md4Var;
        this.n = k64Var;
        this.e = zzckVar;
        this.o = u94Var;
    }

    public static List<?> F(Object obj, long j) {
        return (List) zd4.v(obj, j);
    }

    public static <T> double G(T t, long j) {
        return ((Double) zd4.v(t, j)).doubleValue();
    }

    public static <T> float H(T t, long j) {
        return ((Float) zd4.v(t, j)).floatValue();
    }

    public static <T> int I(T t, long j) {
        return ((Integer) zd4.v(t, j)).intValue();
    }

    public static <T> long J(T t, long j) {
        return ((Long) zd4.v(t, j)).longValue();
    }

    public static <T> boolean K(T t, long j) {
        return ((Boolean) zd4.v(t, j)).booleanValue();
    }

    public static zzdr L(Object obj) {
        zzbc zzbcVar = (zzbc) obj;
        zzdr zzdrVar = zzbcVar.zzih;
        if (zzdrVar != zzdr.zzdh()) {
            return zzdrVar;
        }
        zzdr zzdrVar2 = new zzdr();
        zzbcVar.zzih = zzdrVar2;
        return zzdrVar2;
    }

    public static Field s(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            throw new RuntimeException(h0.a(p0.c(ze.b(string, name.length() + ze.b(str, 40)), "Field ", str, " for ", name), " not found. Known fields are ", string));
        }
    }

    public static ia4 t(da4 da4Var, na4 na4Var, w84 w84Var, md4 md4Var, k64 k64Var, u94 u94Var) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        char cCharAt2;
        int i9;
        char cCharAt3;
        int i10;
        char cCharAt4;
        int i11;
        char cCharAt5;
        int i12;
        char cCharAt6;
        int i13;
        char cCharAt7;
        int i14;
        char cCharAt8;
        int i15;
        int i16;
        boolean z;
        int i17;
        int i18;
        int[] iArr2;
        cb4 cb4Var;
        String str;
        int iObjectFieldOffset;
        int i19;
        int iObjectFieldOffset2;
        int i20;
        int iObjectFieldOffset3;
        Field fieldS;
        char cCharAt9;
        int i21;
        int i22;
        Field fieldS2;
        Field fieldS3;
        int i23;
        char cCharAt10;
        int i24;
        char cCharAt11;
        int i25;
        char cCharAt12;
        int i26;
        char cCharAt13;
        char cCharAt14;
        if (!(da4Var instanceof cb4)) {
            throw new NoSuchMethodError();
        }
        cb4 cb4Var2 = (cb4) da4Var;
        int i27 = 0;
        boolean z2 = ((cb4Var2.d & 1) == 1 ? zzbc.zze.zzit : zzbc.zze.zziu) == zzbc.zze.zziu;
        String str2 = cb4Var2.b;
        int length = str2.length();
        int iCharAt3 = str2.charAt(0);
        if (iCharAt3 >= 55296) {
            int i28 = iCharAt3 & 8191;
            int i29 = 1;
            int i30 = 13;
            while (true) {
                i = i29 + 1;
                cCharAt14 = str2.charAt(i29);
                if (cCharAt14 < 55296) {
                    break;
                }
                i28 |= (cCharAt14 & 8191) << i30;
                i30 += 13;
                i29 = i;
            }
            iCharAt3 = i28 | (cCharAt14 << i30);
        } else {
            i = 1;
        }
        int i31 = i + 1;
        int iCharAt4 = str2.charAt(i);
        if (iCharAt4 >= 55296) {
            int i32 = iCharAt4 & 8191;
            int i33 = 13;
            while (true) {
                i26 = i31 + 1;
                cCharAt13 = str2.charAt(i31);
                if (cCharAt13 < 55296) {
                    break;
                }
                i32 |= (cCharAt13 & 8191) << i33;
                i33 += 13;
                i31 = i26;
            }
            iCharAt4 = i32 | (cCharAt13 << i33);
            i31 = i26;
        }
        if (iCharAt4 == 0) {
            iArr = p;
            i5 = 0;
            i4 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i6 = 0;
            i3 = 0;
        } else {
            int i34 = i31 + 1;
            int iCharAt5 = str2.charAt(i31);
            if (iCharAt5 >= 55296) {
                int i35 = iCharAt5 & 8191;
                int i36 = 13;
                while (true) {
                    i14 = i34 + 1;
                    cCharAt8 = str2.charAt(i34);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i35 |= (cCharAt8 & 8191) << i36;
                    i36 += 13;
                    i34 = i14;
                }
                iCharAt5 = i35 | (cCharAt8 << i36);
                i34 = i14;
            }
            int i37 = i34 + 1;
            int iCharAt6 = str2.charAt(i34);
            if (iCharAt6 >= 55296) {
                int i38 = iCharAt6 & 8191;
                int i39 = 13;
                while (true) {
                    i13 = i37 + 1;
                    cCharAt7 = str2.charAt(i37);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt7 & 8191) << i39;
                    i39 += 13;
                    i37 = i13;
                }
                iCharAt6 = i38 | (cCharAt7 << i39);
                i37 = i13;
            }
            int i40 = i37 + 1;
            iCharAt = str2.charAt(i37);
            if (iCharAt >= 55296) {
                int i41 = iCharAt & 8191;
                int i42 = 13;
                while (true) {
                    i12 = i40 + 1;
                    cCharAt6 = str2.charAt(i40);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt6 & 8191) << i42;
                    i42 += 13;
                    i40 = i12;
                }
                iCharAt = i41 | (cCharAt6 << i42);
                i40 = i12;
            }
            int i43 = i40 + 1;
            int iCharAt7 = str2.charAt(i40);
            if (iCharAt7 >= 55296) {
                int i44 = iCharAt7 & 8191;
                int i45 = 13;
                while (true) {
                    i11 = i43 + 1;
                    cCharAt5 = str2.charAt(i43);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt5 & 8191) << i45;
                    i45 += 13;
                    i43 = i11;
                }
                iCharAt7 = i44 | (cCharAt5 << i45);
                i43 = i11;
            }
            int i46 = i43 + 1;
            iCharAt2 = str2.charAt(i43);
            if (iCharAt2 >= 55296) {
                int i47 = iCharAt2 & 8191;
                int i48 = 13;
                while (true) {
                    i10 = i46 + 1;
                    cCharAt4 = str2.charAt(i46);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt4 & 8191) << i48;
                    i48 += 13;
                    i46 = i10;
                }
                iCharAt2 = i47 | (cCharAt4 << i48);
                i46 = i10;
            }
            int i49 = i46 + 1;
            int iCharAt8 = str2.charAt(i46);
            if (iCharAt8 >= 55296) {
                int i50 = iCharAt8 & 8191;
                int i51 = 13;
                while (true) {
                    i9 = i49 + 1;
                    cCharAt3 = str2.charAt(i49);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt3 & 8191) << i51;
                    i51 += 13;
                    i49 = i9;
                }
                iCharAt8 = i50 | (cCharAt3 << i51);
                i49 = i9;
            }
            int i52 = i49 + 1;
            int iCharAt9 = str2.charAt(i49);
            if (iCharAt9 >= 55296) {
                int i53 = iCharAt9 & 8191;
                int i54 = i52;
                int i55 = 13;
                while (true) {
                    i8 = i54 + 1;
                    cCharAt2 = str2.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i54 = i8;
                }
                iCharAt9 = i53 | (cCharAt2 << i55);
                i2 = i8;
            } else {
                i2 = i52;
            }
            int i56 = i2 + 1;
            int iCharAt10 = str2.charAt(i2);
            if (iCharAt10 >= 55296) {
                int i57 = iCharAt10 & 8191;
                int i58 = i56;
                int i59 = 13;
                while (true) {
                    i7 = i58 + 1;
                    cCharAt = str2.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i58 = i7;
                }
                iCharAt10 = i57 | (cCharAt << i59);
                i56 = i7;
            }
            int[] iArr3 = new int[iCharAt10 + iCharAt8 + iCharAt9];
            i3 = (iCharAt5 << 1) + iCharAt6;
            i4 = iCharAt7;
            iArr = iArr3;
            i5 = iCharAt8;
            i6 = iCharAt10;
            i27 = iCharAt5;
            i31 = i56;
        }
        Unsafe unsafe = q;
        Object[] objArr = cb4Var2.c;
        int i60 = i31;
        Class<?> cls = cb4Var2.a.getClass();
        int i61 = i3;
        int[] iArr4 = new int[iCharAt2 * 3];
        Object[] objArr2 = new Object[iCharAt2 << 1];
        int i62 = i6 + i5;
        int i63 = i6;
        int i64 = i60;
        int i65 = i62;
        int i66 = 0;
        int i67 = 0;
        while (i64 < length) {
            int i68 = i64 + 1;
            int iCharAt11 = str2.charAt(i64);
            int i69 = length;
            if (iCharAt11 >= 55296) {
                int i70 = iCharAt11 & 8191;
                int i71 = i68;
                int i72 = 13;
                while (true) {
                    i25 = i71 + 1;
                    cCharAt12 = str2.charAt(i71);
                    i15 = i6;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i70 |= (cCharAt12 & 8191) << i72;
                    i72 += 13;
                    i71 = i25;
                    i6 = i15;
                }
                iCharAt11 = i70 | (cCharAt12 << i72);
                i16 = i25;
            } else {
                i15 = i6;
                i16 = i68;
            }
            int i73 = i16 + 1;
            int iCharAt12 = str2.charAt(i16);
            if (iCharAt12 >= 55296) {
                int i74 = iCharAt12 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i24 = i75 + 1;
                    cCharAt11 = str2.charAt(i75);
                    z = z2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i74 |= (cCharAt11 & 8191) << i76;
                    i76 += 13;
                    i75 = i24;
                    z2 = z;
                }
                iCharAt12 = i74 | (cCharAt11 << i76);
                i17 = i24;
            } else {
                z = z2;
                i17 = i73;
            }
            int i77 = iCharAt12 & 255;
            int i78 = i4;
            if ((iCharAt12 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            if (i77 >= 51) {
                int i79 = i17 + 1;
                int iCharAt13 = str2.charAt(i17);
                char c = 55296;
                if (iCharAt13 >= 55296) {
                    int i80 = 13;
                    int i81 = iCharAt13 & 8191;
                    int i82 = i79;
                    while (true) {
                        i23 = i82 + 1;
                        cCharAt10 = str2.charAt(i82);
                        if (cCharAt10 < c) {
                            break;
                        }
                        i81 |= (cCharAt10 & 8191) << i80;
                        i80 += 13;
                        i82 = i23;
                        c = 55296;
                    }
                    iCharAt13 = i81 | (cCharAt10 << i80);
                    i22 = i23;
                } else {
                    i22 = i79;
                }
                int i83 = i22;
                int i84 = i77 - 51;
                i18 = iCharAt;
                if (i84 == 9 || i84 == 17) {
                    objArr2[((i67 / 3) << 1) + 1] = objArr[i61];
                    i61++;
                } else if (i84 == 12 && (iCharAt3 & 1) == 1) {
                    objArr2[((i67 / 3) << 1) + 1] = objArr[i61];
                    i61++;
                }
                int i85 = iCharAt13 << 1;
                Object obj = objArr[i85];
                if (obj instanceof Field) {
                    fieldS2 = (Field) obj;
                } else {
                    fieldS2 = s(cls, (String) obj);
                    objArr[i85] = fieldS2;
                }
                iArr2 = iArr4;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldS2);
                int i86 = i85 + 1;
                Object obj2 = objArr[i86];
                if (obj2 instanceof Field) {
                    fieldS3 = (Field) obj2;
                } else {
                    fieldS3 = s(cls, (String) obj2);
                    objArr[i86] = fieldS3;
                }
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldS3);
                str = str2;
                i19 = i83;
                i20 = 0;
                cb4Var = cb4Var2;
            } else {
                i18 = iCharAt;
                iArr2 = iArr4;
                int i87 = i61 + 1;
                Field fieldS4 = s(cls, (String) objArr[i61]);
                if (i77 == 9 || i77 == 17) {
                    cb4Var = cb4Var2;
                    objArr2[((i67 / 3) << 1) + 1] = fieldS4.getType();
                } else {
                    if (i77 == 27 || i77 == 49) {
                        cb4Var = cb4Var2;
                        i21 = i87 + 1;
                        objArr2[((i67 / 3) << 1) + 1] = objArr[i87];
                    } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                        cb4Var = cb4Var2;
                        if ((iCharAt3 & 1) == 1) {
                            i21 = i87 + 1;
                            objArr2[((i67 / 3) << 1) + 1] = objArr[i87];
                        }
                    } else if (i77 == 50) {
                        int i88 = i63 + 1;
                        iArr[i63] = i67;
                        int i89 = (i67 / 3) << 1;
                        int i90 = i87 + 1;
                        objArr2[i89] = objArr[i87];
                        if ((iCharAt12 & 2048) != 0) {
                            i87 = i90 + 1;
                            objArr2[i89 + 1] = objArr[i90];
                        } else {
                            i87 = i90;
                        }
                        cb4Var = cb4Var2;
                        i63 = i88;
                    } else {
                        cb4Var = cb4Var2;
                    }
                    i87 = i21;
                }
                str = str2;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldS4);
                if ((iCharAt3 & 1) != 1 || i77 > 17) {
                    i19 = i17;
                    iObjectFieldOffset2 = 0;
                    i20 = 0;
                } else {
                    int i91 = i17 + 1;
                    int iCharAt14 = str.charAt(i17);
                    if (iCharAt14 >= 55296) {
                        int i92 = iCharAt14 & 8191;
                        int i93 = 13;
                        while (true) {
                            i19 = i91 + 1;
                            cCharAt9 = str.charAt(i91);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i92 |= (cCharAt9 & 8191) << i93;
                            i93 += 13;
                            i91 = i19;
                        }
                        iCharAt14 = i92 | (cCharAt9 << i93);
                    } else {
                        i19 = i91;
                    }
                    int i94 = (iCharAt14 / 32) + (i27 << 1);
                    Object obj3 = objArr[i94];
                    if (obj3 instanceof Field) {
                        fieldS = (Field) obj3;
                    } else {
                        fieldS = s(cls, (String) obj3);
                        objArr[i94] = fieldS;
                    }
                    str = str;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldS);
                    i20 = iCharAt14 % 32;
                }
                if (i77 >= 18 && i77 <= 49) {
                    iArr[i65] = iObjectFieldOffset;
                    i65++;
                }
                i61 = i87;
                iObjectFieldOffset3 = iObjectFieldOffset2;
            }
            int i95 = i67 + 1;
            iArr2[i67] = iCharAt11;
            int i96 = i95 + 1;
            iArr2[i95] = ((iCharAt12 & 256) != 0 ? 268435456 : 0) | ((iCharAt12 & 512) != 0 ? 536870912 : 0) | (i77 << 20) | iObjectFieldOffset;
            i67 = i96 + 1;
            iArr2[i96] = (i20 << 20) | iObjectFieldOffset3;
            str2 = str;
            i4 = i78;
            length = i69;
            cb4Var2 = cb4Var;
            i6 = i15;
            z2 = z;
            i64 = i19;
            iCharAt = i18;
            iArr4 = iArr2;
        }
        return new ia4(iArr4, objArr2, iCharAt, i4, cb4Var2.a, z2, iArr, i6, i62, na4Var, w84Var, md4Var, k64Var, u94Var);
    }

    public static void u(int i, Object obj, lf4 lf4Var) {
        if (obj instanceof String) {
            ((w54) lf4Var).a.zzb(i, (String) obj);
        } else {
            ((w54) lf4Var).d(i, (zzw) obj);
        }
    }

    public static <UT, UB> void w(md4<UT, UB> md4Var, T t, lf4 lf4Var) {
        md4Var.b(md4Var.i(t), lf4Var);
    }

    public final void A(T t, int i) {
        if (this.g) {
            return;
        }
        int iN = n(i);
        long j = iN & 1048575;
        zd4.e(t, j, zd4.p(t, j) | (1 << (iN >>> 20)));
    }

    public final void B(T t, int i, int i2) {
        zd4.e(t, n(i2) & 1048575, i);
    }

    public final void C(T t, T t2, int i) {
        int iM = m(i);
        int i2 = this.a[i];
        long j = iM & 1048575;
        if (z(t2, i2, i)) {
            Object objV = zd4.v(t, j);
            Object objV2 = zd4.v(t2, j);
            if (objV != null && objV2 != null) {
                zd4.g(t, j, zzbd.a(objV, objV2));
                B(t, i2, i);
            } else if (objV2 != null) {
                zd4.g(t, j, objV2);
                B(t, i2, i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(T r19, defpackage.lf4 r20) {
        /*
            Method dump skipped, instruction units count: 1448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia4.D(java.lang.Object, lf4):void");
    }

    public final boolean E(T t, T t2, int i) {
        return y(t, i) == y(t2, i);
    }

    public final int M(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c1  */
    @Override // defpackage.sb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(T r10, T r11) {
        /*
            Method dump skipped, instruction units count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia4.a(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // defpackage.sb4
    public final T b() {
        return (T) this.k.a(this.e);
    }

    @Override // defpackage.sb4
    public final int c(T t) {
        int i;
        int iZzl;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iM = m(i3);
            int i4 = this.a[i3];
            long j = 1048575 & iM;
            int iHashCode = 37;
            switch ((iM & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iZzl = zzbd.zzl(Double.doubleToLongBits(zd4.u(t, j)));
                    i2 = iZzl + i;
                    break;
                case 1:
                    i = i2 * 53;
                    iZzl = Float.floatToIntBits(zd4.t(t, j));
                    i2 = iZzl + i;
                    break;
                case 2:
                    i = i2 * 53;
                    iZzl = zzbd.zzl(zd4.r(t, j));
                    i2 = iZzl + i;
                    break;
                case 3:
                    i = i2 * 53;
                    iZzl = zzbd.zzl(zd4.r(t, j));
                    i2 = iZzl + i;
                    break;
                case 4:
                    i = i2 * 53;
                    iZzl = zd4.p(t, j);
                    i2 = iZzl + i;
                    break;
                case 5:
                    i = i2 * 53;
                    iZzl = zzbd.zzl(zd4.r(t, j));
                    i2 = iZzl + i;
                    break;
                case 6:
                    i = i2 * 53;
                    iZzl = zd4.p(t, j);
                    i2 = iZzl + i;
                    break;
                case 7:
                    i = i2 * 53;
                    iZzl = zzbd.zze(zd4.s(t, j));
                    i2 = iZzl + i;
                    break;
                case 8:
                    i = i2 * 53;
                    iZzl = ((String) zd4.v(t, j)).hashCode();
                    i2 = iZzl + i;
                    break;
                case 9:
                    Object objV = zd4.v(t, j);
                    if (objV != null) {
                        iHashCode = objV.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iZzl = zd4.v(t, j).hashCode();
                    i2 = iZzl + i;
                    break;
                case 11:
                    i = i2 * 53;
                    iZzl = zd4.p(t, j);
                    i2 = iZzl + i;
                    break;
                case 12:
                    i = i2 * 53;
                    iZzl = zd4.p(t, j);
                    i2 = iZzl + i;
                    break;
                case 13:
                    i = i2 * 53;
                    iZzl = zd4.p(t, j);
                    i2 = iZzl + i;
                    break;
                case 14:
                    i = i2 * 53;
                    iZzl = zzbd.zzl(zd4.r(t, j));
                    i2 = iZzl + i;
                    break;
                case 15:
                    i = i2 * 53;
                    iZzl = zd4.p(t, j);
                    i2 = iZzl + i;
                    break;
                case 16:
                    i = i2 * 53;
                    iZzl = zzbd.zzl(zd4.r(t, j));
                    i2 = iZzl + i;
                    break;
                case 17:
                    Object objV2 = zd4.v(t, j);
                    if (objV2 != null) {
                        iHashCode = objV2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iZzl = zd4.v(t, j).hashCode();
                    i2 = iZzl + i;
                    break;
                case 50:
                    i = i2 * 53;
                    iZzl = zd4.v(t, j).hashCode();
                    i2 = iZzl + i;
                    break;
                case 51:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = zzbd.zzl(Double.doubleToLongBits(G(t, j)));
                        i2 = iZzl + i;
                    }
                    break;
                case 52:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = Float.floatToIntBits(H(t, j));
                        i2 = iZzl + i;
                    }
                    break;
                case 53:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = zzbd.zzl(J(t, j));
                        i2 = iZzl + i;
                    }
                    break;
                case 54:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = zzbd.zzl(J(t, j));
                        i2 = iZzl + i;
                    }
                    break;
                case 55:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = I(t, j);
                        i2 = iZzl + i;
                    }
                    break;
                case 56:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = zzbd.zzl(J(t, j));
                        i2 = iZzl + i;
                    }
                    break;
                case 57:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = I(t, j);
                        i2 = iZzl + i;
                    }
                    break;
                case 58:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = zzbd.zze(K(t, j));
                        i2 = iZzl + i;
                    }
                    break;
                case 59:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = ((String) zd4.v(t, j)).hashCode();
                        i2 = iZzl + i;
                    }
                    break;
                case 60:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = zd4.v(t, j).hashCode();
                        i2 = iZzl + i;
                    }
                    break;
                case 61:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = zd4.v(t, j).hashCode();
                        i2 = iZzl + i;
                    }
                    break;
                case 62:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = I(t, j);
                        i2 = iZzl + i;
                    }
                    break;
                case 63:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = I(t, j);
                        i2 = iZzl + i;
                    }
                    break;
                case 64:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = I(t, j);
                        i2 = iZzl + i;
                    }
                    break;
                case 65:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = zzbd.zzl(J(t, j));
                        i2 = iZzl + i;
                    }
                    break;
                case 66:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = I(t, j);
                        i2 = iZzl + i;
                    }
                    break;
                case 67:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = zzbd.zzl(J(t, j));
                        i2 = iZzl + i;
                    }
                    break;
                case 68:
                    if (z(t, i4, i3)) {
                        i = i2 * 53;
                        iZzl = zd4.v(t, j).hashCode();
                        i2 = iZzl + i;
                    }
                    break;
            }
        }
        int iHashCode2 = this.m.i(t).hashCode() + (i2 * 53);
        return this.f ? (iHashCode2 * 53) + this.n.c(t).hashCode() : iHashCode2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.sb4
    public final int d(T t) {
        int i;
        int iZze;
        int iZzd;
        int iZzd2;
        int iK;
        int size;
        int iQ;
        int iZzr;
        int iF;
        int iZzr2;
        int iZzt;
        int iZzc;
        int size2;
        int iQ2;
        int iZzr3;
        int iF2;
        int iZzr4;
        int iZzt2;
        int i2 = 267386880;
        int i3 = 1048575;
        int i4 = 1;
        if (!this.g) {
            Unsafe unsafe = q;
            int i5 = -1;
            int i6 = 0;
            int iZzc2 = 0;
            int i7 = 0;
            while (i6 < this.a.length) {
                int iM = m(i6);
                int[] iArr = this.a;
                int i8 = iArr[i6];
                int i9 = (iM & 267386880) >>> 20;
                if (i9 <= 17) {
                    int i10 = iArr[i6 + 2];
                    int i11 = i10 & i3;
                    int i12 = i4 << (i10 >>> 20);
                    if (i11 != i5) {
                        i7 = unsafe.getInt(t, i11);
                        i5 = i11;
                    }
                    i = i12;
                } else {
                    i = 0;
                }
                long j = iM & i3;
                switch (i9) {
                    case 0:
                        if ((i & i7) != 0) {
                            iZzc2 += zzaj.zzc(i8, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                        }
                        break;
                    case 1:
                        if ((i & i7) != 0) {
                            iZzc2 += zzaj.zzc(i8, 0.0f);
                        }
                        break;
                    case 2:
                        if ((i & i7) != 0) {
                            iZze = zzaj.zze(i8, unsafe.getLong(t, j));
                            iZzc2 += iZze;
                        }
                        break;
                    case 3:
                        if ((i & i7) != 0) {
                            iZze = zzaj.zzf(i8, unsafe.getLong(t, j));
                            iZzc2 += iZze;
                        }
                        break;
                    case 4:
                        if ((i & i7) != 0) {
                            iZze = zzaj.zzh(i8, unsafe.getInt(t, j));
                            iZzc2 += iZze;
                        }
                        break;
                    case 5:
                        if ((i & i7) != 0) {
                            iZze = zzaj.zzh(i8, 0L);
                            iZzc2 += iZze;
                        }
                        break;
                    case 6:
                        if ((i7 & i) != 0) {
                            iZze = zzaj.zzk(i8, 0);
                            iZzc2 += iZze;
                        }
                        break;
                    case 7:
                        if ((i7 & i) != 0) {
                            iZzd = zzaj.zzd(i8, true);
                            iZzc2 += iZzd;
                        }
                        break;
                    case 8:
                        if ((i7 & i) != 0) {
                            Object object = unsafe.getObject(t, j);
                            iZzd2 = object instanceof zzw ? zzaj.zzd(i8, (zzw) object) : zzaj.zzc(i8, (String) object);
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 9:
                        if ((i7 & i) != 0) {
                            iZzd2 = zb4.h(i8, unsafe.getObject(t, j), j(i6));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 10:
                        if ((i7 & i) != 0) {
                            iZzd2 = zzaj.zzd(i8, (zzw) unsafe.getObject(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 11:
                        if ((i7 & i) != 0) {
                            iZzd2 = zzaj.zzi(i8, unsafe.getInt(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 12:
                        if ((i7 & i) != 0) {
                            iZzd2 = zzaj.zzm(i8, unsafe.getInt(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 13:
                        if ((i7 & i) != 0) {
                            iZzd = zzaj.zzl(i8, 0);
                            iZzc2 += iZzd;
                        }
                        break;
                    case 14:
                        if ((i7 & i) != 0) {
                            iZzd2 = zzaj.zzi(i8, 0L);
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 15:
                        if ((i7 & i) != 0) {
                            iZzd2 = zzaj.zzj(i8, unsafe.getInt(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 16:
                        if ((i7 & i) != 0) {
                            iZzd2 = zzaj.zzg(i8, unsafe.getLong(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 17:
                        if ((i7 & i) != 0) {
                            iZzd2 = zzaj.c(i8, (zzck) unsafe.getObject(t, j), j(i6));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 18:
                        iZzd2 = zb4.L(i8, (List) unsafe.getObject(t, j));
                        iZzc2 += iZzd2;
                        break;
                    case 19:
                        iK = zb4.K(i8, (List) unsafe.getObject(t, j));
                        iZzc2 += iK;
                        break;
                    case 20:
                        iK = zb4.J(i8, (List) unsafe.getObject(t, j));
                        iZzc2 += iK;
                        break;
                    case 21:
                        List list = (List) unsafe.getObject(t, j);
                        Class<?> cls = zb4.a;
                        size = list.size();
                        if (size != 0) {
                            iQ = zb4.q(list);
                            iZzr = zzaj.zzr(i8);
                            iZzd2 = iQ + (iZzr * size);
                            iZzc2 += iZzd2;
                        }
                        iZzc2 += iZzd2;
                        break;
                    case 22:
                        List list2 = (List) unsafe.getObject(t, j);
                        Class<?> cls2 = zb4.a;
                        size = list2.size();
                        if (size != 0) {
                            iQ = zb4.x(list2);
                            iZzr = zzaj.zzr(i8);
                            iZzd2 = iQ + (iZzr * size);
                            iZzc2 += iZzd2;
                        }
                        iZzc2 += iZzd2;
                        break;
                    case 23:
                        iZzd2 = zb4.L(i8, (List) unsafe.getObject(t, j));
                        iZzc2 += iZzd2;
                        break;
                    case 24:
                        iK = zb4.K(i8, (List) unsafe.getObject(t, j));
                        iZzc2 += iK;
                        break;
                    case 25:
                        List list3 = (List) unsafe.getObject(t, j);
                        Class<?> cls3 = zb4.a;
                        int size3 = list3.size();
                        iZzd2 = size3 == 0 ? 0 : size3 * zzaj.zzd(i8, true);
                        iZzc2 += iZzd2;
                        break;
                    case 26:
                        iZzd2 = zb4.i(i8, (List) unsafe.getObject(t, j));
                        iZzc2 += iZzd2;
                        break;
                    case 27:
                        iZzd2 = zb4.j(i8, (List) unsafe.getObject(t, j), j(i6));
                        iZzc2 += iZzd2;
                        break;
                    case 28:
                        iZzd2 = zb4.l(i8, (List) unsafe.getObject(t, j));
                        iZzc2 += iZzd2;
                        break;
                    case 29:
                        List list4 = (List) unsafe.getObject(t, j);
                        Class<?> cls4 = zb4.a;
                        size = list4.size();
                        if (size != 0) {
                            iQ = zb4.z(list4);
                            iZzr = zzaj.zzr(i8);
                            iZzd2 = iQ + (iZzr * size);
                            iZzc2 += iZzd2;
                        }
                        iZzc2 += iZzd2;
                        break;
                    case 30:
                        List list5 = (List) unsafe.getObject(t, j);
                        Class<?> cls5 = zb4.a;
                        size = list5.size();
                        if (size != 0) {
                            iQ = zb4.v(list5);
                            iZzr = zzaj.zzr(i8);
                            iZzd2 = iQ + (iZzr * size);
                            iZzc2 += iZzd2;
                        }
                        iZzc2 += iZzd2;
                        break;
                    case 31:
                        iZzd2 = zb4.K(i8, (List) unsafe.getObject(t, j));
                        iZzc2 += iZzd2;
                        break;
                    case 32:
                        iK = zb4.L(i8, (List) unsafe.getObject(t, j));
                        iZzc2 += iK;
                        break;
                    case 33:
                        List list6 = (List) unsafe.getObject(t, j);
                        Class<?> cls6 = zb4.a;
                        size = list6.size();
                        if (size != 0) {
                            iQ = zb4.B(list6);
                            iZzr = zzaj.zzr(i8);
                            iZzd2 = iQ + (iZzr * size);
                            iZzc2 += iZzd2;
                        }
                        iZzc2 += iZzd2;
                        break;
                    case 34:
                        List list7 = (List) unsafe.getObject(t, j);
                        Class<?> cls7 = zb4.a;
                        size = list7.size();
                        if (size != 0) {
                            iQ = zb4.t(list7);
                            iZzr = zzaj.zzr(i8);
                            iZzd2 = iQ + (iZzr * size);
                            iZzc2 += iZzd2;
                        }
                        iZzc2 += iZzd2;
                        break;
                    case 35:
                        iF = zb4.F((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 36:
                        iF = zb4.D((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 37:
                        iF = zb4.n((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 38:
                        iF = zb4.q((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 39:
                        iF = zb4.x((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 40:
                        iF = zb4.F((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 41:
                        iF = zb4.D((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 42:
                        List list8 = (List) unsafe.getObject(t, j);
                        Class<?> cls8 = zb4.a;
                        iF = list8.size();
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 43:
                        iF = zb4.z((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 44:
                        iF = zb4.v((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 45:
                        iF = zb4.D((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 46:
                        iF = zb4.F((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 47:
                        iF = zb4.B((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 48:
                        iF = zb4.t((List) unsafe.getObject(t, j));
                        if (iF > 0) {
                            iZzr2 = zzaj.zzr(i8);
                            iZzt = zzaj.zzt(iF);
                            iZzc2 += iZzt + iZzr2 + iF;
                        }
                        break;
                    case 49:
                        iZzd2 = zb4.m(i8, (List) unsafe.getObject(t, j), j(i6));
                        iZzc2 += iZzd2;
                        break;
                    case 50:
                        u94 u94Var = this.o;
                        Object object2 = unsafe.getObject(t, j);
                        k(i6);
                        u94Var.e(object2);
                        iZzc2 += iZzd2;
                        break;
                    case 51:
                        if (z(t, i8, i6)) {
                            iZzd2 = zzaj.zzc(i8, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 52:
                        if (z(t, i8, i6)) {
                            iZzd = zzaj.zzc(i8, 0.0f);
                            iZzc2 += iZzd;
                        }
                        break;
                    case 53:
                        if (z(t, i8, i6)) {
                            iZzd2 = zzaj.zze(i8, J(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 54:
                        if (z(t, i8, i6)) {
                            iZzd2 = zzaj.zzf(i8, J(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 55:
                        if (z(t, i8, i6)) {
                            iZzd2 = zzaj.zzh(i8, I(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 56:
                        if (z(t, i8, i6)) {
                            iZzd2 = zzaj.zzh(i8, 0L);
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 57:
                        if (z(t, i8, i6)) {
                            iZzd = zzaj.zzk(i8, 0);
                            iZzc2 += iZzd;
                        }
                        break;
                    case 58:
                        if (z(t, i8, i6)) {
                            iZzd = zzaj.zzd(i8, true);
                            iZzc2 += iZzd;
                        }
                        break;
                    case 59:
                        if (z(t, i8, i6)) {
                            Object object3 = unsafe.getObject(t, j);
                            iZzd2 = object3 instanceof zzw ? zzaj.zzd(i8, (zzw) object3) : zzaj.zzc(i8, (String) object3);
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 60:
                        if (z(t, i8, i6)) {
                            iZzd2 = zb4.h(i8, unsafe.getObject(t, j), j(i6));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 61:
                        if (z(t, i8, i6)) {
                            iZzd2 = zzaj.zzd(i8, (zzw) unsafe.getObject(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 62:
                        if (z(t, i8, i6)) {
                            iZzd2 = zzaj.zzi(i8, I(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 63:
                        if (z(t, i8, i6)) {
                            iZzd2 = zzaj.zzm(i8, I(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 64:
                        if (z(t, i8, i6)) {
                            iZzd = zzaj.zzl(i8, 0);
                            iZzc2 += iZzd;
                        }
                        break;
                    case 65:
                        if (z(t, i8, i6)) {
                            iZzd2 = zzaj.zzi(i8, 0L);
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 66:
                        if (z(t, i8, i6)) {
                            iZzd2 = zzaj.zzj(i8, I(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 67:
                        if (z(t, i8, i6)) {
                            iZzd2 = zzaj.zzg(i8, J(t, j));
                            iZzc2 += iZzd2;
                        }
                        break;
                    case 68:
                        if (z(t, i8, i6)) {
                            iZzd2 = zzaj.c(i8, (zzck) unsafe.getObject(t, j), j(i6));
                            iZzc2 += iZzd2;
                        }
                        break;
                }
                i6 += 3;
                i3 = 1048575;
                i4 = 1;
            }
            int iF3 = 0;
            md4<?, ?> md4Var = this.m;
            int iH = md4Var.h(md4Var.i(t)) + iZzc2;
            if (!this.f) {
                return iH;
            }
            y64<T> y64VarC = this.n.c(t);
            for (int i13 = 0; i13 < y64VarC.a.f(); i13++) {
                Map.Entry entryB = y64VarC.a.b(i13);
                iF3 += y64.f((zzax) entryB.getKey(), entryB.getValue());
            }
            for (Map.Entry entry : y64VarC.a.g()) {
                iF3 += y64.f((zzax) entry.getKey(), entry.getValue());
            }
            return iH + iF3;
        }
        Unsafe unsafe2 = q;
        int i14 = 0;
        int i15 = 0;
        while (i14 < this.a.length) {
            int iM2 = m(i14);
            int i16 = (iM2 & i2) >>> 20;
            int i17 = this.a[i14];
            long j2 = iM2 & 1048575;
            if (i16 >= zzaw.zzgw.id() && i16 <= zzaw.zzhj.id()) {
                int i18 = this.a[i14 + 2];
            }
            switch (i16) {
                case 0:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzc(i17, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                        i15 += iZzc;
                    }
                    break;
                case 1:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzc(i17, 0.0f);
                        i15 += iZzc;
                    }
                    break;
                case 2:
                    if (y(t, i14)) {
                        iZzc = zzaj.zze(i17, zd4.r(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 3:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzf(i17, zd4.r(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 4:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzh(i17, zd4.p(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 5:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzh(i17, 0L);
                        i15 += iZzc;
                    }
                    break;
                case 6:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzk(i17, 0);
                        i15 += iZzc;
                    }
                    break;
                case 7:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzd(i17, true);
                        i15 += iZzc;
                    }
                    break;
                case 8:
                    if (y(t, i14)) {
                        Object objV = zd4.v(t, j2);
                        iZzc = objV instanceof zzw ? zzaj.zzd(i17, (zzw) objV) : zzaj.zzc(i17, (String) objV);
                        i15 += iZzc;
                    }
                    break;
                case 9:
                    if (y(t, i14)) {
                        iZzc = zb4.h(i17, zd4.v(t, j2), j(i14));
                        i15 += iZzc;
                    }
                    break;
                case 10:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzd(i17, (zzw) zd4.v(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 11:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzi(i17, zd4.p(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 12:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzm(i17, zd4.p(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 13:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzl(i17, 0);
                        i15 += iZzc;
                    }
                    break;
                case 14:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzi(i17, 0L);
                        i15 += iZzc;
                    }
                    break;
                case 15:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzj(i17, zd4.p(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 16:
                    if (y(t, i14)) {
                        iZzc = zzaj.zzg(i17, zd4.r(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 17:
                    if (y(t, i14)) {
                        iZzc = zzaj.c(i17, (zzck) zd4.v(t, j2), j(i14));
                        i15 += iZzc;
                    }
                    break;
                case 18:
                    iZzc = zb4.L(i17, F(t, j2));
                    i15 += iZzc;
                    break;
                case 19:
                    iZzc = zb4.K(i17, F(t, j2));
                    i15 += iZzc;
                    break;
                case 20:
                    iZzc = zb4.J(i17, F(t, j2));
                    i15 += iZzc;
                    break;
                case 21:
                    List<?> listF = F(t, j2);
                    Class<?> cls9 = zb4.a;
                    size2 = listF.size();
                    if (size2 != 0) {
                        iQ2 = zb4.q(listF);
                        iZzr3 = zzaj.zzr(i17);
                        iZzc = (iZzr3 * size2) + iQ2;
                        i15 += iZzc;
                    }
                    i15 += iZzc;
                    break;
                case 22:
                    List<?> listF2 = F(t, j2);
                    Class<?> cls10 = zb4.a;
                    size2 = listF2.size();
                    if (size2 != 0) {
                        iQ2 = zb4.x(listF2);
                        iZzr3 = zzaj.zzr(i17);
                        iZzc = (iZzr3 * size2) + iQ2;
                        i15 += iZzc;
                    }
                    i15 += iZzc;
                    break;
                case 23:
                    iZzc = zb4.L(i17, F(t, j2));
                    i15 += iZzc;
                    break;
                case 24:
                    iZzc = zb4.K(i17, F(t, j2));
                    i15 += iZzc;
                    break;
                case 25:
                    List<?> listF3 = F(t, j2);
                    Class<?> cls11 = zb4.a;
                    int size4 = listF3.size();
                    iZzc = size4 == 0 ? 0 : zzaj.zzd(i17, true) * size4;
                    i15 += iZzc;
                    break;
                case 26:
                    iZzc = zb4.i(i17, F(t, j2));
                    i15 += iZzc;
                    break;
                case 27:
                    iZzc = zb4.j(i17, F(t, j2), j(i14));
                    i15 += iZzc;
                    break;
                case 28:
                    iZzc = zb4.l(i17, F(t, j2));
                    i15 += iZzc;
                    break;
                case 29:
                    List<?> listF4 = F(t, j2);
                    Class<?> cls12 = zb4.a;
                    size2 = listF4.size();
                    if (size2 != 0) {
                        iQ2 = zb4.z(listF4);
                        iZzr3 = zzaj.zzr(i17);
                        iZzc = (iZzr3 * size2) + iQ2;
                        i15 += iZzc;
                    }
                    i15 += iZzc;
                    break;
                case 30:
                    List<?> listF5 = F(t, j2);
                    Class<?> cls13 = zb4.a;
                    size2 = listF5.size();
                    if (size2 != 0) {
                        iQ2 = zb4.v(listF5);
                        iZzr3 = zzaj.zzr(i17);
                        iZzc = (iZzr3 * size2) + iQ2;
                        i15 += iZzc;
                    }
                    i15 += iZzc;
                    break;
                case 31:
                    iZzc = zb4.K(i17, F(t, j2));
                    i15 += iZzc;
                    break;
                case 32:
                    iZzc = zb4.L(i17, F(t, j2));
                    i15 += iZzc;
                    break;
                case 33:
                    List<?> listF6 = F(t, j2);
                    Class<?> cls14 = zb4.a;
                    size2 = listF6.size();
                    if (size2 != 0) {
                        iQ2 = zb4.B(listF6);
                        iZzr3 = zzaj.zzr(i17);
                        iZzc = (iZzr3 * size2) + iQ2;
                        i15 += iZzc;
                    }
                    i15 += iZzc;
                    break;
                case 34:
                    List<?> listF7 = F(t, j2);
                    Class<?> cls15 = zb4.a;
                    size2 = listF7.size();
                    if (size2 != 0) {
                        iQ2 = zb4.t(listF7);
                        iZzr3 = zzaj.zzr(i17);
                        iZzc = (iZzr3 * size2) + iQ2;
                        i15 += iZzc;
                    }
                    i15 += iZzc;
                    break;
                case 35:
                    iF2 = zb4.F((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 36:
                    iF2 = zb4.D((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 37:
                    iF2 = zb4.n((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 38:
                    iF2 = zb4.q((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 39:
                    iF2 = zb4.x((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 40:
                    iF2 = zb4.F((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 41:
                    iF2 = zb4.D((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 42:
                    List list9 = (List) unsafe2.getObject(t, j2);
                    Class<?> cls16 = zb4.a;
                    iF2 = list9.size();
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 43:
                    iF2 = zb4.z((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 44:
                    iF2 = zb4.v((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 45:
                    iF2 = zb4.D((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 46:
                    iF2 = zb4.F((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 47:
                    iF2 = zb4.B((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 48:
                    iF2 = zb4.t((List) unsafe2.getObject(t, j2));
                    if (iF2 > 0) {
                        iZzr4 = zzaj.zzr(i17);
                        iZzt2 = zzaj.zzt(iF2);
                        i15 += iZzt2 + iZzr4 + iF2;
                    }
                    break;
                case 49:
                    iZzc = zb4.m(i17, F(t, j2), j(i14));
                    i15 += iZzc;
                    break;
                case 50:
                    u94 u94Var2 = this.o;
                    Object objV2 = zd4.v(t, j2);
                    k(i14);
                    u94Var2.e(objV2);
                    i15 += iZzc;
                    break;
                case 51:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzc(i17, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                        i15 += iZzc;
                    }
                    break;
                case 52:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzc(i17, 0.0f);
                        i15 += iZzc;
                    }
                    break;
                case 53:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zze(i17, J(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 54:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzf(i17, J(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 55:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzh(i17, I(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 56:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzh(i17, 0L);
                        i15 += iZzc;
                    }
                    break;
                case 57:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzk(i17, 0);
                        i15 += iZzc;
                    }
                    break;
                case 58:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzd(i17, true);
                        i15 += iZzc;
                    }
                    break;
                case 59:
                    if (z(t, i17, i14)) {
                        Object objV3 = zd4.v(t, j2);
                        iZzc = objV3 instanceof zzw ? zzaj.zzd(i17, (zzw) objV3) : zzaj.zzc(i17, (String) objV3);
                        i15 += iZzc;
                    }
                    break;
                case 60:
                    if (z(t, i17, i14)) {
                        iZzc = zb4.h(i17, zd4.v(t, j2), j(i14));
                        i15 += iZzc;
                    }
                    break;
                case 61:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzd(i17, (zzw) zd4.v(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 62:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzi(i17, I(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 63:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzm(i17, I(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 64:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzl(i17, 0);
                        i15 += iZzc;
                    }
                    break;
                case 65:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzi(i17, 0L);
                        i15 += iZzc;
                    }
                    break;
                case 66:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzj(i17, I(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 67:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.zzg(i17, J(t, j2));
                        i15 += iZzc;
                    }
                    break;
                case 68:
                    if (z(t, i17, i14)) {
                        iZzc = zzaj.c(i17, (zzck) zd4.v(t, j2), j(i14));
                        i15 += iZzc;
                    }
                    break;
            }
            i14 += 3;
            i2 = 267386880;
        }
        md4<?, ?> md4Var2 = this.m;
        return md4Var2.h(md4Var2.i(t)) + i15;
    }

    @Override // defpackage.sb4
    public final void e(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            int iM = m(i);
            long j = 1048575 & iM;
            int i2 = this.a[i];
            switch ((iM & 267386880) >>> 20) {
                case 0:
                    if (y(t2, i)) {
                        zd4.c(t, j, zd4.u(t2, j));
                        A(t, i);
                    }
                    break;
                case 1:
                    if (y(t2, i)) {
                        zd4.d(t, j, zd4.t(t2, j));
                        A(t, i);
                    }
                    break;
                case 2:
                    if (y(t2, i)) {
                        zd4.f(t, j, zd4.r(t2, j));
                        A(t, i);
                    }
                    break;
                case 3:
                    if (y(t2, i)) {
                        zd4.f(t, j, zd4.r(t2, j));
                        A(t, i);
                    }
                    break;
                case 4:
                    if (y(t2, i)) {
                        zd4.e(t, j, zd4.p(t2, j));
                        A(t, i);
                    }
                    break;
                case 5:
                    if (y(t2, i)) {
                        zd4.f(t, j, zd4.r(t2, j));
                        A(t, i);
                    }
                    break;
                case 6:
                    if (y(t2, i)) {
                        zd4.e(t, j, zd4.p(t2, j));
                        A(t, i);
                    }
                    break;
                case 7:
                    if (y(t2, i)) {
                        zd4.h(t, j, zd4.s(t2, j));
                        A(t, i);
                    }
                    break;
                case 8:
                    if (y(t2, i)) {
                        zd4.g(t, j, zd4.v(t2, j));
                        A(t, i);
                    }
                    break;
                case 9:
                    v(t, t2, i);
                    break;
                case 10:
                    if (y(t2, i)) {
                        zd4.g(t, j, zd4.v(t2, j));
                        A(t, i);
                    }
                    break;
                case 11:
                    if (y(t2, i)) {
                        zd4.e(t, j, zd4.p(t2, j));
                        A(t, i);
                    }
                    break;
                case 12:
                    if (y(t2, i)) {
                        zd4.e(t, j, zd4.p(t2, j));
                        A(t, i);
                    }
                    break;
                case 13:
                    if (y(t2, i)) {
                        zd4.e(t, j, zd4.p(t2, j));
                        A(t, i);
                    }
                    break;
                case 14:
                    if (y(t2, i)) {
                        zd4.f(t, j, zd4.r(t2, j));
                        A(t, i);
                    }
                    break;
                case 15:
                    if (y(t2, i)) {
                        zd4.e(t, j, zd4.p(t2, j));
                        A(t, i);
                    }
                    break;
                case 16:
                    if (y(t2, i)) {
                        zd4.f(t, j, zd4.r(t2, j));
                        A(t, i);
                    }
                    break;
                case 17:
                    v(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.l.b(t, t2, j);
                    break;
                case 50:
                    u94 u94Var = this.o;
                    Class<?> cls = zb4.a;
                    zd4.g(t, j, u94Var.d(zd4.v(t, j), zd4.v(t2, j)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (z(t2, i2, i)) {
                        zd4.g(t, j, zd4.v(t2, j));
                        B(t, i2, i);
                    }
                    break;
                case 60:
                    C(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (z(t2, i2, i)) {
                        zd4.g(t, j, zd4.v(t2, j));
                        B(t, i2, i);
                    }
                    break;
                case 68:
                    C(t, t2, i);
                    break;
            }
        }
        if (this.g) {
            return;
        }
        md4<?, ?> md4Var = this.m;
        Class<?> cls2 = zb4.a;
        md4Var.f(t, md4Var.g(md4Var.i(t), md4Var.i(t2)));
        if (this.f) {
            zb4.d(this.n, t, t2);
        }
    }

    @Override // defpackage.sb4
    public final void f(T t) {
        int i;
        int i2 = this.i;
        while (true) {
            i = this.j;
            if (i2 >= i) {
                break;
            }
            long jM = m(this.h[i2]) & 1048575;
            Object objV = zd4.v(t, jM);
            if (objV != null) {
                zd4.g(t, jM, this.o.a(objV));
            }
            i2++;
        }
        int length = this.h.length;
        while (i < length) {
            this.l.a(t, this.h[i]);
            i++;
        }
        this.m.c(t);
        if (this.f) {
            this.n.f(t);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0223, code lost:
    
        if (r0 == r11) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0226, code lost:
    
        r3 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x026b, code lost:
    
        if (r0 == r15) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x026d, code lost:
    
        r18 = r0;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x0075. Please report as an issue. */
    @Override // defpackage.sb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(T r27, byte[] r28, int r29, int r30, defpackage.es4 r31) throws com.google.android.gms.internal.places.zzbk {
        /*
            Method dump skipped, instruction units count: 726
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia4.g(java.lang.Object, byte[], int, int, es4):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ab  */
    @Override // defpackage.sb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean h(T r14) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia4.h(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:188:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    @Override // defpackage.sb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(T r17, defpackage.lf4 r18) {
        /*
            Method dump skipped, instruction units count: 3040
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia4.i(java.lang.Object, lf4):void");
    }

    public final sb4 j(int i) {
        int i2 = (i / 3) << 1;
        Object[] objArr = this.b;
        sb4 sb4Var = (sb4) objArr[i2];
        if (sb4Var != null) {
            return sb4Var;
        }
        sb4<T> sb4VarA = xa4.c.a((Class) objArr[i2 + 1]);
        this.b[i2] = sb4VarA;
        return sb4VarA;
    }

    public final Object k(int i) {
        return this.b[(i / 3) << 1];
    }

    public final zzbf l(int i) {
        return (zzbf) this.b[((i / 3) << 1) + 1];
    }

    public final int m(int i) {
        return this.a[i + 1];
    }

    public final int n(int i) {
        return this.a[i + 2];
    }

    public final int o(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, es4 es4Var) throws zzbk {
        int iK;
        Unsafe unsafe = q;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(i.l(bArr, i))));
                iK = i + 8;
                unsafe.putInt(t, j2, i4);
                return iK;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(i.h(bArr, i))));
                iK = i + 4;
                unsafe.putInt(t, j2, i4);
                return iK;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                iK = i.k(bArr, i, es4Var);
                unsafe.putObject(t, j, Long.valueOf(es4Var.b));
                unsafe.putInt(t, j2, i4);
                return iK;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                iK = i.j(bArr, i, es4Var);
                unsafe.putObject(t, j, Integer.valueOf(es4Var.a));
                unsafe.putInt(t, j2, i4);
                return iK;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(i.l(bArr, i)));
                iK = i + 8;
                unsafe.putInt(t, j2, i4);
                return iK;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(i.h(bArr, i)));
                iK = i + 4;
                unsafe.putInt(t, j2, i4);
                return iK;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                iK = i.k(bArr, i, es4Var);
                unsafe.putObject(t, j, Boolean.valueOf(es4Var.b != 0));
                unsafe.putInt(t, j2, i4);
                return iK;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iJ = i.j(bArr, i, es4Var);
                int i9 = es4Var.a;
                if (i9 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !e.b(bArr, iJ, iJ + i9)) {
                        throw zzbk.g();
                    }
                    unsafe.putObject(t, j, new String(bArr, iJ, i9, zzbd.a));
                    iJ += i9;
                }
                unsafe.putInt(t, j2, i4);
                return iJ;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iG = i.g(j(i8), bArr, i, i2, es4Var);
                Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, es4Var.c);
                } else {
                    unsafe.putObject(t, j, zzbd.a(object, es4Var.c));
                }
                unsafe.putInt(t, j2, i4);
                return iG;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                iK = i.o(bArr, i, es4Var);
                unsafe.putObject(t, j, es4Var.c);
                unsafe.putInt(t, j2, i4);
                return iK;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iJ2 = i.j(bArr, i, es4Var);
                int i10 = es4Var.a;
                zzbf zzbfVarL = l(i8);
                if (zzbfVarL != null && !zzbfVarL.zzad(i10)) {
                    L(t).a(i3, Long.valueOf(i10));
                    return iJ2;
                }
                unsafe.putObject(t, j, Integer.valueOf(i10));
                iK = iJ2;
                unsafe.putInt(t, j2, i4);
                return iK;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                iK = i.j(bArr, i, es4Var);
                unsafe.putObject(t, j, Integer.valueOf(zzai.zzm(es4Var.a)));
                unsafe.putInt(t, j2, i4);
                return iK;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                iK = i.k(bArr, i, es4Var);
                unsafe.putObject(t, j, Long.valueOf(zzai.zzb(es4Var.b)));
                unsafe.putInt(t, j2, i4);
                return iK;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                iK = i.f(j(i8), bArr, i, i2, (i3 & (-8)) | 4, es4Var);
                Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object2 == null) {
                    unsafe.putObject(t, j, es4Var.c);
                } else {
                    unsafe.putObject(t, j, zzbd.a(object2, es4Var.c));
                }
                unsafe.putInt(t, j2, i4);
                return iK;
            default:
                return i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int p(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, es4 es4Var) throws zzbk {
        int iA;
        int iJ = i;
        Unsafe unsafe = q;
        zzbh zzbhVarZzh = (zzbh) unsafe.getObject(t, j2);
        if (!zzbhVarZzh.zzaa()) {
            int size = zzbhVarZzh.size();
            zzbhVarZzh = zzbhVarZzh.zzh(size == 0 ? 10 : size << 1);
            unsafe.putObject(t, j2, zzbhVarZzh);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    b64 b64Var = (b64) zzbhVarZzh;
                    int iJ2 = i.j(bArr, iJ, es4Var);
                    int i8 = es4Var.a + iJ2;
                    while (iJ2 < i8) {
                        b64Var.b(Double.longBitsToDouble(i.l(bArr, iJ2)));
                        iJ2 += 8;
                    }
                    if (iJ2 == i8) {
                        return iJ2;
                    }
                    throw zzbk.a();
                }
                if (i5 == 1) {
                    b64 b64Var2 = (b64) zzbhVarZzh;
                    b64Var2.b(Double.longBitsToDouble(i.l(bArr, i)));
                    while (true) {
                        int i9 = iJ + 8;
                        if (i9 >= i2) {
                            return i9;
                        }
                        iJ = i.j(bArr, i9, es4Var);
                        if (i3 != es4Var.a) {
                            return i9;
                        }
                        b64Var2.b(Double.longBitsToDouble(i.l(bArr, iJ)));
                    }
                }
                break;
            case 19:
            case 36:
                if (i5 == 2) {
                    v74 v74Var = (v74) zzbhVarZzh;
                    int iJ3 = i.j(bArr, iJ, es4Var);
                    int i10 = es4Var.a + iJ3;
                    while (iJ3 < i10) {
                        v74Var.c(Float.intBitsToFloat(i.h(bArr, iJ3)));
                        iJ3 += 4;
                    }
                    if (iJ3 == i10) {
                        return iJ3;
                    }
                    throw zzbk.a();
                }
                if (i5 == 5) {
                    v74 v74Var2 = (v74) zzbhVarZzh;
                    v74Var2.c(Float.intBitsToFloat(i.h(bArr, i)));
                    while (true) {
                        int i11 = iJ + 4;
                        if (i11 >= i2) {
                            return i11;
                        }
                        iJ = i.j(bArr, i11, es4Var);
                        if (i3 != es4Var.a) {
                            return i11;
                        }
                        v74Var2.c(Float.intBitsToFloat(i.h(bArr, iJ)));
                    }
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    d94 d94Var = (d94) zzbhVarZzh;
                    int iJ4 = i.j(bArr, iJ, es4Var);
                    int i12 = es4Var.a + iJ4;
                    while (iJ4 < i12) {
                        iJ4 = i.k(bArr, iJ4, es4Var);
                        d94Var.f(es4Var.b);
                    }
                    if (iJ4 == i12) {
                        return iJ4;
                    }
                    throw zzbk.a();
                }
                if (i5 == 0) {
                    d94 d94Var2 = (d94) zzbhVarZzh;
                    int iK = i.k(bArr, iJ, es4Var);
                    d94Var2.f(es4Var.b);
                    while (iK < i2) {
                        int iJ5 = i.j(bArr, iK, es4Var);
                        if (i3 != es4Var.a) {
                            return iK;
                        }
                        iK = i.k(bArr, iJ5, es4Var);
                        d94Var2.f(es4Var.b);
                    }
                    return iK;
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return i.i(bArr, iJ, zzbhVarZzh, es4Var);
                }
                if (i5 == 0) {
                    return i.a(i3, bArr, i, i2, zzbhVarZzh, es4Var);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    d94 d94Var3 = (d94) zzbhVarZzh;
                    int iJ6 = i.j(bArr, iJ, es4Var);
                    int i13 = es4Var.a + iJ6;
                    while (iJ6 < i13) {
                        d94Var3.f(i.l(bArr, iJ6));
                        iJ6 += 8;
                    }
                    if (iJ6 == i13) {
                        return iJ6;
                    }
                    throw zzbk.a();
                }
                if (i5 == 1) {
                    d94 d94Var4 = (d94) zzbhVarZzh;
                    d94Var4.f(i.l(bArr, i));
                    while (true) {
                        int i14 = iJ + 8;
                        if (i14 >= i2) {
                            return i14;
                        }
                        iJ = i.j(bArr, i14, es4Var);
                        if (i3 != es4Var.a) {
                            return i14;
                        }
                        d94Var4.f(i.l(bArr, iJ));
                    }
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    y74 y74Var = (y74) zzbhVarZzh;
                    int iJ7 = i.j(bArr, iJ, es4Var);
                    int i15 = es4Var.a + iJ7;
                    while (iJ7 < i15) {
                        y74Var.c(i.h(bArr, iJ7));
                        iJ7 += 4;
                    }
                    if (iJ7 == i15) {
                        return iJ7;
                    }
                    throw zzbk.a();
                }
                if (i5 == 5) {
                    y74 y74Var2 = (y74) zzbhVarZzh;
                    y74Var2.c(i.h(bArr, i));
                    while (true) {
                        int i16 = iJ + 4;
                        if (i16 >= i2) {
                            return i16;
                        }
                        iJ = i.j(bArr, i16, es4Var);
                        if (i3 != es4Var.a) {
                            return i16;
                        }
                        y74Var2.c(i.h(bArr, iJ));
                    }
                }
                break;
            case 25:
            case 42:
                if (i5 == 2) {
                    ts4 ts4Var = (ts4) zzbhVarZzh;
                    int iJ8 = i.j(bArr, iJ, es4Var);
                    int i17 = es4Var.a + iJ8;
                    while (iJ8 < i17) {
                        iJ8 = i.k(bArr, iJ8, es4Var);
                        ts4Var.b(es4Var.b != 0);
                    }
                    if (iJ8 == i17) {
                        return iJ8;
                    }
                    throw zzbk.a();
                }
                if (i5 == 0) {
                    ts4 ts4Var2 = (ts4) zzbhVarZzh;
                    int iK2 = i.k(bArr, iJ, es4Var);
                    ts4Var2.b(es4Var.b != 0);
                    while (iK2 < i2) {
                        int iJ9 = i.j(bArr, iK2, es4Var);
                        if (i3 != es4Var.a) {
                            return iK2;
                        }
                        iK2 = i.k(bArr, iJ9, es4Var);
                        ts4Var2.b(es4Var.b != 0);
                    }
                    return iK2;
                }
                break;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) != 0) {
                        iJ = i.j(bArr, iJ, es4Var);
                        int i18 = es4Var.a;
                        if (i18 < 0) {
                            throw zzbk.b();
                        }
                        if (i18 == 0) {
                            zzbhVarZzh.add("");
                        } else {
                            int i19 = iJ + i18;
                            if (!e.b(bArr, iJ, i19)) {
                                throw zzbk.g();
                            }
                            zzbhVarZzh.add(new String(bArr, iJ, i18, zzbd.a));
                            iJ = i19;
                        }
                        while (iJ < i2) {
                            int iJ10 = i.j(bArr, iJ, es4Var);
                            if (i3 != es4Var.a) {
                                break;
                            } else {
                                iJ = i.j(bArr, iJ10, es4Var);
                                int i20 = es4Var.a;
                                if (i20 < 0) {
                                    throw zzbk.b();
                                }
                                if (i20 == 0) {
                                    zzbhVarZzh.add("");
                                } else {
                                    int i21 = iJ + i20;
                                    if (!e.b(bArr, iJ, i21)) {
                                        throw zzbk.g();
                                    }
                                    zzbhVarZzh.add(new String(bArr, iJ, i20, zzbd.a));
                                    iJ = i21;
                                }
                            }
                        }
                    } else {
                        iJ = i.j(bArr, iJ, es4Var);
                        int i22 = es4Var.a;
                        if (i22 < 0) {
                            throw zzbk.b();
                        }
                        if (i22 == 0) {
                            zzbhVarZzh.add("");
                        } else {
                            zzbhVarZzh.add(new String(bArr, iJ, i22, zzbd.a));
                            iJ += i22;
                        }
                        while (iJ < i2) {
                            int iJ11 = i.j(bArr, iJ, es4Var);
                            if (i3 != es4Var.a) {
                                break;
                            } else {
                                iJ = i.j(bArr, iJ11, es4Var);
                                int i23 = es4Var.a;
                                if (i23 < 0) {
                                    throw zzbk.b();
                                }
                                if (i23 == 0) {
                                    zzbhVarZzh.add("");
                                } else {
                                    zzbhVarZzh.add(new String(bArr, iJ, i23, zzbd.a));
                                    iJ += i23;
                                }
                            }
                        }
                    }
                }
                break;
            case 27:
                if (i5 == 2) {
                    return i.e(j(i6), i3, bArr, i, i2, zzbhVarZzh, es4Var);
                }
                break;
            case 28:
                if (i5 == 2) {
                    int iJ12 = i.j(bArr, iJ, es4Var);
                    int i24 = es4Var.a;
                    if (i24 < 0) {
                        throw zzbk.b();
                    }
                    if (i24 > bArr.length - iJ12) {
                        throw zzbk.a();
                    }
                    if (i24 == 0) {
                        zzbhVarZzh.add(zzw.zzeg);
                    } else {
                        zzbhVarZzh.add(zzw.zzc(bArr, iJ12, i24));
                        iJ12 += i24;
                    }
                    while (iJ12 < i2) {
                        int iJ13 = i.j(bArr, iJ12, es4Var);
                        if (i3 != es4Var.a) {
                            return iJ12;
                        }
                        iJ12 = i.j(bArr, iJ13, es4Var);
                        int i25 = es4Var.a;
                        if (i25 < 0) {
                            throw zzbk.b();
                        }
                        if (i25 > bArr.length - iJ12) {
                            throw zzbk.a();
                        }
                        if (i25 == 0) {
                            zzbhVarZzh.add(zzw.zzeg);
                        } else {
                            zzbhVarZzh.add(zzw.zzc(bArr, iJ12, i25));
                            iJ12 += i25;
                        }
                    }
                    return iJ12;
                }
                break;
            case 30:
            case 44:
                if (i5 == 2) {
                    iA = i.i(bArr, iJ, zzbhVarZzh, es4Var);
                } else if (i5 == 0) {
                    iA = i.a(i3, bArr, i, i2, zzbhVarZzh, es4Var);
                }
                zzbc zzbcVar = (zzbc) t;
                Object objE = zzbcVar.zzih;
                if (objE == zzdr.zzdh()) {
                    objE = null;
                }
                zzbf zzbfVarL = l(i6);
                md4<?, ?> md4Var = this.m;
                Class<?> cls = zb4.a;
                if (zzbfVarL != null) {
                    if (zzbhVarZzh instanceof RandomAccess) {
                        int size2 = zzbhVarZzh.size();
                        int i26 = 0;
                        for (int i27 = 0; i27 < size2; i27++) {
                            int iIntValue = ((Integer) zzbhVarZzh.get(i27)).intValue();
                            if (zzbfVarL.zzad(iIntValue)) {
                                if (i27 != i26) {
                                    zzbhVarZzh.set(i26, Integer.valueOf(iIntValue));
                                }
                                i26++;
                            } else {
                                if (objE == null) {
                                    objE = md4Var.e();
                                }
                                md4Var.a(objE, i4, iIntValue);
                            }
                        }
                        if (i26 != size2) {
                            zzbhVarZzh.subList(i26, size2).clear();
                        }
                    } else {
                        Iterator<E> it = zzbhVarZzh.iterator();
                        while (it.hasNext()) {
                            int iIntValue2 = ((Integer) it.next()).intValue();
                            if (!zzbfVarL.zzad(iIntValue2)) {
                                if (objE == null) {
                                    objE = md4Var.e();
                                }
                                md4Var.a(objE, i4, iIntValue2);
                                it.remove();
                            }
                        }
                    }
                }
                zzdr zzdrVar = (zzdr) objE;
                if (zzdrVar != null) {
                    zzbcVar.zzih = zzdrVar;
                }
                return iA;
            case 33:
            case 47:
                if (i5 == 2) {
                    y74 y74Var3 = (y74) zzbhVarZzh;
                    int iJ14 = i.j(bArr, iJ, es4Var);
                    int i28 = es4Var.a + iJ14;
                    while (iJ14 < i28) {
                        iJ14 = i.j(bArr, iJ14, es4Var);
                        y74Var3.c(zzai.zzm(es4Var.a));
                    }
                    if (iJ14 == i28) {
                        return iJ14;
                    }
                    throw zzbk.a();
                }
                if (i5 == 0) {
                    y74 y74Var4 = (y74) zzbhVarZzh;
                    int iJ15 = i.j(bArr, iJ, es4Var);
                    y74Var4.c(zzai.zzm(es4Var.a));
                    while (iJ15 < i2) {
                        int iJ16 = i.j(bArr, iJ15, es4Var);
                        if (i3 != es4Var.a) {
                            return iJ15;
                        }
                        iJ15 = i.j(bArr, iJ16, es4Var);
                        y74Var4.c(zzai.zzm(es4Var.a));
                    }
                    return iJ15;
                }
                break;
            case 34:
            case 48:
                if (i5 == 2) {
                    d94 d94Var5 = (d94) zzbhVarZzh;
                    int iJ17 = i.j(bArr, iJ, es4Var);
                    int i29 = es4Var.a + iJ17;
                    while (iJ17 < i29) {
                        iJ17 = i.k(bArr, iJ17, es4Var);
                        d94Var5.f(zzai.zzb(es4Var.b));
                    }
                    if (iJ17 == i29) {
                        return iJ17;
                    }
                    throw zzbk.a();
                }
                if (i5 == 0) {
                    d94 d94Var6 = (d94) zzbhVarZzh;
                    int iK3 = i.k(bArr, iJ, es4Var);
                    d94Var6.f(zzai.zzb(es4Var.b));
                    while (iK3 < i2) {
                        int iJ18 = i.j(bArr, iK3, es4Var);
                        if (i3 != es4Var.a) {
                            return iK3;
                        }
                        iK3 = i.k(bArr, iJ18, es4Var);
                        d94Var6.f(zzai.zzb(es4Var.b));
                    }
                    return iK3;
                }
                break;
            case 49:
                if (i5 == 3) {
                    sb4 sb4VarJ = j(i6);
                    int i30 = (i3 & (-8)) | 4;
                    iJ = i.f(sb4VarJ, bArr, i, i2, i30, es4Var);
                    zzbhVarZzh.add(es4Var.c);
                    while (iJ < i2) {
                        int iJ19 = i.j(bArr, iJ, es4Var);
                        if (i3 == es4Var.a) {
                            iJ = i.f(sb4VarJ, bArr, iJ19, i2, i30, es4Var);
                            zzbhVarZzh.add(es4Var.c);
                        }
                    }
                }
                break;
        }
        return iJ;
    }

    public final <K, V> int q(T t, byte[] bArr, int i, int i2, int i3, long j, es4 es4Var) throws zzbk {
        Unsafe unsafe = q;
        k(i3);
        Object object = unsafe.getObject(t, j);
        if (this.o.b(object)) {
            Object objZzk = this.o.zzk();
            this.o.d(objZzk, object);
            unsafe.putObject(t, j, objZzk);
            object = objZzk;
        }
        this.o.zzl();
        this.o.g(object);
        int iJ = i.j(bArr, i, es4Var);
        int i4 = es4Var.a;
        if (i4 < 0 || i4 > i2 - iJ) {
            throw zzbk.a();
        }
        throw null;
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int r(T r31, byte[] r32, int r33, int r34, int r35, defpackage.es4 r36) {
        /*
            Method dump skipped, instruction units count: 1448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia4.r(java.lang.Object, byte[], int, int, int, es4):int");
    }

    public final void v(T t, T t2, int i) {
        long jM = m(i) & 1048575;
        if (y(t2, i)) {
            Object objV = zd4.v(t, jM);
            Object objV2 = zd4.v(t2, jM);
            if (objV != null && objV2 != null) {
                zd4.g(t, jM, zzbd.a(objV, objV2));
                A(t, i);
            } else if (objV2 != null) {
                zd4.g(t, jM, objV2);
                A(t, i);
            }
        }
    }

    public final <K, V> void x(lf4 lf4Var, int i, Object obj, int i2) {
        if (obj != null) {
            u94 u94Var = this.o;
            k(i2);
            u94Var.zzl();
            Map<?, ?> mapF = this.o.f(obj);
            w54 w54Var = (w54) lf4Var;
            w54Var.getClass();
            Iterator<Map.Entry<?, ?>> it = mapF.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                w54Var.a.zzc(i, 2);
                next.getKey();
                next.getValue();
                throw null;
            }
        }
    }

    public final boolean y(T t, int i) {
        if (!this.g) {
            int iN = n(i);
            return (zd4.p(t, (long) (iN & 1048575)) & (1 << (iN >>> 20))) != 0;
        }
        int iM = m(i);
        long j = iM & 1048575;
        switch ((iM & 267386880) >>> 20) {
            case 0:
                return zd4.u(t, j) != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            case 1:
                return zd4.t(t, j) != 0.0f;
            case 2:
                return zd4.r(t, j) != 0;
            case 3:
                return zd4.r(t, j) != 0;
            case 4:
                return zd4.p(t, j) != 0;
            case 5:
                return zd4.r(t, j) != 0;
            case 6:
                return zd4.p(t, j) != 0;
            case 7:
                return zd4.s(t, j);
            case 8:
                Object objV = zd4.v(t, j);
                if (objV instanceof String) {
                    return !((String) objV).isEmpty();
                }
                if (objV instanceof zzw) {
                    return !zzw.zzeg.equals(objV);
                }
                throw new IllegalArgumentException();
            case 9:
                return zd4.v(t, j) != null;
            case 10:
                return !zzw.zzeg.equals(zd4.v(t, j));
            case 11:
                return zd4.p(t, j) != 0;
            case 12:
                return zd4.p(t, j) != 0;
            case 13:
                return zd4.p(t, j) != 0;
            case 14:
                return zd4.r(t, j) != 0;
            case 15:
                return zd4.p(t, j) != 0;
            case 16:
                return zd4.r(t, j) != 0;
            case 17:
                return zd4.v(t, j) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean z(T t, int i, int i2) {
        return zd4.p(t, (long) (n(i2) & 1048575)) == i;
    }
}
