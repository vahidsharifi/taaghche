package com.google.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.d;
import com.google.protobuf.n;
import com.google.protobuf.r;
import com.google.protobuf.x;
import defpackage.cy0;
import defpackage.jt;
import defpackage.rl2;
import defpackage.t22;
import defpackage.to2;
import defpackage.uh3;
import defpackage.v82;
import defpackage.xw3;
import defpackage.zq3;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class d0<T> implements i0<T> {
    public static final int[] r = new int[0];
    public static final Unsafe s = zq3.q();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final b0 e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int[] j;
    public final int k;
    public final int l;
    public final v82 m;
    public final v n;
    public final m0<?, ?> o;
    public final l<?> p;
    public final z q;

    public d0(int[] iArr, Object[] objArr, int i, int i2, b0 b0Var, boolean z, int[] iArr2, int i3, int i4, v82 v82Var, v vVar, m0 m0Var, l lVar, z zVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = b0Var instanceof p;
        this.h = z;
        this.f = lVar != null && lVar.e(b0Var);
        this.i = false;
        this.j = iArr2;
        this.k = i3;
        this.l = i4;
        this.m = v82Var;
        this.n = vVar;
        this.o = m0Var;
        this.p = lVar;
        this.e = b0Var;
        this.q = zVar;
    }

    public static d0 A(t22 t22Var, v82 v82Var, v vVar, m0 m0Var, l lVar, z zVar) {
        if (t22Var instanceof to2) {
            return B((to2) t22Var, v82Var, vVar, m0Var, lVar, zVar);
        }
        throw null;
    }

    public static <T> d0<T> B(to2 to2Var, v82 v82Var, v vVar, m0<?, ?> m0Var, l<?> lVar, z zVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        boolean z;
        int i18;
        int i19;
        int[] iArr2;
        int i20;
        int i21;
        int iObjectFieldOffset;
        int i22;
        int iObjectFieldOffset2;
        int i23;
        Field fieldT;
        char cCharAt9;
        int i24;
        int i25;
        Field fieldT2;
        Field fieldT3;
        int i26;
        char cCharAt10;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        char cCharAt14;
        int i30 = 0;
        boolean z2 = ((to2Var.d & 1) == 1 ? (char) 1 : (char) 2) == 2;
        String str = to2Var.b;
        int length = str.length();
        int iCharAt3 = str.charAt(0);
        if (iCharAt3 >= 55296) {
            int i31 = iCharAt3 & 8191;
            int i32 = 1;
            int i33 = 13;
            while (true) {
                i = i32 + 1;
                cCharAt14 = str.charAt(i32);
                if (cCharAt14 < 55296) {
                    break;
                }
                i31 |= (cCharAt14 & 8191) << i33;
                i33 += 13;
                i32 = i;
            }
            iCharAt3 = i31 | (cCharAt14 << i33);
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt4 = str.charAt(i);
        if (iCharAt4 >= 55296) {
            int i35 = iCharAt4 & 8191;
            int i36 = 13;
            while (true) {
                i29 = i34 + 1;
                cCharAt13 = str.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i29;
            }
            iCharAt4 = i35 | (cCharAt13 << i36);
            i34 = i29;
        }
        if (iCharAt4 == 0) {
            iArr = r;
            i7 = 0;
            i6 = 0;
            i4 = 0;
            iCharAt = 0;
            i5 = 0;
            iCharAt2 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt5 = str.charAt(i34);
            if (iCharAt5 >= 55296) {
                int i38 = iCharAt5 & 8191;
                int i39 = 13;
                while (true) {
                    i15 = i37 + 1;
                    cCharAt8 = str.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i15;
                }
                iCharAt5 = i38 | (cCharAt8 << i39);
                i37 = i15;
            }
            int i40 = i37 + 1;
            int iCharAt6 = str.charAt(i37);
            if (iCharAt6 >= 55296) {
                int i41 = iCharAt6 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    cCharAt7 = str.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i14;
                }
                iCharAt6 = i41 | (cCharAt7 << i42);
                i40 = i14;
            }
            int i43 = i40 + 1;
            int iCharAt7 = str.charAt(i40);
            if (iCharAt7 >= 55296) {
                int i44 = iCharAt7 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    cCharAt6 = str.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i13;
                }
                iCharAt7 = i44 | (cCharAt6 << i45);
                i43 = i13;
            }
            int i46 = i43 + 1;
            iCharAt = str.charAt(i43);
            if (iCharAt >= 55296) {
                int i47 = iCharAt & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    cCharAt5 = str.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i12;
                }
                iCharAt = i47 | (cCharAt5 << i48);
                i46 = i12;
            }
            int i49 = i46 + 1;
            int iCharAt8 = str.charAt(i46);
            if (iCharAt8 >= 55296) {
                int i50 = iCharAt8 & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    cCharAt4 = str.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i11;
                }
                iCharAt8 = i50 | (cCharAt4 << i51);
                i49 = i11;
            }
            int i52 = i49 + 1;
            iCharAt2 = str.charAt(i49);
            if (iCharAt2 >= 55296) {
                int i53 = iCharAt2 & 8191;
                int i54 = i52;
                int i55 = 13;
                while (true) {
                    i10 = i54 + 1;
                    cCharAt3 = str.charAt(i54);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i55;
                    i55 += 13;
                    i54 = i10;
                }
                iCharAt2 = i53 | (cCharAt3 << i55);
                i2 = i10;
            } else {
                i2 = i52;
            }
            int i56 = i2 + 1;
            int iCharAt9 = str.charAt(i2);
            if (iCharAt9 >= 55296) {
                int i57 = iCharAt9 & 8191;
                int i58 = i56;
                int i59 = 13;
                while (true) {
                    i9 = i58 + 1;
                    cCharAt2 = str.charAt(i58);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt2 & 8191) << i59;
                    i59 += 13;
                    i58 = i9;
                }
                iCharAt9 = i57 | (cCharAt2 << i59);
                i3 = i9;
            } else {
                i3 = i56;
            }
            int i60 = i3 + 1;
            int iCharAt10 = str.charAt(i3);
            if (iCharAt10 >= 55296) {
                int i61 = iCharAt10 & 8191;
                int i62 = i60;
                int i63 = 13;
                while (true) {
                    i8 = i62 + 1;
                    cCharAt = str.charAt(i62);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i61 |= (cCharAt & 8191) << i63;
                    i63 += 13;
                    i62 = i8;
                }
                iCharAt10 = i61 | (cCharAt << i63);
                i60 = i8;
            }
            int[] iArr3 = new int[iCharAt10 + iCharAt2 + iCharAt9];
            i30 = (iCharAt5 * 2) + iCharAt6;
            i4 = iCharAt8;
            i5 = iCharAt10;
            i6 = iCharAt7;
            iArr = iArr3;
            i7 = iCharAt5;
            i34 = i60;
        }
        Unsafe unsafe = s;
        Object[] objArr = to2Var.c;
        int i64 = i30;
        Class<?> cls = to2Var.a.getClass();
        int i65 = i34;
        int[] iArr4 = new int[i4 * 3];
        Object[] objArr2 = new Object[i4 * 2];
        int i66 = i5;
        int i67 = iCharAt2 + i5;
        int i68 = 0;
        int i69 = 0;
        int i70 = i65;
        while (i70 < length) {
            int i71 = i70 + 1;
            int iCharAt11 = str.charAt(i70);
            int i72 = length;
            if (iCharAt11 >= 55296) {
                int i73 = iCharAt11 & 8191;
                int i74 = i71;
                int i75 = 13;
                while (true) {
                    i28 = i74 + 1;
                    cCharAt12 = str.charAt(i74);
                    i16 = i5;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i73 |= (cCharAt12 & 8191) << i75;
                    i75 += 13;
                    i74 = i28;
                    i5 = i16;
                }
                iCharAt11 = i73 | (cCharAt12 << i75);
                i17 = i28;
            } else {
                i16 = i5;
                i17 = i71;
            }
            int i76 = i17 + 1;
            int iCharAt12 = str.charAt(i17);
            if (iCharAt12 >= 55296) {
                int i77 = iCharAt12 & 8191;
                int i78 = i76;
                int i79 = 13;
                while (true) {
                    i27 = i78 + 1;
                    cCharAt11 = str.charAt(i78);
                    z = z2;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i77 |= (cCharAt11 & 8191) << i79;
                    i79 += 13;
                    i78 = i27;
                    z2 = z;
                }
                iCharAt12 = i77 | (cCharAt11 << i79);
                i18 = i27;
            } else {
                z = z2;
                i18 = i76;
            }
            int i80 = iCharAt12 & 255;
            int i81 = iCharAt;
            if ((iCharAt12 & 1024) != 0) {
                iArr[i68] = i69;
                i68++;
            }
            if (i80 >= 51) {
                int i82 = i18 + 1;
                int iCharAt13 = str.charAt(i18);
                char c = 55296;
                if (iCharAt13 >= 55296) {
                    int i83 = 13;
                    int i84 = iCharAt13 & 8191;
                    int i85 = i82;
                    while (true) {
                        i26 = i85 + 1;
                        cCharAt10 = str.charAt(i85);
                        if (cCharAt10 < c) {
                            break;
                        }
                        i84 |= (cCharAt10 & 8191) << i83;
                        i83 += 13;
                        i85 = i26;
                        c = 55296;
                    }
                    iCharAt13 = i84 | (cCharAt10 << i83);
                    i25 = i26;
                } else {
                    i25 = i82;
                }
                int i86 = i25;
                int i87 = i80 - 51;
                i19 = i6;
                if (i87 == 9 || i87 == 17) {
                    objArr2[((i69 / 3) * 2) + 1] = objArr[i64];
                    i64++;
                } else if (i87 == 12 && (iCharAt3 & 1) == 1) {
                    objArr2[((i69 / 3) * 2) + 1] = objArr[i64];
                    i64++;
                }
                int i88 = iCharAt13 * 2;
                Object obj = objArr[i88];
                if (obj instanceof Field) {
                    fieldT2 = (Field) obj;
                } else {
                    fieldT2 = T(cls, (String) obj);
                    objArr[i88] = fieldT2;
                }
                iArr2 = iArr4;
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldT2);
                int i89 = i88 + 1;
                Object obj2 = objArr[i89];
                if (obj2 instanceof Field) {
                    fieldT3 = (Field) obj2;
                } else {
                    fieldT3 = T(cls, (String) obj2);
                    objArr[i89] = fieldT3;
                }
                i21 = iCharAt3;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldT3);
                iObjectFieldOffset = iObjectFieldOffset3;
                i23 = 0;
                i22 = i86;
                i20 = iCharAt12;
            } else {
                i19 = i6;
                iArr2 = iArr4;
                int i90 = i64 + 1;
                Field fieldT4 = T(cls, (String) objArr[i64]);
                if (i80 == 9 || i80 == 17) {
                    i20 = iCharAt12;
                    objArr2[((i69 / 3) * 2) + 1] = fieldT4.getType();
                } else {
                    if (i80 == 27 || i80 == 49) {
                        i20 = iCharAt12;
                        i24 = i90 + 1;
                        objArr2[((i69 / 3) * 2) + 1] = objArr[i90];
                    } else if (i80 == 12 || i80 == 30 || i80 == 44) {
                        i20 = iCharAt12;
                        if ((iCharAt3 & 1) == 1) {
                            i24 = i90 + 1;
                            objArr2[((i69 / 3) * 2) + 1] = objArr[i90];
                        }
                    } else if (i80 == 50) {
                        int i91 = i66 + 1;
                        iArr[i66] = i69;
                        int i92 = (i69 / 3) * 2;
                        int i93 = i90 + 1;
                        objArr2[i92] = objArr[i90];
                        if ((iCharAt12 & 2048) != 0) {
                            i90 = i93 + 1;
                            objArr2[i92 + 1] = objArr[i93];
                        } else {
                            i90 = i93;
                        }
                        i66 = i91;
                        i20 = iCharAt12;
                    } else {
                        i20 = iCharAt12;
                    }
                    i90 = i24;
                }
                i21 = iCharAt3;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldT4);
                if ((i21 & 1) != 1 || i80 > 17) {
                    i22 = i18;
                    iObjectFieldOffset2 = 0;
                    i23 = 0;
                } else {
                    int i94 = i18 + 1;
                    int iCharAt14 = str.charAt(i18);
                    if (iCharAt14 >= 55296) {
                        int i95 = iCharAt14 & 8191;
                        int i96 = 13;
                        while (true) {
                            i22 = i94 + 1;
                            cCharAt9 = str.charAt(i94);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i95 |= (cCharAt9 & 8191) << i96;
                            i96 += 13;
                            i94 = i22;
                        }
                        iCharAt14 = i95 | (cCharAt9 << i96);
                    } else {
                        i22 = i94;
                    }
                    int i97 = (iCharAt14 / 32) + (i7 * 2);
                    Object obj3 = objArr[i97];
                    if (obj3 instanceof Field) {
                        fieldT = (Field) obj3;
                    } else {
                        fieldT = T(cls, (String) obj3);
                        objArr[i97] = fieldT;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldT);
                    i23 = iCharAt14 % 32;
                }
                if (i80 >= 18 && i80 <= 49) {
                    iArr[i67] = iObjectFieldOffset;
                    i67++;
                }
                i64 = i90;
            }
            int i98 = i69 + 1;
            iArr2[i69] = iCharAt11;
            int i99 = i98 + 1;
            int i100 = i21;
            int i101 = i20;
            iArr2[i98] = ((i101 & 512) != 0 ? 536870912 : 0) | ((i101 & 256) != 0 ? 268435456 : 0) | (i80 << 20) | iObjectFieldOffset;
            i69 = i99 + 1;
            iArr2[i99] = (i23 << 20) | iObjectFieldOffset2;
            iArr4 = iArr2;
            iCharAt3 = i100;
            iCharAt = i81;
            length = i72;
            i5 = i16;
            z2 = z;
            i70 = i22;
            i6 = i19;
        }
        return new d0<>(iArr4, objArr2, i6, iCharAt, to2Var.a, z2, iArr, i5, i67, v82Var, vVar, m0Var, lVar, zVar);
    }

    public static long C(int i) {
        return i & 1048575;
    }

    public static <T> boolean D(T t, long j) {
        return ((Boolean) zq3.p(t, j)).booleanValue();
    }

    public static <T> double E(T t, long j) {
        return ((Double) zq3.p(t, j)).doubleValue();
    }

    public static <T> float F(T t, long j) {
        return ((Float) zq3.p(t, j)).floatValue();
    }

    public static <T> int G(T t, long j) {
        return ((Integer) zq3.p(t, j)).intValue();
    }

    public static <T> long H(T t, long j) {
        return ((Long) zq3.p(t, j)).longValue();
    }

    public static Field T(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbA = uh3.a("Field ", str, " for ");
            sbA.append(cls.getName());
            sbA.append(" not found. Known fields are ");
            sbA.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbA.toString());
        }
    }

    public static int X(int i) {
        return (i & 267386880) >>> 20;
    }

    public static n0 q(Object obj) {
        p pVar = (p) obj;
        n0 n0Var = pVar.unknownFields;
        if (n0Var != n0.f) {
            return n0Var;
        }
        n0 n0Var2 = new n0();
        pVar.unknownFields = n0Var2;
        return n0Var2;
    }

    public static List<?> v(Object obj, long j) {
        return (List) zq3.p(obj, j);
    }

    public final <K, V> int I(T t, byte[] bArr, int i, int i2, int i3, long j, d.a aVar) throws InvalidProtocolBufferException {
        int iT;
        Unsafe unsafe = s;
        Object objO = o(i3);
        Object object = unsafe.getObject(t, j);
        if (this.q.j(object)) {
            Object objG = this.q.g();
            this.q.d(objG, object);
            unsafe.putObject(t, j, objG);
            object = objG;
        }
        x.a<?, ?> aVarF = this.q.f(objO);
        Map<?, ?> mapH = this.q.h(object);
        int iU = d.u(bArr, i, aVar);
        int i4 = aVar.a;
        if (i4 < 0 || i4 > i2 - iU) {
            throw InvalidProtocolBufferException.j();
        }
        int i5 = iU + i4;
        Object obj = aVarF.b;
        Object obj2 = aVarF.d;
        while (iU < i5) {
            int i6 = iU + 1;
            int i7 = bArr[iU];
            if (i7 < 0) {
                iT = d.t(i7, bArr, i6, aVar);
                i7 = aVar.a;
            } else {
                iT = i6;
            }
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            if (i8 != 1) {
                if (i8 == 2) {
                    xw3 xw3Var = aVarF.c;
                    if (i9 == xw3Var.b) {
                        iU = l(bArr, iT, i2, xw3Var, aVarF.d.getClass(), aVar);
                        obj2 = aVar.c;
                    }
                }
                iU = d.x(i7, bArr, iT, i2, aVar);
            } else {
                xw3 xw3Var2 = aVarF.a;
                if (i9 == xw3Var2.b) {
                    iU = l(bArr, iT, i2, xw3Var2, null, aVar);
                    obj = aVar.c;
                } else {
                    iU = d.x(i7, bArr, iT, i2, aVar);
                }
            }
        }
        if (iU != i5) {
            throw InvalidProtocolBufferException.i();
        }
        mapH.put(obj, obj2);
        return i5;
    }

    public final int J(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, d.a aVar) throws InvalidProtocolBufferException {
        Unsafe unsafe = s;
        long j2 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(d.d(bArr, i))));
                int i9 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i9;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(d.c(bArr, i))));
                int i10 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i10;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iW = d.w(bArr, i, aVar);
                unsafe.putObject(t, j, Long.valueOf(aVar.b));
                unsafe.putInt(t, j2, i4);
                return iW;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iU = d.u(bArr, i, aVar);
                unsafe.putObject(t, j, Integer.valueOf(aVar.a));
                unsafe.putInt(t, j2, i4);
                return iU;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(d.d(bArr, i)));
                int i11 = i + 8;
                unsafe.putInt(t, j2, i4);
                return i11;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(d.c(bArr, i)));
                int i12 = i + 4;
                unsafe.putInt(t, j2, i4);
                return i12;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iW2 = d.w(bArr, i, aVar);
                unsafe.putObject(t, j, Boolean.valueOf(aVar.b != 0));
                unsafe.putInt(t, j2, i4);
                return iW2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iU2 = d.u(bArr, i, aVar);
                int i13 = aVar.a;
                if (i13 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !Utf8.g(bArr, iU2, iU2 + i13)) {
                        throw InvalidProtocolBufferException.c();
                    }
                    unsafe.putObject(t, j, new String(bArr, iU2, i13, r.a));
                    iU2 += i13;
                }
                unsafe.putInt(t, j2, i4);
                return iU2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iF = d.f(p(i8), bArr, i, i2, aVar);
                Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, aVar.c);
                } else {
                    unsafe.putObject(t, j, r.c(object, aVar.c));
                }
                unsafe.putInt(t, j2, i4);
                return iF;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iA = d.a(bArr, i, aVar);
                unsafe.putObject(t, j, aVar.c);
                unsafe.putInt(t, j2, i4);
                return iA;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iU3 = d.u(bArr, i, aVar);
                int i14 = aVar.a;
                r.e eVarN = n(i8);
                if (eVarN == null || eVarN.isInRange(i14)) {
                    unsafe.putObject(t, j, Integer.valueOf(i14));
                    unsafe.putInt(t, j2, i4);
                } else {
                    q(t).e(i3, Long.valueOf(i14));
                }
                return iU3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iU4 = d.u(bArr, i, aVar);
                unsafe.putObject(t, j, Integer.valueOf(g.b(aVar.a)));
                unsafe.putInt(t, j2, i4);
                return iU4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iW3 = d.w(bArr, i, aVar);
                unsafe.putObject(t, j, Long.valueOf(g.c(aVar.b)));
                unsafe.putInt(t, j2, i4);
                return iW3;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                int iE = d.e(p(i8), bArr, i, i2, (i3 & (-8)) | 4, aVar);
                Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object2 == null) {
                    unsafe.putObject(t, j, aVar.c);
                } else {
                    unsafe.putObject(t, j, r.c(object2, aVar.c));
                }
                unsafe.putInt(t, j2, i4);
                return iE;
            default:
                return i;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0093. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x004a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int K(T r31, byte[] r32, int r33, int r34, int r35, com.google.protobuf.d.a r36) throws com.google.protobuf.InvalidProtocolBufferException {
        /*
            Method dump skipped, instruction units count: 1250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.K(java.lang.Object, byte[], int, int, int, com.google.protobuf.d$a):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0205, code lost:
    
        if (r1 != r10) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x022a, code lost:
    
        if (r1 != r10) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x022c, code lost:
    
        r4 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x022e, code lost:
    
        r16 = r1;
        r4 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e8, code lost:
    
        if (r1 != r10) goto L108;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x005c. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int L(T r30, byte[] r31, int r32, int r33, com.google.protobuf.d.a r34) throws com.google.protobuf.InvalidProtocolBufferException {
        /*
            Method dump skipped, instruction units count: 640
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.L(java.lang.Object, byte[], int, int, com.google.protobuf.d$a):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int M(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, d.a aVar) throws InvalidProtocolBufferException {
        int iV;
        int iU = i;
        Unsafe unsafe = s;
        r.j jVarI = (r.j) unsafe.getObject(t, j2);
        if (!jVarI.G0()) {
            int size = jVarI.size();
            jVarI = jVarI.I(size == 0 ? 10 : size * 2);
            unsafe.putObject(t, j2, jVarI);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    return d.i(bArr, iU, jVarI, aVar);
                }
                if (i5 == 1) {
                    j jVar = (j) jVarI;
                    jVar.b(Double.longBitsToDouble(d.d(bArr, i)));
                    while (true) {
                        int i8 = iU + 8;
                        if (i8 >= i2) {
                            return i8;
                        }
                        iU = d.u(bArr, i8, aVar);
                        if (i3 != aVar.a) {
                            return i8;
                        }
                        jVar.b(Double.longBitsToDouble(d.d(bArr, iU)));
                    }
                }
                break;
            case 19:
            case 36:
                if (i5 == 2) {
                    return d.l(bArr, iU, jVarI, aVar);
                }
                if (i5 == 5) {
                    o oVar = (o) jVarI;
                    oVar.b(Float.intBitsToFloat(d.c(bArr, i)));
                    while (true) {
                        int i9 = iU + 4;
                        if (i9 >= i2) {
                            return i9;
                        }
                        iU = d.u(bArr, i9, aVar);
                        if (i3 != aVar.a) {
                            return i9;
                        }
                        oVar.b(Float.intBitsToFloat(d.c(bArr, iU)));
                    }
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    return d.p(bArr, iU, jVarI, aVar);
                }
                if (i5 == 0) {
                    w wVar = (w) jVarI;
                    int iW = d.w(bArr, iU, aVar);
                    wVar.b(aVar.b);
                    while (iW < i2) {
                        int iU2 = d.u(bArr, iW, aVar);
                        if (i3 != aVar.a) {
                            return iW;
                        }
                        iW = d.w(bArr, iU2, aVar);
                        wVar.b(aVar.b);
                    }
                    return iW;
                }
                break;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return d.o(bArr, iU, jVarI, aVar);
                }
                if (i5 == 0) {
                    return d.v(i3, bArr, i, i2, jVarI, aVar);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    return d.k(bArr, iU, jVarI, aVar);
                }
                if (i5 == 1) {
                    w wVar2 = (w) jVarI;
                    wVar2.b(d.d(bArr, i));
                    while (true) {
                        int i10 = iU + 8;
                        if (i10 >= i2) {
                            return i10;
                        }
                        iU = d.u(bArr, i10, aVar);
                        if (i3 != aVar.a) {
                            return i10;
                        }
                        wVar2.b(d.d(bArr, iU));
                    }
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    return d.j(bArr, iU, jVarI, aVar);
                }
                if (i5 == 5) {
                    q qVar = (q) jVarI;
                    qVar.b(d.c(bArr, i));
                    while (true) {
                        int i11 = iU + 4;
                        if (i11 >= i2) {
                            return i11;
                        }
                        iU = d.u(bArr, i11, aVar);
                        if (i3 != aVar.a) {
                            return i11;
                        }
                        qVar.b(d.c(bArr, iU));
                    }
                }
                break;
            case 25:
            case 42:
                if (i5 == 2) {
                    return d.h(bArr, iU, jVarI, aVar);
                }
                if (i5 == 0) {
                    f fVar = (f) jVarI;
                    int iW2 = d.w(bArr, iU, aVar);
                    fVar.b(aVar.b != 0);
                    while (iW2 < i2) {
                        int iU3 = d.u(bArr, iW2, aVar);
                        if (i3 != aVar.a) {
                            return iW2;
                        }
                        iW2 = d.w(bArr, iU3, aVar);
                        fVar.b(aVar.b != 0);
                    }
                    return iW2;
                }
                break;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        iU = d.u(bArr, iU, aVar);
                        int i12 = aVar.a;
                        if (i12 < 0) {
                            throw InvalidProtocolBufferException.h();
                        }
                        if (i12 == 0) {
                            jVarI.add("");
                        } else {
                            jVarI.add(new String(bArr, iU, i12, r.a));
                            iU += i12;
                        }
                        while (iU < i2) {
                            int iU4 = d.u(bArr, iU, aVar);
                            if (i3 != aVar.a) {
                                break;
                            } else {
                                iU = d.u(bArr, iU4, aVar);
                                int i13 = aVar.a;
                                if (i13 < 0) {
                                    throw InvalidProtocolBufferException.h();
                                }
                                if (i13 == 0) {
                                    jVarI.add("");
                                } else {
                                    jVarI.add(new String(bArr, iU, i13, r.a));
                                    iU += i13;
                                }
                            }
                        }
                    } else {
                        iU = d.u(bArr, iU, aVar);
                        int i14 = aVar.a;
                        if (i14 < 0) {
                            throw InvalidProtocolBufferException.h();
                        }
                        if (i14 == 0) {
                            jVarI.add("");
                        } else {
                            int i15 = iU + i14;
                            if (!Utf8.g(bArr, iU, i15)) {
                                throw InvalidProtocolBufferException.c();
                            }
                            jVarI.add(new String(bArr, iU, i14, r.a));
                            iU = i15;
                        }
                        while (iU < i2) {
                            int iU5 = d.u(bArr, iU, aVar);
                            if (i3 != aVar.a) {
                                break;
                            } else {
                                iU = d.u(bArr, iU5, aVar);
                                int i16 = aVar.a;
                                if (i16 < 0) {
                                    throw InvalidProtocolBufferException.h();
                                }
                                if (i16 == 0) {
                                    jVarI.add("");
                                } else {
                                    int i17 = iU + i16;
                                    if (!Utf8.g(bArr, iU, i17)) {
                                        throw InvalidProtocolBufferException.c();
                                    }
                                    jVarI.add(new String(bArr, iU, i16, r.a));
                                    iU = i17;
                                }
                            }
                        }
                    }
                }
                break;
            case 27:
                if (i5 == 2) {
                    return d.g(p(i6), i3, bArr, i, i2, jVarI, aVar);
                }
                break;
            case 28:
                if (i5 == 2) {
                    int iU6 = d.u(bArr, iU, aVar);
                    int i18 = aVar.a;
                    if (i18 < 0) {
                        throw InvalidProtocolBufferException.h();
                    }
                    if (i18 > bArr.length - iU6) {
                        throw InvalidProtocolBufferException.j();
                    }
                    if (i18 == 0) {
                        jVarI.add(jt.b);
                    } else {
                        jVarI.add(jt.d(bArr, iU6, i18));
                        iU6 += i18;
                    }
                    while (iU6 < i2) {
                        int iU7 = d.u(bArr, iU6, aVar);
                        if (i3 != aVar.a) {
                            return iU6;
                        }
                        iU6 = d.u(bArr, iU7, aVar);
                        int i19 = aVar.a;
                        if (i19 < 0) {
                            throw InvalidProtocolBufferException.h();
                        }
                        if (i19 > bArr.length - iU6) {
                            throw InvalidProtocolBufferException.j();
                        }
                        if (i19 == 0) {
                            jVarI.add(jt.b);
                        } else {
                            jVarI.add(jt.d(bArr, iU6, i19));
                            iU6 += i19;
                        }
                    }
                    return iU6;
                }
                break;
            case 30:
            case 44:
                if (i5 == 2) {
                    iV = d.o(bArr, iU, jVarI, aVar);
                } else if (i5 == 0) {
                    iV = d.v(i3, bArr, i, i2, jVarI, aVar);
                }
                p pVar = (p) t;
                n0 n0Var = pVar.unknownFields;
                if (n0Var == n0.f) {
                    n0Var = null;
                }
                n0 n0Var2 = (n0) j0.z(i4, jVarI, n(i6), n0Var, this.o);
                if (n0Var2 != null) {
                    pVar.unknownFields = n0Var2;
                }
                return iV;
            case 33:
            case 47:
                if (i5 == 2) {
                    return d.m(bArr, iU, jVarI, aVar);
                }
                if (i5 == 0) {
                    q qVar2 = (q) jVarI;
                    int iU8 = d.u(bArr, iU, aVar);
                    qVar2.b(g.b(aVar.a));
                    while (iU8 < i2) {
                        int iU9 = d.u(bArr, iU8, aVar);
                        if (i3 != aVar.a) {
                            return iU8;
                        }
                        iU8 = d.u(bArr, iU9, aVar);
                        qVar2.b(g.b(aVar.a));
                    }
                    return iU8;
                }
                break;
            case 34:
            case 48:
                if (i5 == 2) {
                    return d.n(bArr, iU, jVarI, aVar);
                }
                if (i5 == 0) {
                    w wVar3 = (w) jVarI;
                    int iW3 = d.w(bArr, iU, aVar);
                    wVar3.b(g.c(aVar.b));
                    while (iW3 < i2) {
                        int iU10 = d.u(bArr, iW3, aVar);
                        if (i3 != aVar.a) {
                            return iW3;
                        }
                        iW3 = d.w(bArr, iU10, aVar);
                        wVar3.b(g.c(aVar.b));
                    }
                    return iW3;
                }
                break;
            case 49:
                if (i5 == 3) {
                    i0 i0VarP = p(i6);
                    int i20 = (i3 & (-8)) | 4;
                    iU = d.e(i0VarP, bArr, i, i2, i20, aVar);
                    jVarI.add(aVar.c);
                    while (iU < i2) {
                        int iU11 = d.u(bArr, iU, aVar);
                        if (i3 == aVar.a) {
                            iU = d.e(i0VarP, bArr, iU11, i2, i20, aVar);
                            jVarI.add(aVar.c);
                        }
                    }
                }
                break;
        }
        return iU;
    }

    public final int N(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return W(i, 0);
    }

    public final int O(int i) {
        return this.a[i + 2];
    }

    public final <E> void P(Object obj, long j, h0 h0Var, i0<E> i0Var, k kVar) {
        h0Var.g(this.n.c(obj, j), i0Var, kVar);
    }

    public final <E> void Q(Object obj, int i, h0 h0Var, i0<E> i0Var, k kVar) {
        h0Var.l(this.n.c(obj, i & 1048575), i0Var, kVar);
    }

    public final void R(Object obj, int i, h0 h0Var) {
        if ((536870912 & i) != 0) {
            zq3.z(obj, i & 1048575, h0Var.O());
        } else if (this.g) {
            zq3.z(obj, i & 1048575, h0Var.z());
        } else {
            zq3.z(obj, i & 1048575, h0Var.G());
        }
    }

    public final void S(Object obj, int i, h0 h0Var) {
        if ((536870912 & i) != 0) {
            h0Var.F(this.n.c(obj, i & 1048575));
        } else {
            h0Var.C(this.n.c(obj, i & 1048575));
        }
    }

    public final void U(T t, int i) {
        if (this.h) {
            return;
        }
        int iO = O(i);
        long j = iO & 1048575;
        zq3.x(t, j, zq3.n(t, j) | (1 << (iO >>> 20)));
    }

    public final void V(T t, int i, int i2) {
        zq3.x(t, O(i2) & 1048575, i);
    }

    public final int W(int i, int i2) {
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

    public final int Y(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Z(T r19, com.google.protobuf.o0 r20) {
        /*
            Method dump skipped, instruction units count: 1446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.Z(java.lang.Object, com.google.protobuf.o0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    @Override // com.google.protobuf.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(T r10, T r11) {
        /*
            Method dump skipped, instruction units count: 648
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.a(java.lang.Object, java.lang.Object):boolean");
    }

    public final <K, V> void a0(o0 o0Var, int i, Object obj, int i2) {
        if (obj != null) {
            x.a<?, ?> aVarF = this.q.f(o(i2));
            Map<?, ?> mapK = this.q.k(obj);
            i iVar = (i) o0Var;
            iVar.a.getClass();
            for (Map.Entry<?, ?> entry : mapK.entrySet()) {
                iVar.a.e0(i, 2);
                iVar.a.g0(x.a(aVarF, entry.getKey(), entry.getValue()));
                x.b(iVar.a, aVarF, entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // com.google.protobuf.i0
    public final T b() {
        return (T) this.m.a(this.e);
    }

    public final void b0(int i, Object obj, o0 o0Var) {
        if (obj instanceof String) {
            ((i) o0Var).a.c0(i, (String) obj);
        } else {
            ((i) o0Var).b(i, (jt) obj);
        }
    }

    @Override // com.google.protobuf.i0
    public final int c(T t) {
        int i;
        int iB;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iY = Y(i3);
            int i4 = this.a[i3];
            long j = 1048575 & iY;
            int iHashCode = 37;
            switch ((iY & 267386880) >>> 20) {
                case 0:
                    i = i2 * 53;
                    iB = r.b(Double.doubleToLongBits(zq3.l(t, j)));
                    i2 = iB + i;
                    break;
                case 1:
                    i = i2 * 53;
                    iB = Float.floatToIntBits(zq3.m(t, j));
                    i2 = iB + i;
                    break;
                case 2:
                    i = i2 * 53;
                    iB = r.b(zq3.o(t, j));
                    i2 = iB + i;
                    break;
                case 3:
                    i = i2 * 53;
                    iB = r.b(zq3.o(t, j));
                    i2 = iB + i;
                    break;
                case 4:
                    i = i2 * 53;
                    iB = zq3.n(t, j);
                    i2 = iB + i;
                    break;
                case 5:
                    i = i2 * 53;
                    iB = r.b(zq3.o(t, j));
                    i2 = iB + i;
                    break;
                case 6:
                    i = i2 * 53;
                    iB = zq3.n(t, j);
                    i2 = iB + i;
                    break;
                case 7:
                    i = i2 * 53;
                    iB = r.a(zq3.h(t, j));
                    i2 = iB + i;
                    break;
                case 8:
                    i = i2 * 53;
                    iB = ((String) zq3.p(t, j)).hashCode();
                    i2 = iB + i;
                    break;
                case 9:
                    Object objP = zq3.p(t, j);
                    if (objP != null) {
                        iHashCode = objP.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iB = zq3.p(t, j).hashCode();
                    i2 = iB + i;
                    break;
                case 11:
                    i = i2 * 53;
                    iB = zq3.n(t, j);
                    i2 = iB + i;
                    break;
                case 12:
                    i = i2 * 53;
                    iB = zq3.n(t, j);
                    i2 = iB + i;
                    break;
                case 13:
                    i = i2 * 53;
                    iB = zq3.n(t, j);
                    i2 = iB + i;
                    break;
                case 14:
                    i = i2 * 53;
                    iB = r.b(zq3.o(t, j));
                    i2 = iB + i;
                    break;
                case 15:
                    i = i2 * 53;
                    iB = zq3.n(t, j);
                    i2 = iB + i;
                    break;
                case 16:
                    i = i2 * 53;
                    iB = r.b(zq3.o(t, j));
                    i2 = iB + i;
                    break;
                case 17:
                    Object objP2 = zq3.p(t, j);
                    if (objP2 != null) {
                        iHashCode = objP2.hashCode();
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
                    iB = zq3.p(t, j).hashCode();
                    i2 = iB + i;
                    break;
                case 50:
                    i = i2 * 53;
                    iB = zq3.p(t, j).hashCode();
                    i2 = iB + i;
                    break;
                case 51:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = r.b(Double.doubleToLongBits(E(t, j)));
                        i2 = iB + i;
                    }
                    break;
                case 52:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = Float.floatToIntBits(F(t, j));
                        i2 = iB + i;
                    }
                    break;
                case 53:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = r.b(H(t, j));
                        i2 = iB + i;
                    }
                    break;
                case 54:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = r.b(H(t, j));
                        i2 = iB + i;
                    }
                    break;
                case 55:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = G(t, j);
                        i2 = iB + i;
                    }
                    break;
                case 56:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = r.b(H(t, j));
                        i2 = iB + i;
                    }
                    break;
                case 57:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = G(t, j);
                        i2 = iB + i;
                    }
                    break;
                case 58:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = r.a(D(t, j));
                        i2 = iB + i;
                    }
                    break;
                case 59:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = ((String) zq3.p(t, j)).hashCode();
                        i2 = iB + i;
                    }
                    break;
                case 60:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = zq3.p(t, j).hashCode();
                        i2 = iB + i;
                    }
                    break;
                case 61:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = zq3.p(t, j).hashCode();
                        i2 = iB + i;
                    }
                    break;
                case 62:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = G(t, j);
                        i2 = iB + i;
                    }
                    break;
                case 63:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = G(t, j);
                        i2 = iB + i;
                    }
                    break;
                case 64:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = G(t, j);
                        i2 = iB + i;
                    }
                    break;
                case 65:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = r.b(H(t, j));
                        i2 = iB + i;
                    }
                    break;
                case 66:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = G(t, j);
                        i2 = iB + i;
                    }
                    break;
                case 67:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = r.b(H(t, j));
                        i2 = iB + i;
                    }
                    break;
                case 68:
                    if (u(t, i4, i3)) {
                        i = i2 * 53;
                        iB = zq3.p(t, j).hashCode();
                        i2 = iB + i;
                    }
                    break;
            }
        }
        int iHashCode2 = this.o.g(t).hashCode() + (i2 * 53);
        return this.f ? (iHashCode2 * 53) + this.p.c(t).hashCode() : iHashCode2;
    }

    public final <UT, UB> void c0(m0<UT, UB> m0Var, T t, o0 o0Var) {
        m0Var.s(m0Var.g(t), o0Var);
    }

    @Override // com.google.protobuf.i0
    public final void d(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            int iY = Y(i);
            long j = 1048575 & iY;
            int i2 = this.a[i];
            switch ((iY & 267386880) >>> 20) {
                case 0:
                    if (t(t2, i)) {
                        zq3.v(t, j, zq3.l(t2, j));
                        U(t, i);
                    }
                    break;
                case 1:
                    if (t(t2, i)) {
                        zq3.w(t, j, zq3.m(t2, j));
                        U(t, i);
                    }
                    break;
                case 2:
                    if (t(t2, i)) {
                        zq3.y(t, j, zq3.o(t2, j));
                        U(t, i);
                    }
                    break;
                case 3:
                    if (t(t2, i)) {
                        zq3.y(t, j, zq3.o(t2, j));
                        U(t, i);
                    }
                    break;
                case 4:
                    if (t(t2, i)) {
                        zq3.x(t, j, zq3.n(t2, j));
                        U(t, i);
                    }
                    break;
                case 5:
                    if (t(t2, i)) {
                        zq3.y(t, j, zq3.o(t2, j));
                        U(t, i);
                    }
                    break;
                case 6:
                    if (t(t2, i)) {
                        zq3.x(t, j, zq3.n(t2, j));
                        U(t, i);
                    }
                    break;
                case 7:
                    if (t(t2, i)) {
                        zq3.r(t, j, zq3.h(t2, j));
                        U(t, i);
                    }
                    break;
                case 8:
                    if (t(t2, i)) {
                        zq3.z(t, j, zq3.p(t2, j));
                        U(t, i);
                    }
                    break;
                case 9:
                    y(t, t2, i);
                    break;
                case 10:
                    if (t(t2, i)) {
                        zq3.z(t, j, zq3.p(t2, j));
                        U(t, i);
                    }
                    break;
                case 11:
                    if (t(t2, i)) {
                        zq3.x(t, j, zq3.n(t2, j));
                        U(t, i);
                    }
                    break;
                case 12:
                    if (t(t2, i)) {
                        zq3.x(t, j, zq3.n(t2, j));
                        U(t, i);
                    }
                    break;
                case 13:
                    if (t(t2, i)) {
                        zq3.x(t, j, zq3.n(t2, j));
                        U(t, i);
                    }
                    break;
                case 14:
                    if (t(t2, i)) {
                        zq3.y(t, j, zq3.o(t2, j));
                        U(t, i);
                    }
                    break;
                case 15:
                    if (t(t2, i)) {
                        zq3.x(t, j, zq3.n(t2, j));
                        U(t, i);
                    }
                    break;
                case 16:
                    if (t(t2, i)) {
                        zq3.y(t, j, zq3.o(t2, j));
                        U(t, i);
                    }
                    break;
                case 17:
                    y(t, t2, i);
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
                    this.n.b(t, t2, j);
                    break;
                case 50:
                    z zVar = this.q;
                    Class<?> cls = j0.a;
                    zq3.z(t, j, zVar.d(zq3.p(t, j), zq3.p(t2, j)));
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
                    if (u(t2, i2, i)) {
                        zq3.z(t, j, zq3.p(t2, j));
                        V(t, i2, i);
                    }
                    break;
                case 60:
                    z(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (u(t2, i2, i)) {
                        zq3.z(t, j, zq3.p(t2, j));
                        V(t, i2, i);
                    }
                    break;
                case 68:
                    z(t, t2, i);
                    break;
            }
        }
        m0<?, ?> m0Var = this.o;
        Class<?> cls2 = j0.a;
        m0Var.o(t, m0Var.k(m0Var.g(t), m0Var.g(t2)));
        if (this.f) {
            j0.B(this.p, t, t2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // com.google.protobuf.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(T r13, com.google.protobuf.o0 r14) {
        /*
            Method dump skipped, instruction units count: 1564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.e(java.lang.Object, com.google.protobuf.o0):void");
    }

    @Override // com.google.protobuf.i0
    public final void f(T t) {
        int i;
        int i2 = this.k;
        while (true) {
            i = this.l;
            if (i2 >= i) {
                break;
            }
            long jY = Y(this.j[i2]) & 1048575;
            Object objP = zq3.p(t, jY);
            if (objP != null) {
                zq3.z(t, jY, this.q.e(objP));
            }
            i2++;
        }
        int length = this.j.length;
        while (i < length) {
            this.n.a(t, this.j[i]);
            i++;
        }
        this.o.j(t);
        if (this.f) {
            this.p.f(t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00db  */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14, types: [com.google.protobuf.i0] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.protobuf.i0] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.google.protobuf.i0] */
    /* JADX WARN: Type inference failed for: r4v6, types: [com.google.protobuf.i0] */
    @Override // com.google.protobuf.i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean g(T r14) {
        /*
            Method dump skipped, instruction units count: 321
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.d0.g(java.lang.Object):boolean");
    }

    @Override // com.google.protobuf.i0
    public final void h(T t, h0 h0Var, k kVar) {
        kVar.getClass();
        w(this.o, this.p, t, h0Var, kVar);
    }

    @Override // com.google.protobuf.i0
    public final void i(T t, byte[] bArr, int i, int i2, d.a aVar) throws InvalidProtocolBufferException {
        if (this.h) {
            L(t, bArr, i, i2, aVar);
        } else {
            K(t, bArr, i, i2, 0, aVar);
        }
    }

    @Override // com.google.protobuf.i0
    public final int j(T t) {
        return this.h ? s(t) : r(t);
    }

    public final boolean k(T t, T t2, int i) {
        return t(t, i) == t(t2, i);
    }

    public final int l(byte[] bArr, int i, int i2, xw3 xw3Var, Class<?> cls, d.a aVar) {
        switch (xw3Var.ordinal()) {
            case 0:
                aVar.c = Double.valueOf(Double.longBitsToDouble(d.d(bArr, i)));
                return i + 8;
            case 1:
                aVar.c = Float.valueOf(Float.intBitsToFloat(d.c(bArr, i)));
                return i + 4;
            case 2:
            case 3:
                int iW = d.w(bArr, i, aVar);
                aVar.c = Long.valueOf(aVar.b);
                return iW;
            case 4:
            case 12:
            case 13:
                int iU = d.u(bArr, i, aVar);
                aVar.c = Integer.valueOf(aVar.a);
                return iU;
            case 5:
            case 15:
                aVar.c = Long.valueOf(d.d(bArr, i));
                return i + 8;
            case 6:
            case 14:
                aVar.c = Integer.valueOf(d.c(bArr, i));
                return i + 4;
            case 7:
                int iW2 = d.w(bArr, i, aVar);
                aVar.c = Boolean.valueOf(aVar.b != 0);
                return iW2;
            case 8:
                return d.r(bArr, i, aVar);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return d.f(rl2.c.a(cls), bArr, i, i2, aVar);
            case 11:
                return d.a(bArr, i, aVar);
            case 16:
                int iU2 = d.u(bArr, i, aVar);
                aVar.c = Integer.valueOf(g.b(aVar.a));
                return iU2;
            case 17:
                int iW3 = d.w(bArr, i, aVar);
                aVar.c = Long.valueOf(g.c(aVar.b));
                return iW3;
        }
    }

    public final <UT, UB> UB m(Object obj, int i, UB ub, m0<UT, UB> m0Var) {
        r.e eVarN;
        int i2 = this.a[i];
        Object objP = zq3.p(obj, Y(i) & 1048575);
        if (objP == null || (eVarN = n(i)) == null) {
            return ub;
        }
        Map<?, ?> mapH = this.q.h(objP);
        x.a<?, ?> aVarF = this.q.f(o(i));
        Iterator<Map.Entry<?, ?>> it = mapH.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<?, ?> next = it.next();
            if (!eVarN.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = m0Var.m();
                }
                int iA = x.a(aVarF, next.getKey(), next.getValue());
                byte[] bArr = new byte[iA];
                Logger logger = CodedOutputStream.c;
                CodedOutputStream.c cVar = new CodedOutputStream.c(bArr, iA);
                try {
                    x.b(cVar, aVarF, next.getKey(), next.getValue());
                    if (cVar.f - cVar.g != 0) {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                    m0Var.d(ub, i2, new jt.h(bArr));
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    public final r.e n(int i) {
        return (r.e) this.b[((i / 3) * 2) + 1];
    }

    public final Object o(int i) {
        return this.b[(i / 3) * 2];
    }

    public final i0 p(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        i0 i0Var = (i0) objArr[i2];
        if (i0Var != null) {
            return i0Var;
        }
        i0<T> i0VarA = rl2.c.a((Class) objArr[i2 + 1]);
        this.b[i2] = i0VarA;
        return i0VarA;
    }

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
    public final int r(T t) {
        int i;
        int i2;
        int iO;
        int iM;
        int iH;
        int iG;
        int I;
        Unsafe unsafe = s;
        int i3 = -1;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < this.a.length; i6 += 3) {
            int iY = Y(i6);
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int i8 = (267386880 & iY) >>> 20;
            if (i8 <= 17) {
                i = iArr[i6 + 2];
                int i9 = i & 1048575;
                i2 = 1 << (i >>> 20);
                if (i9 != i3) {
                    i5 = unsafe.getInt(t, i9);
                    i3 = i9;
                }
            } else {
                i = (!this.i || i8 < cy0.b.a || i8 > cy0.c.a) ? 0 : iArr[i6 + 2] & 1048575;
                i2 = 0;
            }
            long j = iY & 1048575;
            switch (i8) {
                case 0:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.o(i7);
                        i4 += iO;
                    }
                    break;
                case 1:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.s(i7);
                        i4 += iO;
                    }
                    break;
                case 2:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.w(i7, unsafe.getLong(t, j));
                        i4 += iO;
                    }
                    break;
                case 3:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.J(i7, unsafe.getLong(t, j));
                        i4 += iO;
                    }
                    break;
                case 4:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.u(i7, unsafe.getInt(t, j));
                        i4 += iO;
                    }
                    break;
                case 5:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.r(i7);
                        i4 += iO;
                    }
                    break;
                case 6:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.q(i7);
                        i4 += iO;
                    }
                    break;
                case 7:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.l(i7);
                        i4 += iO;
                    }
                    break;
                case 8:
                    if ((i5 & i2) != 0) {
                        Object object = unsafe.getObject(t, j);
                        iM = object instanceof jt ? CodedOutputStream.m(i7, (jt) object) : CodedOutputStream.E(i7, (String) object);
                        i4 += iM;
                    }
                    break;
                case 9:
                    if ((i5 & i2) != 0) {
                        iO = j0.n(i7, unsafe.getObject(t, j), p(i6));
                        i4 += iO;
                    }
                    break;
                case 10:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.m(i7, (jt) unsafe.getObject(t, j));
                        i4 += iO;
                    }
                    break;
                case 11:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.H(i7, unsafe.getInt(t, j));
                        i4 += iO;
                    }
                    break;
                case 12:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.p(i7, unsafe.getInt(t, j));
                        i4 += iO;
                    }
                    break;
                case 13:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.y(i7);
                        i4 += iO;
                    }
                    break;
                case 14:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.z(i7);
                        i4 += iO;
                    }
                    break;
                case 15:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.A(i7, unsafe.getInt(t, j));
                        i4 += iO;
                    }
                    break;
                case 16:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.C(i7, unsafe.getLong(t, j));
                        i4 += iO;
                    }
                    break;
                case 17:
                    if ((i5 & i2) != 0) {
                        iO = CodedOutputStream.t(i7, (b0) unsafe.getObject(t, j), p(i6));
                        i4 += iO;
                    }
                    break;
                case 18:
                    iO = j0.g(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 19:
                    iO = j0.e(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 20:
                    iO = j0.l(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 21:
                    iO = j0.w(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 22:
                    iO = j0.j(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 23:
                    iO = j0.g(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 24:
                    iO = j0.e(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 25:
                    iO = j0.a(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 26:
                    iO = j0.t(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 27:
                    iO = j0.o(i7, (List) unsafe.getObject(t, j), p(i6));
                    i4 += iO;
                    break;
                case 28:
                    iO = j0.b(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 29:
                    iO = j0.u(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 30:
                    iO = j0.c(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 31:
                    iO = j0.e(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 32:
                    iO = j0.g(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 33:
                    iO = j0.p(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 34:
                    iO = j0.r(i7, (List) unsafe.getObject(t, j));
                    i4 += iO;
                    break;
                case 35:
                    iH = j0.h((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 36:
                    iH = j0.f((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 37:
                    iH = j0.m((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 38:
                    iH = j0.x((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 39:
                    iH = j0.k((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 40:
                    iH = j0.h((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 41:
                    iH = j0.f((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(t, j);
                    Class<?> cls = j0.a;
                    iH = list.size();
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 43:
                    iH = j0.v((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 44:
                    iH = j0.d((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 45:
                    iH = j0.f((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 46:
                    iH = j0.h((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 47:
                    iH = j0.q((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 48:
                    iH = j0.s((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i, iH);
                        }
                        iG = CodedOutputStream.G(i7);
                        I = CodedOutputStream.I(iH);
                        i4 += I + iG + iH;
                    }
                    break;
                case 49:
                    iO = j0.i(i7, (List) unsafe.getObject(t, j), p(i6));
                    i4 += iO;
                    break;
                case 50:
                    iO = this.q.i(i7, unsafe.getObject(t, j), o(i6));
                    i4 += iO;
                    break;
                case 51:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.o(i7);
                        i4 += iO;
                    }
                    break;
                case 52:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.s(i7);
                        i4 += iO;
                    }
                    break;
                case 53:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.w(i7, H(t, j));
                        i4 += iO;
                    }
                    break;
                case 54:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.J(i7, H(t, j));
                        i4 += iO;
                    }
                    break;
                case 55:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.u(i7, G(t, j));
                        i4 += iO;
                    }
                    break;
                case 56:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.r(i7);
                        i4 += iO;
                    }
                    break;
                case 57:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.q(i7);
                        i4 += iO;
                    }
                    break;
                case 58:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.l(i7);
                        i4 += iO;
                    }
                    break;
                case 59:
                    if (u(t, i7, i6)) {
                        Object object2 = unsafe.getObject(t, j);
                        iM = object2 instanceof jt ? CodedOutputStream.m(i7, (jt) object2) : CodedOutputStream.E(i7, (String) object2);
                        i4 += iM;
                    }
                    break;
                case 60:
                    if (u(t, i7, i6)) {
                        iO = j0.n(i7, unsafe.getObject(t, j), p(i6));
                        i4 += iO;
                    }
                    break;
                case 61:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.m(i7, (jt) unsafe.getObject(t, j));
                        i4 += iO;
                    }
                    break;
                case 62:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.H(i7, G(t, j));
                        i4 += iO;
                    }
                    break;
                case 63:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.p(i7, G(t, j));
                        i4 += iO;
                    }
                    break;
                case 64:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.y(i7);
                        i4 += iO;
                    }
                    break;
                case 65:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.z(i7);
                        i4 += iO;
                    }
                    break;
                case 66:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.A(i7, G(t, j));
                        i4 += iO;
                    }
                    break;
                case 67:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.C(i7, H(t, j));
                        i4 += iO;
                    }
                    break;
                case 68:
                    if (u(t, i7, i6)) {
                        iO = CodedOutputStream.t(i7, (b0) unsafe.getObject(t, j), p(i6));
                        i4 += iO;
                    }
                    break;
            }
        }
        m0<?, ?> m0Var = this.o;
        int iH2 = m0Var.h(m0Var.g(t)) + i4;
        if (!this.f) {
            return iH2;
        }
        n<T> nVarC = this.p.c(t);
        int iF = 0;
        for (int i10 = 0; i10 < nVarC.a.d(); i10++) {
            Map.Entry entryC = nVarC.a.c(i10);
            iF += n.f((n.a) entryC.getKey(), entryC.getValue());
        }
        for (Map.Entry entry : nVarC.a.e()) {
            iF += n.f((n.a) entry.getKey(), entry.getValue());
        }
        return iH2 + iF;
    }

    public final int s(T t) {
        int iO;
        int iM;
        int iH;
        int iG;
        int I;
        Unsafe unsafe = s;
        int i = 0;
        for (int i2 = 0; i2 < this.a.length; i2 += 3) {
            int iY = Y(i2);
            int i3 = (267386880 & iY) >>> 20;
            int[] iArr = this.a;
            int i4 = iArr[i2];
            long j = iY & 1048575;
            int i5 = (i3 < cy0.b.a || i3 > cy0.c.a) ? 0 : iArr[i2 + 2] & 1048575;
            switch (i3) {
                case 0:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.o(i4);
                        i += iO;
                    }
                    break;
                case 1:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.s(i4);
                        i += iO;
                    }
                    break;
                case 2:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.w(i4, zq3.o(t, j));
                        i += iO;
                    }
                    break;
                case 3:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.J(i4, zq3.o(t, j));
                        i += iO;
                    }
                    break;
                case 4:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.u(i4, zq3.n(t, j));
                        i += iO;
                    }
                    break;
                case 5:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.r(i4);
                        i += iO;
                    }
                    break;
                case 6:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.q(i4);
                        i += iO;
                    }
                    break;
                case 7:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.l(i4);
                        i += iO;
                    }
                    break;
                case 8:
                    if (t(t, i2)) {
                        Object objP = zq3.p(t, j);
                        iM = objP instanceof jt ? CodedOutputStream.m(i4, (jt) objP) : CodedOutputStream.E(i4, (String) objP);
                        i += iM;
                    }
                    break;
                case 9:
                    if (t(t, i2)) {
                        iO = j0.n(i4, zq3.p(t, j), p(i2));
                        i += iO;
                    }
                    break;
                case 10:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.m(i4, (jt) zq3.p(t, j));
                        i += iO;
                    }
                    break;
                case 11:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.H(i4, zq3.n(t, j));
                        i += iO;
                    }
                    break;
                case 12:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.p(i4, zq3.n(t, j));
                        i += iO;
                    }
                    break;
                case 13:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.y(i4);
                        i += iO;
                    }
                    break;
                case 14:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.z(i4);
                        i += iO;
                    }
                    break;
                case 15:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.A(i4, zq3.n(t, j));
                        i += iO;
                    }
                    break;
                case 16:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.C(i4, zq3.o(t, j));
                        i += iO;
                    }
                    break;
                case 17:
                    if (t(t, i2)) {
                        iO = CodedOutputStream.t(i4, (b0) zq3.p(t, j), p(i2));
                        i += iO;
                    }
                    break;
                case 18:
                    iO = j0.g(i4, v(t, j));
                    i += iO;
                    break;
                case 19:
                    iO = j0.e(i4, v(t, j));
                    i += iO;
                    break;
                case 20:
                    iO = j0.l(i4, v(t, j));
                    i += iO;
                    break;
                case 21:
                    iO = j0.w(i4, v(t, j));
                    i += iO;
                    break;
                case 22:
                    iO = j0.j(i4, v(t, j));
                    i += iO;
                    break;
                case 23:
                    iO = j0.g(i4, v(t, j));
                    i += iO;
                    break;
                case 24:
                    iO = j0.e(i4, v(t, j));
                    i += iO;
                    break;
                case 25:
                    iO = j0.a(i4, v(t, j));
                    i += iO;
                    break;
                case 26:
                    iO = j0.t(i4, v(t, j));
                    i += iO;
                    break;
                case 27:
                    iO = j0.o(i4, v(t, j), p(i2));
                    i += iO;
                    break;
                case 28:
                    iO = j0.b(i4, v(t, j));
                    i += iO;
                    break;
                case 29:
                    iO = j0.u(i4, v(t, j));
                    i += iO;
                    break;
                case 30:
                    iO = j0.c(i4, v(t, j));
                    i += iO;
                    break;
                case 31:
                    iO = j0.e(i4, v(t, j));
                    i += iO;
                    break;
                case 32:
                    iO = j0.g(i4, v(t, j));
                    i += iO;
                    break;
                case 33:
                    iO = j0.p(i4, v(t, j));
                    i += iO;
                    break;
                case 34:
                    iO = j0.r(i4, v(t, j));
                    i += iO;
                    break;
                case 35:
                    iH = j0.h((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 36:
                    iH = j0.f((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 37:
                    iH = j0.m((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 38:
                    iH = j0.x((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 39:
                    iH = j0.k((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 40:
                    iH = j0.h((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 41:
                    iH = j0.f((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(t, j);
                    Class<?> cls = j0.a;
                    iH = list.size();
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 43:
                    iH = j0.v((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 44:
                    iH = j0.d((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 45:
                    iH = j0.f((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 46:
                    iH = j0.h((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 47:
                    iH = j0.q((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 48:
                    iH = j0.s((List) unsafe.getObject(t, j));
                    if (iH > 0) {
                        if (this.i) {
                            unsafe.putInt(t, i5, iH);
                        }
                        iG = CodedOutputStream.G(i4);
                        I = CodedOutputStream.I(iH);
                        i += I + iG + iH;
                    }
                    break;
                case 49:
                    iO = j0.i(i4, v(t, j), p(i2));
                    i += iO;
                    break;
                case 50:
                    iO = this.q.i(i4, zq3.p(t, j), o(i2));
                    i += iO;
                    break;
                case 51:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.o(i4);
                        i += iO;
                    }
                    break;
                case 52:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.s(i4);
                        i += iO;
                    }
                    break;
                case 53:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.w(i4, H(t, j));
                        i += iO;
                    }
                    break;
                case 54:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.J(i4, H(t, j));
                        i += iO;
                    }
                    break;
                case 55:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.u(i4, G(t, j));
                        i += iO;
                    }
                    break;
                case 56:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.r(i4);
                        i += iO;
                    }
                    break;
                case 57:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.q(i4);
                        i += iO;
                    }
                    break;
                case 58:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.l(i4);
                        i += iO;
                    }
                    break;
                case 59:
                    if (u(t, i4, i2)) {
                        Object objP2 = zq3.p(t, j);
                        iM = objP2 instanceof jt ? CodedOutputStream.m(i4, (jt) objP2) : CodedOutputStream.E(i4, (String) objP2);
                        i += iM;
                    }
                    break;
                case 60:
                    if (u(t, i4, i2)) {
                        iO = j0.n(i4, zq3.p(t, j), p(i2));
                        i += iO;
                    }
                    break;
                case 61:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.m(i4, (jt) zq3.p(t, j));
                        i += iO;
                    }
                    break;
                case 62:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.H(i4, G(t, j));
                        i += iO;
                    }
                    break;
                case 63:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.p(i4, G(t, j));
                        i += iO;
                    }
                    break;
                case 64:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.y(i4);
                        i += iO;
                    }
                    break;
                case 65:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.z(i4);
                        i += iO;
                    }
                    break;
                case 66:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.A(i4, G(t, j));
                        i += iO;
                    }
                    break;
                case 67:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.C(i4, H(t, j));
                        i += iO;
                    }
                    break;
                case 68:
                    if (u(t, i4, i2)) {
                        iO = CodedOutputStream.t(i4, (b0) zq3.p(t, j), p(i2));
                        i += iO;
                    }
                    break;
            }
        }
        m0<?, ?> m0Var = this.o;
        return m0Var.h(m0Var.g(t)) + i;
    }

    public final boolean t(T t, int i) {
        boolean zEquals;
        if (!this.h) {
            int iO = O(i);
            return (zq3.n(t, (long) (iO & 1048575)) & (1 << (iO >>> 20))) != 0;
        }
        int iY = Y(i);
        long j = iY & 1048575;
        switch ((iY & 267386880) >>> 20) {
            case 0:
                return zq3.l(t, j) != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            case 1:
                return zq3.m(t, j) != 0.0f;
            case 2:
                return zq3.o(t, j) != 0;
            case 3:
                return zq3.o(t, j) != 0;
            case 4:
                return zq3.n(t, j) != 0;
            case 5:
                return zq3.o(t, j) != 0;
            case 6:
                return zq3.n(t, j) != 0;
            case 7:
                return zq3.h(t, j);
            case 8:
                Object objP = zq3.p(t, j);
                if (objP instanceof String) {
                    zEquals = ((String) objP).isEmpty();
                } else {
                    if (!(objP instanceof jt)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = jt.b.equals(objP);
                }
                break;
            case 9:
                return zq3.p(t, j) != null;
            case 10:
                zEquals = jt.b.equals(zq3.p(t, j));
                break;
            case 11:
                return zq3.n(t, j) != 0;
            case 12:
                return zq3.n(t, j) != 0;
            case 13:
                return zq3.n(t, j) != 0;
            case 14:
                return zq3.o(t, j) != 0;
            case 15:
                return zq3.n(t, j) != 0;
            case 16:
                return zq3.o(t, j) != 0;
            case 17:
                return zq3.p(t, j) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    public final boolean u(T t, int i, int i2) {
        return zq3.n(t, (long) (O(i2) & 1048575)) == i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <UT, UB, ET extends n.a<ET>> void w(m0<UT, UB> m0Var, l<ET> lVar, T t, h0 h0Var, k kVar) {
        Object objM = null;
        Object objD = null;
        while (true) {
            try {
                int iB = h0Var.B();
                int iN = N(iB);
                if (iN >= 0) {
                    int iY = Y(iN);
                    try {
                        switch (X(iY)) {
                            case 0:
                                zq3.v(t, C(iY), h0Var.readDouble());
                                U(t, iN);
                                break;
                            case 1:
                                zq3.w(t, C(iY), h0Var.readFloat());
                                U(t, iN);
                                break;
                            case 2:
                                zq3.y(t, C(iY), h0Var.N());
                                U(t, iN);
                                break;
                            case 3:
                                zq3.y(t, C(iY), h0Var.b());
                                U(t, iN);
                                break;
                            case 4:
                                zq3.x(t, C(iY), h0Var.I());
                                U(t, iN);
                                break;
                            case 5:
                                zq3.y(t, C(iY), h0Var.c());
                                U(t, iN);
                                break;
                            case 6:
                                zq3.x(t, C(iY), h0Var.j());
                                U(t, iN);
                                break;
                            case 7:
                                zq3.r(t, C(iY), h0Var.k());
                                U(t, iN);
                                break;
                            case 8:
                                R(t, iY, h0Var);
                                U(t, iN);
                                break;
                            case 9:
                                if (t(t, iN)) {
                                    zq3.z(t, C(iY), r.c(zq3.p(t, C(iY)), h0Var.D(p(iN), kVar)));
                                } else {
                                    zq3.z(t, C(iY), h0Var.D(p(iN), kVar));
                                    U(t, iN);
                                }
                                break;
                            case 10:
                                zq3.z(t, C(iY), h0Var.G());
                                U(t, iN);
                                break;
                            case 11:
                                zq3.x(t, C(iY), h0Var.p());
                                U(t, iN);
                                break;
                            case 12:
                                int iU = h0Var.u();
                                r.e eVarN = n(iN);
                                if (eVarN == null || eVarN.isInRange(iU)) {
                                    zq3.x(t, C(iY), iU);
                                    U(t, iN);
                                } else {
                                    objM = j0.D(iB, iU, objM, m0Var);
                                }
                                break;
                            case 13:
                                zq3.x(t, C(iY), h0Var.K());
                                U(t, iN);
                                break;
                            case 14:
                                zq3.y(t, C(iY), h0Var.m());
                                U(t, iN);
                                break;
                            case 15:
                                zq3.x(t, C(iY), h0Var.w());
                                U(t, iN);
                                break;
                            case 16:
                                zq3.y(t, C(iY), h0Var.x());
                                U(t, iN);
                                break;
                            case 17:
                                if (t(t, iN)) {
                                    zq3.z(t, C(iY), r.c(zq3.p(t, C(iY)), h0Var.o(p(iN), kVar)));
                                } else {
                                    zq3.z(t, C(iY), h0Var.o(p(iN), kVar));
                                    U(t, iN);
                                }
                                break;
                            case 18:
                                h0Var.M(this.n.c(t, C(iY)));
                                break;
                            case 19:
                                h0Var.H(this.n.c(t, C(iY)));
                                break;
                            case 20:
                                h0Var.q(this.n.c(t, C(iY)));
                                break;
                            case 21:
                                h0Var.n(this.n.c(t, C(iY)));
                                break;
                            case 22:
                                h0Var.s(this.n.c(t, C(iY)));
                                break;
                            case 23:
                                h0Var.P(this.n.c(t, C(iY)));
                                break;
                            case 24:
                                h0Var.v(this.n.c(t, C(iY)));
                                break;
                            case 25:
                                h0Var.y(this.n.c(t, C(iY)));
                                break;
                            case 26:
                                S(t, iY, h0Var);
                                break;
                            case 27:
                                Q(t, iY, h0Var, p(iN), kVar);
                                break;
                            case 28:
                                h0Var.L(this.n.c(t, C(iY)));
                                break;
                            case 29:
                                h0Var.h(this.n.c(t, C(iY)));
                                break;
                            case 30:
                                List<Integer> listC = this.n.c(t, C(iY));
                                h0Var.t(listC);
                                objM = j0.z(iB, listC, n(iN), objM, m0Var);
                                break;
                            case 31:
                                h0Var.d(this.n.c(t, C(iY)));
                                break;
                            case 32:
                                h0Var.r(this.n.c(t, C(iY)));
                                break;
                            case 33:
                                h0Var.a(this.n.c(t, C(iY)));
                                break;
                            case 34:
                                h0Var.f(this.n.c(t, C(iY)));
                                break;
                            case 35:
                                h0Var.M(this.n.c(t, C(iY)));
                                break;
                            case 36:
                                h0Var.H(this.n.c(t, C(iY)));
                                break;
                            case 37:
                                h0Var.q(this.n.c(t, C(iY)));
                                break;
                            case 38:
                                h0Var.n(this.n.c(t, C(iY)));
                                break;
                            case 39:
                                h0Var.s(this.n.c(t, C(iY)));
                                break;
                            case 40:
                                h0Var.P(this.n.c(t, C(iY)));
                                break;
                            case 41:
                                h0Var.v(this.n.c(t, C(iY)));
                                break;
                            case 42:
                                h0Var.y(this.n.c(t, C(iY)));
                                break;
                            case 43:
                                h0Var.h(this.n.c(t, C(iY)));
                                break;
                            case 44:
                                List<Integer> listC2 = this.n.c(t, C(iY));
                                h0Var.t(listC2);
                                objM = j0.z(iB, listC2, n(iN), objM, m0Var);
                                break;
                            case 45:
                                h0Var.d(this.n.c(t, C(iY)));
                                break;
                            case 46:
                                h0Var.r(this.n.c(t, C(iY)));
                                break;
                            case 47:
                                h0Var.a(this.n.c(t, C(iY)));
                                break;
                            case 48:
                                h0Var.f(this.n.c(t, C(iY)));
                                break;
                            case 49:
                                P(t, C(iY), h0Var, p(iN), kVar);
                                break;
                            case 50:
                                x(t, iN, o(iN), kVar, h0Var);
                                break;
                            case 51:
                                zq3.z(t, C(iY), Double.valueOf(h0Var.readDouble()));
                                V(t, iB, iN);
                                break;
                            case 52:
                                zq3.z(t, C(iY), Float.valueOf(h0Var.readFloat()));
                                V(t, iB, iN);
                                break;
                            case 53:
                                zq3.z(t, C(iY), Long.valueOf(h0Var.N()));
                                V(t, iB, iN);
                                break;
                            case 54:
                                zq3.z(t, C(iY), Long.valueOf(h0Var.b()));
                                V(t, iB, iN);
                                break;
                            case 55:
                                zq3.z(t, C(iY), Integer.valueOf(h0Var.I()));
                                V(t, iB, iN);
                                break;
                            case 56:
                                zq3.z(t, C(iY), Long.valueOf(h0Var.c()));
                                V(t, iB, iN);
                                break;
                            case 57:
                                zq3.z(t, C(iY), Integer.valueOf(h0Var.j()));
                                V(t, iB, iN);
                                break;
                            case 58:
                                zq3.z(t, C(iY), Boolean.valueOf(h0Var.k()));
                                V(t, iB, iN);
                                break;
                            case 59:
                                R(t, iY, h0Var);
                                V(t, iB, iN);
                                break;
                            case 60:
                                if (u(t, iB, iN)) {
                                    zq3.z(t, C(iY), r.c(zq3.p(t, C(iY)), h0Var.D(p(iN), kVar)));
                                } else {
                                    zq3.z(t, C(iY), h0Var.D(p(iN), kVar));
                                    U(t, iN);
                                }
                                V(t, iB, iN);
                                break;
                            case 61:
                                zq3.z(t, C(iY), h0Var.G());
                                V(t, iB, iN);
                                break;
                            case 62:
                                zq3.z(t, C(iY), Integer.valueOf(h0Var.p()));
                                V(t, iB, iN);
                                break;
                            case 63:
                                int iU2 = h0Var.u();
                                r.e eVarN2 = n(iN);
                                if (eVarN2 == null || eVarN2.isInRange(iU2)) {
                                    zq3.z(t, C(iY), Integer.valueOf(iU2));
                                    V(t, iB, iN);
                                } else {
                                    objM = j0.D(iB, iU2, objM, m0Var);
                                }
                                break;
                            case 64:
                                zq3.z(t, C(iY), Integer.valueOf(h0Var.K()));
                                V(t, iB, iN);
                                break;
                            case 65:
                                zq3.z(t, C(iY), Long.valueOf(h0Var.m()));
                                V(t, iB, iN);
                                break;
                            case 66:
                                zq3.z(t, C(iY), Integer.valueOf(h0Var.w()));
                                V(t, iB, iN);
                                break;
                            case 67:
                                zq3.z(t, C(iY), Long.valueOf(h0Var.x()));
                                V(t, iB, iN);
                                break;
                            case 68:
                                zq3.z(t, C(iY), h0Var.o(p(iN), kVar));
                                V(t, iB, iN);
                                break;
                            default:
                                if (objM == null) {
                                    objM = m0Var.m();
                                }
                                if (!m0Var.l(objM, h0Var)) {
                                    for (int i = this.k; i < this.l; i++) {
                                        objM = m(t, this.j[i], objM, m0Var);
                                    }
                                    if (objM != null) {
                                        m0Var.n(t, objM);
                                        return;
                                    }
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        m0Var.p();
                        if (objM == null) {
                            objM = m0Var.f(t);
                        }
                        if (!m0Var.l(objM, h0Var)) {
                            for (int i2 = this.k; i2 < this.l; i2++) {
                                objM = m(t, this.j[i2], objM, m0Var);
                            }
                            if (objM != null) {
                                m0Var.n(t, objM);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (iB == Integer.MAX_VALUE) {
                        for (int i3 = this.k; i3 < this.l; i3++) {
                            objM = m(t, this.j[i3], objM, m0Var);
                        }
                        if (objM != null) {
                            m0Var.n(t, objM);
                            return;
                        }
                        return;
                    }
                    Object objB = !this.f ? null : lVar.b(kVar, this.e, iB);
                    if (objB != null) {
                        if (objD == null) {
                            objD = lVar.d(t);
                        }
                        objM = lVar.g(h0Var, objB, kVar, objD, objM, m0Var);
                    } else {
                        m0Var.p();
                        if (objM == null) {
                            objM = m0Var.f(t);
                        }
                        if (!m0Var.l(objM, h0Var)) {
                            for (int i4 = this.k; i4 < this.l; i4++) {
                                objM = m(t, this.j[i4], objM, m0Var);
                            }
                            if (objM != null) {
                                m0Var.n(t, objM);
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                for (int i5 = this.k; i5 < this.l; i5++) {
                    objM = m(t, this.j[i5], objM, m0Var);
                }
                if (objM != null) {
                    m0Var.n(t, objM);
                }
                throw th;
            }
        }
    }

    public final <K, V> void x(Object obj, int i, Object obj2, k kVar, h0 h0Var) {
        long jY = Y(i) & 1048575;
        Object objP = zq3.p(obj, jY);
        if (objP == null) {
            objP = this.q.g();
            zq3.z(obj, jY, objP);
        } else if (this.q.j(objP)) {
            Object objG = this.q.g();
            this.q.d(objG, objP);
            zq3.z(obj, jY, objG);
            objP = objG;
        }
        h0Var.E(this.q.h(objP), this.q.f(obj2), kVar);
    }

    public final void y(T t, T t2, int i) {
        long jY = Y(i) & 1048575;
        if (t(t2, i)) {
            Object objP = zq3.p(t, jY);
            Object objP2 = zq3.p(t2, jY);
            if (objP != null && objP2 != null) {
                zq3.z(t, jY, r.c(objP, objP2));
                U(t, i);
            } else if (objP2 != null) {
                zq3.z(t, jY, objP2);
                U(t, i);
            }
        }
    }

    public final void z(T t, T t2, int i) {
        int iY = Y(i);
        int i2 = this.a[i];
        long j = iY & 1048575;
        if (u(t2, i2, i)) {
            Object objP = zq3.p(t, j);
            Object objP2 = zq3.p(t2, j);
            if (objP != null && objP2 != null) {
                zq3.z(t, j, r.c(objP, objP2));
                V(t, i2, i);
            } else if (objP2 != null) {
                zq3.z(t, j, objP2);
                V(t, i2, i);
            }
        }
    }
}
