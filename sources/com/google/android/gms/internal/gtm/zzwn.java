package com.google.android.gms.internal.gtm;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.h0;
import defpackage.i0;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzwn<T> implements zzwx<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzxy.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzwk zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzvy zzn;
    private final zzxo<?, ?> zzo;
    private final zzuk<?> zzp;
    private final zzwq zzq;
    private final zzwf zzr;

    /* JADX WARN: Multi-variable type inference failed */
    private zzwn(int[] iArr, int[] iArr2, Object[] objArr, int i, int i2, zzwk zzwkVar, boolean z, boolean z2, int[] iArr3, int i3, int i4, zzwq zzwqVar, zzvy zzvyVar, zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwf zzwfVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i;
        this.zzi = i2 instanceof zzuz;
        this.zzj = zzwkVar;
        boolean z3 = false;
        if (zzxoVar != 0 && zzxoVar.zzi(i2)) {
            z3 = true;
        }
        this.zzh = z3;
        this.zzk = z2;
        this.zzl = iArr3;
        this.zzm = i3;
        this.zzq = i4;
        this.zzn = zzwqVar;
        this.zzo = zzvyVar;
        this.zzp = zzxoVar;
        this.zzg = i2;
        this.zzr = zzukVar;
    }

    private final int zzA(int i, int i2) {
        int length = (this.zzc.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.zzc[i4];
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

    private static int zzB(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzC(int i) {
        return this.zzc[i + 1];
    }

    private static <T> long zzD(T t, long j) {
        return ((Long) zzxy.zzf(t, j)).longValue();
    }

    private final zzvd zzE(int i) {
        int i2 = i / 3;
        return (zzvd) this.zzd[i2 + i2 + 1];
    }

    private final zzwx zzF(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzwx zzwxVar = (zzwx) this.zzd[i3];
        if (zzwxVar != null) {
            return zzwxVar;
        }
        zzwx<T> zzwxVarZzb = zzwt.zza().zzb((Class) this.zzd[i3 + 1]);
        this.zzd[i3] = zzwxVarZzb;
        return zzwxVarZzb;
    }

    private final <UT, UB> UB zzG(Object obj, int i, UB ub, zzxo<UT, UB> zzxoVar) {
        int i2 = this.zzc[i];
        Object objZzf = zzxy.zzf(obj, zzC(i) & 1048575);
        if (objZzf == null || zzE(i) == null) {
            return ub;
        }
        throw null;
    }

    private final Object zzH(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private static Field zzI(Class<?> cls, String str) {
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
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(string).length());
            i0.d(sb, "Field ", str, " for ", name);
            throw new RuntimeException(h0.a(sb, " not found. Known fields are ", string));
        }
    }

    private final void zzJ(T t, T t2, int i) {
        long jZzC = zzC(i) & 1048575;
        if (zzQ(t2, i)) {
            Object objZzf = zzxy.zzf(t, jZzC);
            Object objZzf2 = zzxy.zzf(t2, jZzC);
            if (objZzf != null && objZzf2 != null) {
                zzxy.zzs(t, jZzC, zzvi.zzg(objZzf, objZzf2));
                zzM(t, i);
            } else if (objZzf2 != null) {
                zzxy.zzs(t, jZzC, objZzf2);
                zzM(t, i);
            }
        }
    }

    private final void zzK(T t, T t2, int i) {
        int iZzC = zzC(i);
        int i2 = this.zzc[i];
        long j = iZzC & 1048575;
        if (zzT(t2, i2, i)) {
            Object objZzf = zzT(t, i2, i) ? zzxy.zzf(t, j) : null;
            Object objZzf2 = zzxy.zzf(t2, j);
            if (objZzf != null && objZzf2 != null) {
                zzxy.zzs(t, j, zzvi.zzg(objZzf, objZzf2));
                zzN(t, i2, i);
            } else if (objZzf2 != null) {
                zzxy.zzs(t, j, objZzf2);
                zzN(t, i2, i);
            }
        }
    }

    private final void zzL(Object obj, int i, zzww zzwwVar) {
        if (zzP(i)) {
            zzxy.zzs(obj, i & 1048575, zzwwVar.zzx());
        } else if (this.zzi) {
            zzxy.zzs(obj, i & 1048575, zzwwVar.zzv());
        } else {
            zzxy.zzs(obj, i & 1048575, zzwwVar.zzq());
        }
    }

    private final void zzM(T t, int i) {
        int iZzz = zzz(i);
        long j = 1048575 & iZzz;
        if (j == 1048575) {
            return;
        }
        zzxy.zzq(t, j, (1 << (iZzz >>> 20)) | zzxy.zzc(t, j));
    }

    private final void zzN(T t, int i, int i2) {
        zzxy.zzq(t, zzz(i2) & 1048575, i);
    }

    private final boolean zzO(T t, T t2, int i) {
        return zzQ(t, i) == zzQ(t2, i);
    }

    private static boolean zzP(int i) {
        return (i & 536870912) != 0;
    }

    private final boolean zzQ(T t, int i) {
        int iZzz = zzz(i);
        long j = iZzz & 1048575;
        if (j != 1048575) {
            return (zzxy.zzc(t, j) & (1 << (iZzz >>> 20))) != 0;
        }
        int iZzC = zzC(i);
        long j2 = iZzC & 1048575;
        switch (zzB(iZzC)) {
            case 0:
                return zzxy.zza(t, j2) != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            case 1:
                return zzxy.zzb(t, j2) != 0.0f;
            case 2:
                return zzxy.zzd(t, j2) != 0;
            case 3:
                return zzxy.zzd(t, j2) != 0;
            case 4:
                return zzxy.zzc(t, j2) != 0;
            case 5:
                return zzxy.zzd(t, j2) != 0;
            case 6:
                return zzxy.zzc(t, j2) != 0;
            case 7:
                return zzxy.zzw(t, j2);
            case 8:
                Object objZzf = zzxy.zzf(t, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zztd) {
                    return !zztd.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzxy.zzf(t, j2) != null;
            case 10:
                return !zztd.zzb.equals(zzxy.zzf(t, j2));
            case 11:
                return zzxy.zzc(t, j2) != 0;
            case 12:
                return zzxy.zzc(t, j2) != 0;
            case 13:
                return zzxy.zzc(t, j2) != 0;
            case 14:
                return zzxy.zzd(t, j2) != 0;
            case 15:
                return zzxy.zzc(t, j2) != 0;
            case 16:
                return zzxy.zzd(t, j2) != 0;
            case 17:
                return zzxy.zzf(t, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzR(T t, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzQ(t, i) : (i3 & i4) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzS(Object obj, int i, zzwx zzwxVar) {
        return zzwxVar.zzk(zzxy.zzf(obj, i & 1048575));
    }

    private final boolean zzT(T t, int i, int i2) {
        return zzxy.zzc(t, (long) (zzz(i2) & 1048575)) == i;
    }

    private static <T> boolean zzU(T t, long j) {
        return ((Boolean) zzxy.zzf(t, j)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzV(T r18, com.google.android.gms.internal.gtm.zztp r19) {
        /*
            Method dump skipped, instruction units count: 1344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwn.zzV(java.lang.Object, com.google.android.gms.internal.gtm.zztp):void");
    }

    private final <K, V> void zzW(zztp zztpVar, int i, Object obj, int i2) {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzX(int i, Object obj, zztp zztpVar) {
        if (obj instanceof String) {
            zztpVar.zzG(i, (String) obj);
        } else {
            zztpVar.zzd(i, (zztd) obj);
        }
    }

    public static zzxp zzd(Object obj) {
        zzuz zzuzVar = (zzuz) obj;
        zzxp zzxpVar = zzuzVar.zzc;
        if (zzxpVar != zzxp.zzc()) {
            return zzxpVar;
        }
        zzxp zzxpVarZze = zzxp.zze();
        zzuzVar.zzc = zzxpVarZze;
        return zzxpVarZze;
    }

    public static <T> zzwn<T> zzl(Class<T> cls, zzwh zzwhVar, zzwq zzwqVar, zzvy zzvyVar, zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwf zzwfVar) {
        if (zzwhVar instanceof zzwv) {
            return zzm((zzwv) zzwhVar, zzwqVar, zzvyVar, zzxoVar, zzukVar, zzwfVar);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0378  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T> com.google.android.gms.internal.gtm.zzwn<T> zzm(com.google.android.gms.internal.gtm.zzwv r33, com.google.android.gms.internal.gtm.zzwq r34, com.google.android.gms.internal.gtm.zzvy r35, com.google.android.gms.internal.gtm.zzxo<?, ?> r36, com.google.android.gms.internal.gtm.zzuk<?> r37, com.google.android.gms.internal.gtm.zzwf r38) {
        /*
            Method dump skipped, instruction units count: 1016
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwn.zzm(com.google.android.gms.internal.gtm.zzwv, com.google.android.gms.internal.gtm.zzwq, com.google.android.gms.internal.gtm.zzvy, com.google.android.gms.internal.gtm.zzxo, com.google.android.gms.internal.gtm.zzuk, com.google.android.gms.internal.gtm.zzwf):com.google.android.gms.internal.gtm.zzwn");
    }

    private static <T> double zzo(T t, long j) {
        return ((Double) zzxy.zzf(t, j)).doubleValue();
    }

    private static <T> float zzp(T t, long j) {
        return ((Float) zzxy.zzf(t, j)).floatValue();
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
    private final int zzq(T t) {
        int i;
        int iZzD;
        int iZzD2;
        int iZzD3;
        int iZzE;
        int iZzD4;
        int iZzx;
        int iZzD5;
        int iZzD6;
        int iZzd;
        int iZzD7;
        int iZzo;
        int iZzi;
        int iZzC;
        int iZzD8;
        int i2;
        Unsafe unsafe = zzb;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        for (int i6 = 0; i6 < this.zzc.length; i6 += 3) {
            int iZzC2 = zzC(i6);
            int i7 = this.zzc[i6];
            int iZzB = zzB(iZzC2);
            if (iZzB <= 17) {
                int i8 = this.zzc[i6 + 2];
                int i9 = i8 & 1048575;
                i = 1 << (i8 >>> 20);
                if (i9 != i5) {
                    i4 = unsafe.getInt(t, i9);
                    i5 = i9;
                }
            } else {
                i = 0;
            }
            long j = iZzC2 & 1048575;
            switch (iZzB) {
                case 0:
                    if ((i4 & i) != 0) {
                        iZzD = zzto.zzD(i7 << 3);
                        iZzo = iZzD + 8;
                        i3 += iZzo;
                    }
                    break;
                case 1:
                    if ((i4 & i) != 0) {
                        iZzD2 = zzto.zzD(i7 << 3);
                        iZzo = iZzD2 + 4;
                        i3 += iZzo;
                    }
                    break;
                case 2:
                    if ((i4 & i) != 0) {
                        long j2 = unsafe.getLong(t, j);
                        iZzD3 = zzto.zzD(i7 << 3);
                        iZzE = zzto.zzE(j2);
                        i3 = iZzE + iZzD3 + i3;
                    }
                    break;
                case 3:
                    if ((i4 & i) != 0) {
                        long j3 = unsafe.getLong(t, j);
                        iZzD3 = zzto.zzD(i7 << 3);
                        iZzE = zzto.zzE(j3);
                        i3 = iZzE + iZzD3 + i3;
                    }
                    break;
                case 4:
                    if ((i4 & i) != 0) {
                        int i10 = unsafe.getInt(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzx(i10);
                        iZzo = iZzx + iZzD4;
                        i3 += iZzo;
                    }
                    break;
                case 5:
                    if ((i4 & i) != 0) {
                        iZzD = zzto.zzD(i7 << 3);
                        iZzo = iZzD + 8;
                        i3 += iZzo;
                    }
                    break;
                case 6:
                    if ((i4 & i) != 0) {
                        iZzD2 = zzto.zzD(i7 << 3);
                        iZzo = iZzD2 + 4;
                        i3 += iZzo;
                    }
                    break;
                case 7:
                    if ((i4 & i) != 0) {
                        iZzD5 = zzto.zzD(i7 << 3);
                        iZzo = iZzD5 + 1;
                        i3 += iZzo;
                    }
                    break;
                case 8:
                    if ((i4 & i) != 0) {
                        Object object = unsafe.getObject(t, j);
                        if (object instanceof zztd) {
                            iZzD6 = zzto.zzD(i7 << 3);
                            iZzd = ((zztd) object).zzd();
                            iZzD7 = zzto.zzD(iZzd);
                            i2 = iZzD7 + iZzd + iZzD6;
                            i3 += i2;
                        } else {
                            iZzD4 = zzto.zzD(i7 << 3);
                            iZzx = zzto.zzB((String) object);
                            iZzo = iZzx + iZzD4;
                            i3 += iZzo;
                        }
                    }
                    break;
                case 9:
                    if ((i4 & i) != 0) {
                        iZzo = zzwz.zzo(i7, unsafe.getObject(t, j), zzF(i6));
                        i3 += iZzo;
                    }
                    break;
                case 10:
                    if ((i4 & i) != 0) {
                        zztd zztdVar = (zztd) unsafe.getObject(t, j);
                        iZzD6 = zzto.zzD(i7 << 3);
                        iZzd = zztdVar.zzd();
                        iZzD7 = zzto.zzD(iZzd);
                        i2 = iZzD7 + iZzd + iZzD6;
                        i3 += i2;
                    }
                    break;
                case 11:
                    if ((i4 & i) != 0) {
                        int i11 = unsafe.getInt(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzD(i11);
                        iZzo = iZzx + iZzD4;
                        i3 += iZzo;
                    }
                    break;
                case 12:
                    if ((i4 & i) != 0) {
                        int i12 = unsafe.getInt(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzx(i12);
                        iZzo = iZzx + iZzD4;
                        i3 += iZzo;
                    }
                    break;
                case 13:
                    if ((i4 & i) != 0) {
                        iZzD2 = zzto.zzD(i7 << 3);
                        iZzo = iZzD2 + 4;
                        i3 += iZzo;
                    }
                    break;
                case 14:
                    if ((i4 & i) != 0) {
                        iZzD = zzto.zzD(i7 << 3);
                        iZzo = iZzD + 8;
                        i3 += iZzo;
                    }
                    break;
                case 15:
                    if ((i4 & i) != 0) {
                        int i13 = unsafe.getInt(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzD((i13 >> 31) ^ (i13 + i13));
                        iZzo = iZzx + iZzD4;
                        i3 += iZzo;
                    }
                    break;
                case 16:
                    if ((i4 & i) != 0) {
                        long j4 = unsafe.getLong(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzE((j4 >> 63) ^ (j4 + j4));
                        iZzo = iZzx + iZzD4;
                        i3 += iZzo;
                    }
                    break;
                case 17:
                    if ((i4 & i) != 0) {
                        iZzo = zzto.zzv(i7, (zzwk) unsafe.getObject(t, j), zzF(i6));
                        i3 += iZzo;
                    }
                    break;
                case 18:
                    iZzo = zzwz.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 19:
                    iZzo = zzwz.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 20:
                    iZzo = zzwz.zzm(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 21:
                    iZzo = zzwz.zzx(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 22:
                    iZzo = zzwz.zzk(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 23:
                    iZzo = zzwz.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 24:
                    iZzo = zzwz.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 25:
                    iZzo = zzwz.zza(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 26:
                    iZzo = zzwz.zzu(i7, (List) unsafe.getObject(t, j));
                    i3 += iZzo;
                    break;
                case 27:
                    iZzo = zzwz.zzp(i7, (List) unsafe.getObject(t, j), zzF(i6));
                    i3 += iZzo;
                    break;
                case 28:
                    iZzo = zzwz.zzc(i7, (List) unsafe.getObject(t, j));
                    i3 += iZzo;
                    break;
                case 29:
                    iZzo = zzwz.zzv(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 30:
                    iZzo = zzwz.zzd(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 31:
                    iZzo = zzwz.zzf(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 32:
                    iZzo = zzwz.zzh(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 33:
                    iZzo = zzwz.zzq(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 34:
                    iZzo = zzwz.zzs(i7, (List) unsafe.getObject(t, j), false);
                    i3 += iZzo;
                    break;
                case 35:
                    iZzi = zzwz.zzi((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 36:
                    iZzi = zzwz.zzg((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 37:
                    iZzi = zzwz.zzn((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 38:
                    iZzi = zzwz.zzy((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 39:
                    iZzi = zzwz.zzl((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 40:
                    iZzi = zzwz.zzi((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 41:
                    iZzi = zzwz.zzg((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 42:
                    iZzi = zzwz.zzb((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 43:
                    iZzi = zzwz.zzw((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 44:
                    iZzi = zzwz.zze((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 45:
                    iZzi = zzwz.zzg((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 46:
                    iZzi = zzwz.zzi((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 47:
                    iZzi = zzwz.zzr((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 48:
                    iZzi = zzwz.zzt((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i7);
                        iZzD8 = zzto.zzD(iZzi);
                        i2 = iZzD8 + iZzC + iZzi;
                        i3 += i2;
                    }
                    break;
                case 49:
                    iZzo = zzwz.zzj(i7, (List) unsafe.getObject(t, j), zzF(i6));
                    i3 += iZzo;
                    break;
                case 50:
                    zzwf.zza(i7, unsafe.getObject(t, j), zzH(i6));
                    break;
                case 51:
                    if (zzT(t, i7, i6)) {
                        iZzD = zzto.zzD(i7 << 3);
                        iZzo = iZzD + 8;
                        i3 += iZzo;
                    }
                    break;
                case 52:
                    if (zzT(t, i7, i6)) {
                        iZzD2 = zzto.zzD(i7 << 3);
                        iZzo = iZzD2 + 4;
                        i3 += iZzo;
                    }
                    break;
                case 53:
                    if (zzT(t, i7, i6)) {
                        long jZzD = zzD(t, j);
                        iZzD3 = zzto.zzD(i7 << 3);
                        iZzE = zzto.zzE(jZzD);
                        i3 = iZzE + iZzD3 + i3;
                    }
                    break;
                case 54:
                    if (zzT(t, i7, i6)) {
                        long jZzD2 = zzD(t, j);
                        iZzD3 = zzto.zzD(i7 << 3);
                        iZzE = zzto.zzE(jZzD2);
                        i3 = iZzE + iZzD3 + i3;
                    }
                    break;
                case 55:
                    if (zzT(t, i7, i6)) {
                        int iZzs = zzs(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzx(iZzs);
                        iZzo = iZzx + iZzD4;
                        i3 += iZzo;
                    }
                    break;
                case 56:
                    if (zzT(t, i7, i6)) {
                        iZzD = zzto.zzD(i7 << 3);
                        iZzo = iZzD + 8;
                        i3 += iZzo;
                    }
                    break;
                case 57:
                    if (zzT(t, i7, i6)) {
                        iZzD2 = zzto.zzD(i7 << 3);
                        iZzo = iZzD2 + 4;
                        i3 += iZzo;
                    }
                    break;
                case 58:
                    if (zzT(t, i7, i6)) {
                        iZzD5 = zzto.zzD(i7 << 3);
                        iZzo = iZzD5 + 1;
                        i3 += iZzo;
                    }
                    break;
                case 59:
                    if (zzT(t, i7, i6)) {
                        Object object2 = unsafe.getObject(t, j);
                        if (object2 instanceof zztd) {
                            iZzD6 = zzto.zzD(i7 << 3);
                            iZzd = ((zztd) object2).zzd();
                            iZzD7 = zzto.zzD(iZzd);
                            i2 = iZzD7 + iZzd + iZzD6;
                            i3 += i2;
                        } else {
                            iZzD4 = zzto.zzD(i7 << 3);
                            iZzx = zzto.zzB((String) object2);
                            iZzo = iZzx + iZzD4;
                            i3 += iZzo;
                        }
                    }
                    break;
                case 60:
                    if (zzT(t, i7, i6)) {
                        iZzo = zzwz.zzo(i7, unsafe.getObject(t, j), zzF(i6));
                        i3 += iZzo;
                    }
                    break;
                case 61:
                    if (zzT(t, i7, i6)) {
                        zztd zztdVar2 = (zztd) unsafe.getObject(t, j);
                        iZzD6 = zzto.zzD(i7 << 3);
                        iZzd = zztdVar2.zzd();
                        iZzD7 = zzto.zzD(iZzd);
                        i2 = iZzD7 + iZzd + iZzD6;
                        i3 += i2;
                    }
                    break;
                case 62:
                    if (zzT(t, i7, i6)) {
                        int iZzs2 = zzs(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzD(iZzs2);
                        iZzo = iZzx + iZzD4;
                        i3 += iZzo;
                    }
                    break;
                case 63:
                    if (zzT(t, i7, i6)) {
                        int iZzs3 = zzs(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzx(iZzs3);
                        iZzo = iZzx + iZzD4;
                        i3 += iZzo;
                    }
                    break;
                case 64:
                    if (zzT(t, i7, i6)) {
                        iZzD2 = zzto.zzD(i7 << 3);
                        iZzo = iZzD2 + 4;
                        i3 += iZzo;
                    }
                    break;
                case 65:
                    if (zzT(t, i7, i6)) {
                        iZzD = zzto.zzD(i7 << 3);
                        iZzo = iZzD + 8;
                        i3 += iZzo;
                    }
                    break;
                case 66:
                    if (zzT(t, i7, i6)) {
                        int iZzs4 = zzs(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzD((iZzs4 >> 31) ^ (iZzs4 + iZzs4));
                        iZzo = iZzx + iZzD4;
                        i3 += iZzo;
                    }
                    break;
                case 67:
                    if (zzT(t, i7, i6)) {
                        long jZzD3 = zzD(t, j);
                        iZzD4 = zzto.zzD(i7 << 3);
                        iZzx = zzto.zzE((jZzD3 >> 63) ^ (jZzD3 + jZzD3));
                        iZzo = iZzx + iZzD4;
                        i3 += iZzo;
                    }
                    break;
                case 68:
                    if (zzT(t, i7, i6)) {
                        iZzo = zzto.zzv(i7, (zzwk) unsafe.getObject(t, j), zzF(i6));
                        i3 += iZzo;
                    }
                    break;
            }
        }
        zzxo<?, ?> zzxoVar = this.zzo;
        int iZza = i3 + zzxoVar.zza(zzxoVar.zzd(t));
        if (!this.zzh) {
            return iZza;
        }
        zzuo<T> zzuoVarZzb = this.zzp.zzb(t);
        int iZza2 = 0;
        for (int i14 = 0; i14 < zzuoVarZzb.zza.zzb(); i14++) {
            Map.Entry entryZzg = zzuoVarZzb.zza.zzg(i14);
            iZza2 += zzuo.zza((zzun) entryZzg.getKey(), entryZzg.getValue());
        }
        for (Map.Entry entry : zzuoVarZzb.zza.zzc()) {
            iZza2 += zzuo.zza((zzun) entry.getKey(), entry.getValue());
        }
        return iZza + iZza2;
    }

    private final int zzr(T t) {
        int iZzD;
        int iZzD2;
        int iZzD3;
        int iZzE;
        int iZzD4;
        int iZzx;
        int iZzD5;
        int iZzD6;
        int iZzd;
        int iZzD7;
        int iZzo;
        int iZzi;
        int iZzC;
        int iZzD8;
        int i;
        Unsafe unsafe = zzb;
        int i2 = 0;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzC2 = zzC(i3);
            int iZzB = zzB(iZzC2);
            int i4 = this.zzc[i3];
            long j = iZzC2 & 1048575;
            if (iZzB >= zzup.zzJ.zza() && iZzB <= zzup.zzW.zza()) {
                int i5 = this.zzc[i3 + 2];
            }
            switch (iZzB) {
                case 0:
                    if (zzQ(t, i3)) {
                        iZzD = zzto.zzD(i4 << 3);
                        iZzo = iZzD + 8;
                        i2 += iZzo;
                    }
                    break;
                case 1:
                    if (zzQ(t, i3)) {
                        iZzD2 = zzto.zzD(i4 << 3);
                        iZzo = iZzD2 + 4;
                        i2 += iZzo;
                    }
                    break;
                case 2:
                    if (zzQ(t, i3)) {
                        long jZzd = zzxy.zzd(t, j);
                        iZzD3 = zzto.zzD(i4 << 3);
                        iZzE = zzto.zzE(jZzd);
                        iZzo = iZzE + iZzD3;
                        i2 += iZzo;
                    }
                    break;
                case 3:
                    if (zzQ(t, i3)) {
                        long jZzd2 = zzxy.zzd(t, j);
                        iZzD3 = zzto.zzD(i4 << 3);
                        iZzE = zzto.zzE(jZzd2);
                        iZzo = iZzE + iZzD3;
                        i2 += iZzo;
                    }
                    break;
                case 4:
                    if (zzQ(t, i3)) {
                        int iZzc = zzxy.zzc(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzx(iZzc);
                        iZzo = iZzx + iZzD4;
                        i2 += iZzo;
                    }
                    break;
                case 5:
                    if (zzQ(t, i3)) {
                        iZzD = zzto.zzD(i4 << 3);
                        iZzo = iZzD + 8;
                        i2 += iZzo;
                    }
                    break;
                case 6:
                    if (zzQ(t, i3)) {
                        iZzD2 = zzto.zzD(i4 << 3);
                        iZzo = iZzD2 + 4;
                        i2 += iZzo;
                    }
                    break;
                case 7:
                    if (zzQ(t, i3)) {
                        iZzD5 = zzto.zzD(i4 << 3);
                        iZzo = iZzD5 + 1;
                        i2 += iZzo;
                    }
                    break;
                case 8:
                    if (zzQ(t, i3)) {
                        Object objZzf = zzxy.zzf(t, j);
                        if (objZzf instanceof zztd) {
                            iZzD6 = zzto.zzD(i4 << 3);
                            iZzd = ((zztd) objZzf).zzd();
                            iZzD7 = zzto.zzD(iZzd);
                            i = iZzD7 + iZzd + iZzD6;
                            i2 += i;
                        } else {
                            iZzD4 = zzto.zzD(i4 << 3);
                            iZzx = zzto.zzB((String) objZzf);
                            iZzo = iZzx + iZzD4;
                            i2 += iZzo;
                        }
                    }
                    break;
                case 9:
                    if (zzQ(t, i3)) {
                        iZzo = zzwz.zzo(i4, zzxy.zzf(t, j), zzF(i3));
                        i2 += iZzo;
                    }
                    break;
                case 10:
                    if (zzQ(t, i3)) {
                        zztd zztdVar = (zztd) zzxy.zzf(t, j);
                        iZzD6 = zzto.zzD(i4 << 3);
                        iZzd = zztdVar.zzd();
                        iZzD7 = zzto.zzD(iZzd);
                        i = iZzD7 + iZzd + iZzD6;
                        i2 += i;
                    }
                    break;
                case 11:
                    if (zzQ(t, i3)) {
                        int iZzc2 = zzxy.zzc(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzD(iZzc2);
                        iZzo = iZzx + iZzD4;
                        i2 += iZzo;
                    }
                    break;
                case 12:
                    if (zzQ(t, i3)) {
                        int iZzc3 = zzxy.zzc(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzx(iZzc3);
                        iZzo = iZzx + iZzD4;
                        i2 += iZzo;
                    }
                    break;
                case 13:
                    if (zzQ(t, i3)) {
                        iZzD2 = zzto.zzD(i4 << 3);
                        iZzo = iZzD2 + 4;
                        i2 += iZzo;
                    }
                    break;
                case 14:
                    if (zzQ(t, i3)) {
                        iZzD = zzto.zzD(i4 << 3);
                        iZzo = iZzD + 8;
                        i2 += iZzo;
                    }
                    break;
                case 15:
                    if (zzQ(t, i3)) {
                        int iZzc4 = zzxy.zzc(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzD((iZzc4 >> 31) ^ (iZzc4 + iZzc4));
                        iZzo = iZzx + iZzD4;
                        i2 += iZzo;
                    }
                    break;
                case 16:
                    if (zzQ(t, i3)) {
                        long jZzd3 = zzxy.zzd(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzE((jZzd3 >> 63) ^ (jZzd3 + jZzd3));
                        iZzo = iZzx + iZzD4;
                        i2 += iZzo;
                    }
                    break;
                case 17:
                    if (zzQ(t, i3)) {
                        iZzo = zzto.zzv(i4, (zzwk) zzxy.zzf(t, j), zzF(i3));
                        i2 += iZzo;
                    }
                    break;
                case 18:
                    iZzo = zzwz.zzh(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 19:
                    iZzo = zzwz.zzf(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 20:
                    iZzo = zzwz.zzm(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 21:
                    iZzo = zzwz.zzx(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 22:
                    iZzo = zzwz.zzk(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 23:
                    iZzo = zzwz.zzh(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 24:
                    iZzo = zzwz.zzf(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 25:
                    iZzo = zzwz.zza(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 26:
                    iZzo = zzwz.zzu(i4, (List) zzxy.zzf(t, j));
                    i2 += iZzo;
                    break;
                case 27:
                    iZzo = zzwz.zzp(i4, (List) zzxy.zzf(t, j), zzF(i3));
                    i2 += iZzo;
                    break;
                case 28:
                    iZzo = zzwz.zzc(i4, (List) zzxy.zzf(t, j));
                    i2 += iZzo;
                    break;
                case 29:
                    iZzo = zzwz.zzv(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 30:
                    iZzo = zzwz.zzd(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 31:
                    iZzo = zzwz.zzf(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 32:
                    iZzo = zzwz.zzh(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 33:
                    iZzo = zzwz.zzq(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 34:
                    iZzo = zzwz.zzs(i4, (List) zzxy.zzf(t, j), false);
                    i2 += iZzo;
                    break;
                case 35:
                    iZzi = zzwz.zzi((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 36:
                    iZzi = zzwz.zzg((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 37:
                    iZzi = zzwz.zzn((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 38:
                    iZzi = zzwz.zzy((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 39:
                    iZzi = zzwz.zzl((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 40:
                    iZzi = zzwz.zzi((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 41:
                    iZzi = zzwz.zzg((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 42:
                    iZzi = zzwz.zzb((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 43:
                    iZzi = zzwz.zzw((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 44:
                    iZzi = zzwz.zze((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 45:
                    iZzi = zzwz.zzg((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 46:
                    iZzi = zzwz.zzi((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 47:
                    iZzi = zzwz.zzr((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 48:
                    iZzi = zzwz.zzt((List) unsafe.getObject(t, j));
                    if (iZzi > 0) {
                        iZzC = zzto.zzC(i4);
                        iZzD8 = zzto.zzD(iZzi);
                        i = iZzD8 + iZzC + iZzi;
                        i2 += i;
                    }
                    break;
                case 49:
                    iZzo = zzwz.zzj(i4, (List) zzxy.zzf(t, j), zzF(i3));
                    i2 += iZzo;
                    break;
                case 50:
                    zzwf.zza(i4, zzxy.zzf(t, j), zzH(i3));
                    break;
                case 51:
                    if (zzT(t, i4, i3)) {
                        iZzD = zzto.zzD(i4 << 3);
                        iZzo = iZzD + 8;
                        i2 += iZzo;
                    }
                    break;
                case 52:
                    if (zzT(t, i4, i3)) {
                        iZzD2 = zzto.zzD(i4 << 3);
                        iZzo = iZzD2 + 4;
                        i2 += iZzo;
                    }
                    break;
                case 53:
                    if (zzT(t, i4, i3)) {
                        long jZzD = zzD(t, j);
                        iZzD3 = zzto.zzD(i4 << 3);
                        iZzE = zzto.zzE(jZzD);
                        iZzo = iZzE + iZzD3;
                        i2 += iZzo;
                    }
                    break;
                case 54:
                    if (zzT(t, i4, i3)) {
                        long jZzD2 = zzD(t, j);
                        iZzD3 = zzto.zzD(i4 << 3);
                        iZzE = zzto.zzE(jZzD2);
                        iZzo = iZzE + iZzD3;
                        i2 += iZzo;
                    }
                    break;
                case 55:
                    if (zzT(t, i4, i3)) {
                        int iZzs = zzs(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzx(iZzs);
                        iZzo = iZzx + iZzD4;
                        i2 += iZzo;
                    }
                    break;
                case 56:
                    if (zzT(t, i4, i3)) {
                        iZzD = zzto.zzD(i4 << 3);
                        iZzo = iZzD + 8;
                        i2 += iZzo;
                    }
                    break;
                case 57:
                    if (zzT(t, i4, i3)) {
                        iZzD2 = zzto.zzD(i4 << 3);
                        iZzo = iZzD2 + 4;
                        i2 += iZzo;
                    }
                    break;
                case 58:
                    if (zzT(t, i4, i3)) {
                        iZzD5 = zzto.zzD(i4 << 3);
                        iZzo = iZzD5 + 1;
                        i2 += iZzo;
                    }
                    break;
                case 59:
                    if (zzT(t, i4, i3)) {
                        Object objZzf2 = zzxy.zzf(t, j);
                        if (objZzf2 instanceof zztd) {
                            iZzD6 = zzto.zzD(i4 << 3);
                            iZzd = ((zztd) objZzf2).zzd();
                            iZzD7 = zzto.zzD(iZzd);
                            i = iZzD7 + iZzd + iZzD6;
                            i2 += i;
                        } else {
                            iZzD4 = zzto.zzD(i4 << 3);
                            iZzx = zzto.zzB((String) objZzf2);
                            iZzo = iZzx + iZzD4;
                            i2 += iZzo;
                        }
                    }
                    break;
                case 60:
                    if (zzT(t, i4, i3)) {
                        iZzo = zzwz.zzo(i4, zzxy.zzf(t, j), zzF(i3));
                        i2 += iZzo;
                    }
                    break;
                case 61:
                    if (zzT(t, i4, i3)) {
                        zztd zztdVar2 = (zztd) zzxy.zzf(t, j);
                        iZzD6 = zzto.zzD(i4 << 3);
                        iZzd = zztdVar2.zzd();
                        iZzD7 = zzto.zzD(iZzd);
                        i = iZzD7 + iZzd + iZzD6;
                        i2 += i;
                    }
                    break;
                case 62:
                    if (zzT(t, i4, i3)) {
                        int iZzs2 = zzs(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzD(iZzs2);
                        iZzo = iZzx + iZzD4;
                        i2 += iZzo;
                    }
                    break;
                case 63:
                    if (zzT(t, i4, i3)) {
                        int iZzs3 = zzs(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzx(iZzs3);
                        iZzo = iZzx + iZzD4;
                        i2 += iZzo;
                    }
                    break;
                case 64:
                    if (zzT(t, i4, i3)) {
                        iZzD2 = zzto.zzD(i4 << 3);
                        iZzo = iZzD2 + 4;
                        i2 += iZzo;
                    }
                    break;
                case 65:
                    if (zzT(t, i4, i3)) {
                        iZzD = zzto.zzD(i4 << 3);
                        iZzo = iZzD + 8;
                        i2 += iZzo;
                    }
                    break;
                case 66:
                    if (zzT(t, i4, i3)) {
                        int iZzs4 = zzs(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzD((iZzs4 >> 31) ^ (iZzs4 + iZzs4));
                        iZzo = iZzx + iZzD4;
                        i2 += iZzo;
                    }
                    break;
                case 67:
                    if (zzT(t, i4, i3)) {
                        long jZzD3 = zzD(t, j);
                        iZzD4 = zzto.zzD(i4 << 3);
                        iZzx = zzto.zzE((jZzD3 >> 63) ^ (jZzD3 + jZzD3));
                        iZzo = iZzx + iZzD4;
                        i2 += iZzo;
                    }
                    break;
                case 68:
                    if (zzT(t, i4, i3)) {
                        iZzo = zzto.zzv(i4, (zzwk) zzxy.zzf(t, j), zzF(i3));
                        i2 += iZzo;
                    }
                    break;
            }
        }
        zzxo<?, ?> zzxoVar = this.zzo;
        return i2 + zzxoVar.zza(zzxoVar.zzd(t));
    }

    private static <T> int zzs(T t, long j) {
        return ((Integer) zzxy.zzf(t, j)).intValue();
    }

    private final <K, V> int zzt(T t, byte[] bArr, int i, int i2, int i3, long j, zzsl zzslVar) {
        Unsafe unsafe = zzb;
        Object objZzH = zzH(i3);
        Object object = unsafe.getObject(t, j);
        if (zzwf.zzb(object)) {
            zzwe<K, V> zzweVarZzb = zzwe.zza().zzb();
            zzwf.zzc(zzweVarZzb, object);
            unsafe.putObject(t, j, zzweVarZzb);
        }
        throw null;
    }

    private final int zzu(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, zzsl zzslVar) throws zzvk {
        Unsafe unsafe = zzb;
        long j2 = this.zzc[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Double.valueOf(Double.longBitsToDouble(zzsm.zzo(bArr, i))));
                unsafe.putInt(t, j2, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Float.valueOf(Float.intBitsToFloat(zzsm.zzb(bArr, i))));
                unsafe.putInt(t, j2, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iZzm = zzsm.zzm(bArr, i, zzslVar);
                unsafe.putObject(t, j, Long.valueOf(zzslVar.zzb));
                unsafe.putInt(t, j2, i4);
                return iZzm;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iZzj = zzsm.zzj(bArr, i, zzslVar);
                unsafe.putObject(t, j, Integer.valueOf(zzslVar.zza));
                unsafe.putInt(t, j2, i4);
                return iZzj;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(t, j, Long.valueOf(zzsm.zzo(bArr, i)));
                unsafe.putInt(t, j2, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(t, j, Integer.valueOf(zzsm.zzb(bArr, i)));
                unsafe.putInt(t, j2, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iZzm2 = zzsm.zzm(bArr, i, zzslVar);
                unsafe.putObject(t, j, Boolean.valueOf(zzslVar.zzb != 0));
                unsafe.putInt(t, j2, i4);
                return iZzm2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iZzj2 = zzsm.zzj(bArr, i, zzslVar);
                int i9 = zzslVar.zza;
                if (i9 == 0) {
                    unsafe.putObject(t, j, "");
                } else {
                    if ((i6 & 536870912) != 0 && !zzyd.zzf(bArr, iZzj2, iZzj2 + i9)) {
                        throw zzvk.zzd();
                    }
                    unsafe.putObject(t, j, new String(bArr, iZzj2, i9, zzvi.zza));
                    iZzj2 += i9;
                }
                unsafe.putInt(t, j2, i4);
                return iZzj2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iZzd = zzsm.zzd(zzF(i8), bArr, i, i2, zzslVar);
                Object object = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object == null) {
                    unsafe.putObject(t, j, zzslVar.zzc);
                } else {
                    unsafe.putObject(t, j, zzvi.zzg(object, zzslVar.zzc));
                }
                unsafe.putInt(t, j2, i4);
                return iZzd;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iZza = zzsm.zza(bArr, i, zzslVar);
                unsafe.putObject(t, j, zzslVar.zzc);
                unsafe.putInt(t, j2, i4);
                return iZza;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iZzj3 = zzsm.zzj(bArr, i, zzslVar);
                int i10 = zzslVar.zza;
                zzvd zzvdVarZzE = zzE(i8);
                if (zzvdVarZzE == null || zzvdVarZzE.zza(i10)) {
                    unsafe.putObject(t, j, Integer.valueOf(i10));
                    unsafe.putInt(t, j2, i4);
                } else {
                    zzd(t).zzh(i3, Long.valueOf(i10));
                }
                return iZzj3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iZzj4 = zzsm.zzj(bArr, i, zzslVar);
                unsafe.putObject(t, j, Integer.valueOf(zztj.zzs(zzslVar.zza)));
                unsafe.putInt(t, j2, i4);
                return iZzj4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iZzm3 = zzsm.zzm(bArr, i, zzslVar);
                unsafe.putObject(t, j, Long.valueOf(zztj.zzt(zzslVar.zzb)));
                unsafe.putInt(t, j2, i4);
                return iZzm3;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                int iZzc = zzsm.zzc(zzF(i8), bArr, i, i2, (i3 & (-8)) | 4, zzslVar);
                Object object2 = unsafe.getInt(t, j2) == i4 ? unsafe.getObject(t, j) : null;
                if (object2 == null) {
                    unsafe.putObject(t, j, zzslVar.zzc);
                } else {
                    unsafe.putObject(t, j, zzvi.zzg(object2, zzslVar.zzc));
                }
                unsafe.putInt(t, j2, i4);
                return iZzc;
            default:
                return i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x02a8, code lost:
    
        if (r0 != r15) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x02aa, code lost:
    
        r15 = r30;
        r14 = r31;
        r12 = r32;
        r13 = r34;
        r11 = r35;
        r2 = r19;
        r1 = r20;
        r6 = r24;
        r7 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02be, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02f1, code lost:
    
        if (r0 != r15) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0314, code lost:
    
        if (r0 != r15) goto L105;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0097. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final int zzv(T r31, byte[] r32, int r33, int r34, com.google.android.gms.internal.gtm.zzsl r35) throws com.google.android.gms.internal.gtm.zzvk {
        /*
            Method dump skipped, instruction units count: 898
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwn.zzv(java.lang.Object, byte[], int, int, com.google.android.gms.internal.gtm.zzsl):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int zzw(T t, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, zzsl zzslVar) throws zzvk {
        int i8;
        int i9;
        int i10;
        int i11;
        int iZzj;
        int iZzj2 = i;
        Unsafe unsafe = zzb;
        zzvh zzvhVarZzd = (zzvh) unsafe.getObject(t, j2);
        if (!zzvhVarZzd.zzc()) {
            int size = zzvhVarZzd.size();
            zzvhVarZzd = zzvhVarZzd.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(t, j2, zzvhVarZzd);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    zzug zzugVar = (zzug) zzvhVarZzd;
                    int iZzj3 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i12 = zzslVar.zza + iZzj3;
                    while (iZzj3 < i12) {
                        zzugVar.zze(Double.longBitsToDouble(zzsm.zzo(bArr, iZzj3)));
                        iZzj3 += 8;
                    }
                    if (iZzj3 == i12) {
                        return iZzj3;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 1) {
                    zzug zzugVar2 = (zzug) zzvhVarZzd;
                    zzugVar2.zze(Double.longBitsToDouble(zzsm.zzo(bArr, i)));
                    while (true) {
                        i8 = iZzj2 + 8;
                        if (i8 < i2) {
                            iZzj2 = zzsm.zzj(bArr, i8, zzslVar);
                            if (i3 == zzslVar.zza) {
                                zzugVar2.zze(Double.longBitsToDouble(zzsm.zzo(bArr, iZzj2)));
                            }
                        }
                    }
                    return i8;
                }
                return iZzj2;
            case 19:
            case 36:
                if (i5 == 2) {
                    zzuq zzuqVar = (zzuq) zzvhVarZzd;
                    int iZzj4 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i13 = zzslVar.zza + iZzj4;
                    while (iZzj4 < i13) {
                        zzuqVar.zze(Float.intBitsToFloat(zzsm.zzb(bArr, iZzj4)));
                        iZzj4 += 4;
                    }
                    if (iZzj4 == i13) {
                        return iZzj4;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 5) {
                    zzuq zzuqVar2 = (zzuq) zzvhVarZzd;
                    zzuqVar2.zze(Float.intBitsToFloat(zzsm.zzb(bArr, i)));
                    while (true) {
                        i9 = iZzj2 + 4;
                        if (i9 < i2) {
                            iZzj2 = zzsm.zzj(bArr, i9, zzslVar);
                            if (i3 == zzslVar.zza) {
                                zzuqVar2.zze(Float.intBitsToFloat(zzsm.zzb(bArr, iZzj2)));
                            }
                        }
                    }
                    return i9;
                }
                return iZzj2;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    zzvz zzvzVar = (zzvz) zzvhVarZzd;
                    int iZzj5 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i14 = zzslVar.zza + iZzj5;
                    while (iZzj5 < i14) {
                        iZzj5 = zzsm.zzm(bArr, iZzj5, zzslVar);
                        zzvzVar.zzf(zzslVar.zzb);
                    }
                    if (iZzj5 == i14) {
                        return iZzj5;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 0) {
                    zzvz zzvzVar2 = (zzvz) zzvhVarZzd;
                    int iZzm = zzsm.zzm(bArr, iZzj2, zzslVar);
                    zzvzVar2.zzf(zzslVar.zzb);
                    while (iZzm < i2) {
                        int iZzj6 = zzsm.zzj(bArr, iZzm, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzm;
                        }
                        iZzm = zzsm.zzm(bArr, iZzj6, zzslVar);
                        zzvzVar2.zzf(zzslVar.zzb);
                    }
                    return iZzm;
                }
                return iZzj2;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return zzsm.zzf(bArr, iZzj2, zzvhVarZzd, zzslVar);
                }
                if (i5 == 0) {
                    return zzsm.zzl(i3, bArr, i, i2, zzvhVarZzd, zzslVar);
                }
                return iZzj2;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    zzvz zzvzVar3 = (zzvz) zzvhVarZzd;
                    int iZzj7 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i15 = zzslVar.zza + iZzj7;
                    while (iZzj7 < i15) {
                        zzvzVar3.zzf(zzsm.zzo(bArr, iZzj7));
                        iZzj7 += 8;
                    }
                    if (iZzj7 == i15) {
                        return iZzj7;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 1) {
                    zzvz zzvzVar4 = (zzvz) zzvhVarZzd;
                    zzvzVar4.zzf(zzsm.zzo(bArr, i));
                    while (true) {
                        i10 = iZzj2 + 8;
                        if (i10 < i2) {
                            iZzj2 = zzsm.zzj(bArr, i10, zzslVar);
                            if (i3 == zzslVar.zza) {
                                zzvzVar4.zzf(zzsm.zzo(bArr, iZzj2));
                            }
                        }
                    }
                    return i10;
                }
                return iZzj2;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    zzva zzvaVar = (zzva) zzvhVarZzd;
                    int iZzj8 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i16 = zzslVar.zza + iZzj8;
                    while (iZzj8 < i16) {
                        zzvaVar.zzh(zzsm.zzb(bArr, iZzj8));
                        iZzj8 += 4;
                    }
                    if (iZzj8 == i16) {
                        return iZzj8;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 5) {
                    zzva zzvaVar2 = (zzva) zzvhVarZzd;
                    zzvaVar2.zzh(zzsm.zzb(bArr, i));
                    while (true) {
                        i11 = iZzj2 + 4;
                        if (i11 < i2) {
                            iZzj2 = zzsm.zzj(bArr, i11, zzslVar);
                            if (i3 == zzslVar.zza) {
                                zzvaVar2.zzh(zzsm.zzb(bArr, iZzj2));
                            }
                        }
                    }
                    return i11;
                }
                return iZzj2;
            case 25:
            case 42:
                if (i5 == 2) {
                    zzsr zzsrVar = (zzsr) zzvhVarZzd;
                    iZzj = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i17 = zzslVar.zza + iZzj;
                    while (iZzj < i17) {
                        iZzj = zzsm.zzm(bArr, iZzj, zzslVar);
                        zzsrVar.zze(zzslVar.zzb != 0);
                    }
                    if (iZzj != i17) {
                        throw zzvk.zzj();
                    }
                    return iZzj;
                }
                if (i5 == 0) {
                    zzsr zzsrVar2 = (zzsr) zzvhVarZzd;
                    int iZzm2 = zzsm.zzm(bArr, iZzj2, zzslVar);
                    zzsrVar2.zze(zzslVar.zzb != 0);
                    while (iZzm2 < i2) {
                        int iZzj9 = zzsm.zzj(bArr, iZzm2, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzm2;
                        }
                        iZzm2 = zzsm.zzm(bArr, iZzj9, zzslVar);
                        zzsrVar2.zze(zzslVar.zzb != 0);
                    }
                    return iZzm2;
                }
                return iZzj2;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        iZzj2 = zzsm.zzj(bArr, iZzj2, zzslVar);
                        int i18 = zzslVar.zza;
                        if (i18 < 0) {
                            throw zzvk.zzf();
                        }
                        if (i18 == 0) {
                            zzvhVarZzd.add("");
                        } else {
                            zzvhVarZzd.add(new String(bArr, iZzj2, i18, zzvi.zza));
                            iZzj2 += i18;
                        }
                        while (iZzj2 < i2) {
                            int iZzj10 = zzsm.zzj(bArr, iZzj2, zzslVar);
                            if (i3 == zzslVar.zza) {
                                iZzj2 = zzsm.zzj(bArr, iZzj10, zzslVar);
                                int i19 = zzslVar.zza;
                                if (i19 < 0) {
                                    throw zzvk.zzf();
                                }
                                if (i19 == 0) {
                                    zzvhVarZzd.add("");
                                } else {
                                    zzvhVarZzd.add(new String(bArr, iZzj2, i19, zzvi.zza));
                                    iZzj2 += i19;
                                }
                            }
                        }
                    } else {
                        iZzj2 = zzsm.zzj(bArr, iZzj2, zzslVar);
                        int i20 = zzslVar.zza;
                        if (i20 < 0) {
                            throw zzvk.zzf();
                        }
                        if (i20 == 0) {
                            zzvhVarZzd.add("");
                        } else {
                            int i21 = iZzj2 + i20;
                            if (!zzyd.zzf(bArr, iZzj2, i21)) {
                                throw zzvk.zzd();
                            }
                            zzvhVarZzd.add(new String(bArr, iZzj2, i20, zzvi.zza));
                            iZzj2 = i21;
                        }
                        while (iZzj2 < i2) {
                            int iZzj11 = zzsm.zzj(bArr, iZzj2, zzslVar);
                            if (i3 == zzslVar.zza) {
                                iZzj2 = zzsm.zzj(bArr, iZzj11, zzslVar);
                                int i22 = zzslVar.zza;
                                if (i22 < 0) {
                                    throw zzvk.zzf();
                                }
                                if (i22 == 0) {
                                    zzvhVarZzd.add("");
                                } else {
                                    int i23 = iZzj2 + i22;
                                    if (!zzyd.zzf(bArr, iZzj2, i23)) {
                                        throw zzvk.zzd();
                                    }
                                    zzvhVarZzd.add(new String(bArr, iZzj2, i22, zzvi.zza));
                                    iZzj2 = i23;
                                }
                            }
                        }
                    }
                }
                return iZzj2;
            case 27:
                if (i5 == 2) {
                    return zzsm.zze(zzF(i6), i3, bArr, i, i2, zzvhVarZzd, zzslVar);
                }
                return iZzj2;
            case 28:
                if (i5 == 2) {
                    int iZzj12 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i24 = zzslVar.zza;
                    if (i24 < 0) {
                        throw zzvk.zzf();
                    }
                    if (i24 > bArr.length - iZzj12) {
                        throw zzvk.zzj();
                    }
                    if (i24 == 0) {
                        zzvhVarZzd.add(zztd.zzb);
                    } else {
                        zzvhVarZzd.add(zztd.zzn(bArr, iZzj12, i24));
                        iZzj12 += i24;
                    }
                    while (iZzj12 < i2) {
                        int iZzj13 = zzsm.zzj(bArr, iZzj12, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzj12;
                        }
                        iZzj12 = zzsm.zzj(bArr, iZzj13, zzslVar);
                        int i25 = zzslVar.zza;
                        if (i25 < 0) {
                            throw zzvk.zzf();
                        }
                        if (i25 > bArr.length - iZzj12) {
                            throw zzvk.zzj();
                        }
                        if (i25 == 0) {
                            zzvhVarZzd.add(zztd.zzb);
                        } else {
                            zzvhVarZzd.add(zztd.zzn(bArr, iZzj12, i25));
                            iZzj12 += i25;
                        }
                    }
                    return iZzj12;
                }
                return iZzj2;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iZzj = zzsm.zzl(i3, bArr, i, i2, zzvhVarZzd, zzslVar);
                    }
                    return iZzj2;
                }
                iZzj = zzsm.zzf(bArr, iZzj2, zzvhVarZzd, zzslVar);
                zzuz zzuzVar = (zzuz) t;
                zzxp zzxpVar = zzuzVar.zzc;
                if (zzxpVar == zzxp.zzc()) {
                    zzxpVar = null;
                }
                Object objZzC = zzwz.zzC(i4, zzvhVarZzd, zzE(i6), zzxpVar, this.zzo);
                if (objZzC != null) {
                    zzuzVar.zzc = (zzxp) objZzC;
                    return iZzj;
                }
                return iZzj;
            case 33:
            case 47:
                if (i5 == 2) {
                    zzva zzvaVar3 = (zzva) zzvhVarZzd;
                    int iZzj14 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i26 = zzslVar.zza + iZzj14;
                    while (iZzj14 < i26) {
                        iZzj14 = zzsm.zzj(bArr, iZzj14, zzslVar);
                        zzvaVar3.zzh(zztj.zzs(zzslVar.zza));
                    }
                    if (iZzj14 == i26) {
                        return iZzj14;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 0) {
                    zzva zzvaVar4 = (zzva) zzvhVarZzd;
                    int iZzj15 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    zzvaVar4.zzh(zztj.zzs(zzslVar.zza));
                    while (iZzj15 < i2) {
                        int iZzj16 = zzsm.zzj(bArr, iZzj15, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzj15;
                        }
                        iZzj15 = zzsm.zzj(bArr, iZzj16, zzslVar);
                        zzvaVar4.zzh(zztj.zzs(zzslVar.zza));
                    }
                    return iZzj15;
                }
                return iZzj2;
            case 34:
            case 48:
                if (i5 == 2) {
                    zzvz zzvzVar5 = (zzvz) zzvhVarZzd;
                    int iZzj17 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i27 = zzslVar.zza + iZzj17;
                    while (iZzj17 < i27) {
                        iZzj17 = zzsm.zzm(bArr, iZzj17, zzslVar);
                        zzvzVar5.zzf(zztj.zzt(zzslVar.zzb));
                    }
                    if (iZzj17 == i27) {
                        return iZzj17;
                    }
                    throw zzvk.zzj();
                }
                if (i5 == 0) {
                    zzvz zzvzVar6 = (zzvz) zzvhVarZzd;
                    int iZzm3 = zzsm.zzm(bArr, iZzj2, zzslVar);
                    zzvzVar6.zzf(zztj.zzt(zzslVar.zzb));
                    while (iZzm3 < i2) {
                        int iZzj18 = zzsm.zzj(bArr, iZzm3, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzm3;
                        }
                        iZzm3 = zzsm.zzm(bArr, iZzj18, zzslVar);
                        zzvzVar6.zzf(zztj.zzt(zzslVar.zzb));
                    }
                    return iZzm3;
                }
                return iZzj2;
            default:
                if (i5 == 3) {
                    zzwx zzwxVarZzF = zzF(i6);
                    int i28 = (i3 & (-8)) | 4;
                    int iZzc = zzsm.zzc(zzwxVarZzF, bArr, i, i2, i28, zzslVar);
                    zzvhVarZzd.add(zzslVar.zzc);
                    while (iZzc < i2) {
                        int iZzj19 = zzsm.zzj(bArr, iZzc, zzslVar);
                        if (i3 != zzslVar.zza) {
                            return iZzc;
                        }
                        iZzc = zzsm.zzc(zzwxVarZzF, bArr, iZzj19, i2, i28, zzslVar);
                        zzvhVarZzd.add(zzslVar.zzc);
                    }
                    return iZzc;
                }
                return iZzj2;
        }
    }

    private final int zzx(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzA(i, 0);
    }

    private final int zzy(int i, int i2) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzA(i, i2);
    }

    private final int zzz(int i) {
        return this.zzc[i + 2];
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zza(T t) {
        return this.zzj ? zzr(t) : zzq(t);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zzb(T t) {
        int i;
        int iZzc;
        int i2;
        int iZzc2;
        int length = this.zzc.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iZzC = zzC(i4);
            int i5 = this.zzc[i4];
            long j = 1048575 & iZzC;
            int iHashCode = 37;
            switch (zzB(iZzC)) {
                case 0:
                    i = i3 * 53;
                    iZzc = zzvi.zzc(Double.doubleToLongBits(zzxy.zza(t, j)));
                    i3 = iZzc + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iZzc = Float.floatToIntBits(zzxy.zzb(t, j));
                    i3 = iZzc + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t, j));
                    i3 = iZzc + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t, j));
                    i3 = iZzc + i;
                    break;
                case 4:
                    i2 = i3 * 53;
                    iZzc2 = zzxy.zzc(t, j);
                    i3 = i2 + iZzc2;
                    break;
                case 5:
                    i = i3 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t, j));
                    i3 = iZzc + i;
                    break;
                case 6:
                    i2 = i3 * 53;
                    iZzc2 = zzxy.zzc(t, j);
                    i3 = i2 + iZzc2;
                    break;
                case 7:
                    i = i3 * 53;
                    iZzc = zzvi.zza(zzxy.zzw(t, j));
                    i3 = iZzc + i;
                    break;
                case 8:
                    i = i3 * 53;
                    iZzc = ((String) zzxy.zzf(t, j)).hashCode();
                    i3 = iZzc + i;
                    break;
                case 9:
                    Object objZzf = zzxy.zzf(t, j);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iZzc = zzxy.zzf(t, j).hashCode();
                    i3 = iZzc + i;
                    break;
                case 11:
                    i2 = i3 * 53;
                    iZzc2 = zzxy.zzc(t, j);
                    i3 = i2 + iZzc2;
                    break;
                case 12:
                    i2 = i3 * 53;
                    iZzc2 = zzxy.zzc(t, j);
                    i3 = i2 + iZzc2;
                    break;
                case 13:
                    i2 = i3 * 53;
                    iZzc2 = zzxy.zzc(t, j);
                    i3 = i2 + iZzc2;
                    break;
                case 14:
                    i = i3 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t, j));
                    i3 = iZzc + i;
                    break;
                case 15:
                    i2 = i3 * 53;
                    iZzc2 = zzxy.zzc(t, j);
                    i3 = i2 + iZzc2;
                    break;
                case 16:
                    i = i3 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t, j));
                    i3 = iZzc + i;
                    break;
                case 17:
                    Object objZzf2 = zzxy.zzf(t, j);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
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
                    i = i3 * 53;
                    iZzc = zzxy.zzf(t, j).hashCode();
                    i3 = iZzc + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iZzc = zzxy.zzf(t, j).hashCode();
                    i3 = iZzc + i;
                    break;
                case 51:
                    if (zzT(t, i5, i4)) {
                        i = i3 * 53;
                        iZzc = zzvi.zzc(Double.doubleToLongBits(zzo(t, j)));
                        i3 = iZzc + i;
                    }
                    break;
                case 52:
                    if (zzT(t, i5, i4)) {
                        i = i3 * 53;
                        iZzc = Float.floatToIntBits(zzp(t, j));
                        i3 = iZzc + i;
                    }
                    break;
                case 53:
                    if (zzT(t, i5, i4)) {
                        i = i3 * 53;
                        iZzc = zzvi.zzc(zzD(t, j));
                        i3 = iZzc + i;
                    }
                    break;
                case 54:
                    if (zzT(t, i5, i4)) {
                        i = i3 * 53;
                        iZzc = zzvi.zzc(zzD(t, j));
                        i3 = iZzc + i;
                    }
                    break;
                case 55:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        iZzc2 = zzs(t, j);
                        i3 = i2 + iZzc2;
                    }
                    break;
                case 56:
                    if (zzT(t, i5, i4)) {
                        i = i3 * 53;
                        iZzc = zzvi.zzc(zzD(t, j));
                        i3 = iZzc + i;
                    }
                    break;
                case 57:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        iZzc2 = zzs(t, j);
                        i3 = i2 + iZzc2;
                    }
                    break;
                case 58:
                    if (zzT(t, i5, i4)) {
                        i = i3 * 53;
                        iZzc = zzvi.zza(zzU(t, j));
                        i3 = iZzc + i;
                    }
                    break;
                case 59:
                    if (zzT(t, i5, i4)) {
                        i = i3 * 53;
                        iZzc = ((String) zzxy.zzf(t, j)).hashCode();
                        i3 = iZzc + i;
                    }
                    break;
                case 60:
                    if (zzT(t, i5, i4)) {
                        i = i3 * 53;
                        iZzc = zzxy.zzf(t, j).hashCode();
                        i3 = iZzc + i;
                    }
                    break;
                case 61:
                    if (zzT(t, i5, i4)) {
                        i = i3 * 53;
                        iZzc = zzxy.zzf(t, j).hashCode();
                        i3 = iZzc + i;
                    }
                    break;
                case 62:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        iZzc2 = zzs(t, j);
                        i3 = i2 + iZzc2;
                    }
                    break;
                case 63:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        iZzc2 = zzs(t, j);
                        i3 = i2 + iZzc2;
                    }
                    break;
                case 64:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        iZzc2 = zzs(t, j);
                        i3 = i2 + iZzc2;
                    }
                    break;
                case 65:
                    if (zzT(t, i5, i4)) {
                        i = i3 * 53;
                        iZzc = zzvi.zzc(zzD(t, j));
                        i3 = iZzc + i;
                    }
                    break;
                case 66:
                    if (zzT(t, i5, i4)) {
                        i2 = i3 * 53;
                        iZzc2 = zzs(t, j);
                        i3 = i2 + iZzc2;
                    }
                    break;
                case 67:
                    if (zzT(t, i5, i4)) {
                        i = i3 * 53;
                        iZzc = zzvi.zzc(zzD(t, j));
                        i3 = iZzc + i;
                    }
                    break;
                case 68:
                    if (zzT(t, i5, i4)) {
                        i = i3 * 53;
                        iZzc = zzxy.zzf(t, j).hashCode();
                        i3 = iZzc + i;
                    }
                    break;
            }
        }
        int iHashCode2 = this.zzo.zzd(t).hashCode() + (i3 * 53);
        return this.zzh ? (iHashCode2 * 53) + this.zzp.zzb(t).zza.hashCode() : iHashCode2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x059d, code lost:
    
        if (r2 == r3) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x059f, code lost:
    
        r29.putInt(r13, r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x05a5, code lost:
    
        r2 = r8.zzl;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x05a9, code lost:
    
        if (r2 >= r8.zzm) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x05ab, code lost:
    
        r8.zzG(r13, r8.zzk[r2], null, r8.zzo);
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x05b8, code lost:
    
        if (r9 != 0) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x05ba, code lost:
    
        if (r0 != r6) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x05c1, code lost:
    
        throw com.google.android.gms.internal.gtm.zzvk.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x05c2, code lost:
    
        if (r0 > r6) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x05c4, code lost:
    
        if (r1 != r9) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x05c6, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x05cc, code lost:
    
        throw com.google.android.gms.internal.gtm.zzvk.zzg();
     */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0547  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzc(T r32, byte[] r33, int r34, int r35, int r36, com.google.android.gms.internal.gtm.zzsl r37) throws com.google.android.gms.internal.gtm.zzvk {
        /*
            Method dump skipped, instruction units count: 1564
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwn.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.gtm.zzsl):int");
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final T zze() {
        return (T) ((zzuz) this.zzg).zzb(4, null, null);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzf(T t) {
        int i;
        int i2 = this.zzl;
        while (true) {
            i = this.zzm;
            if (i2 >= i) {
                break;
            }
            long jZzC = zzC(this.zzk[i2]) & 1048575;
            Object objZzf = zzxy.zzf(t, jZzC);
            if (objZzf != null) {
                ((zzwe) objZzf).zzc();
                zzxy.zzs(t, jZzC, objZzf);
            }
            i2++;
        }
        int length = this.zzk.length;
        while (i < length) {
            this.zzn.zzb(t, this.zzk[i]);
            i++;
        }
        this.zzo.zzm(t);
        if (this.zzh) {
            this.zzp.zzf(t);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzg(T t, T t2) {
        t2.getClass();
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzC = zzC(i);
            long j = 1048575 & iZzC;
            int i2 = this.zzc[i];
            switch (zzB(iZzC)) {
                case 0:
                    if (zzQ(t2, i)) {
                        zzxy.zzo(t, j, zzxy.zza(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 1:
                    if (zzQ(t2, i)) {
                        zzxy.zzp(t, j, zzxy.zzb(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 2:
                    if (zzQ(t2, i)) {
                        zzxy.zzr(t, j, zzxy.zzd(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 3:
                    if (zzQ(t2, i)) {
                        zzxy.zzr(t, j, zzxy.zzd(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 4:
                    if (zzQ(t2, i)) {
                        zzxy.zzq(t, j, zzxy.zzc(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 5:
                    if (zzQ(t2, i)) {
                        zzxy.zzr(t, j, zzxy.zzd(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 6:
                    if (zzQ(t2, i)) {
                        zzxy.zzq(t, j, zzxy.zzc(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 7:
                    if (zzQ(t2, i)) {
                        zzxy.zzm(t, j, zzxy.zzw(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 8:
                    if (zzQ(t2, i)) {
                        zzxy.zzs(t, j, zzxy.zzf(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 9:
                    zzJ(t, t2, i);
                    break;
                case 10:
                    if (zzQ(t2, i)) {
                        zzxy.zzs(t, j, zzxy.zzf(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 11:
                    if (zzQ(t2, i)) {
                        zzxy.zzq(t, j, zzxy.zzc(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 12:
                    if (zzQ(t2, i)) {
                        zzxy.zzq(t, j, zzxy.zzc(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 13:
                    if (zzQ(t2, i)) {
                        zzxy.zzq(t, j, zzxy.zzc(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 14:
                    if (zzQ(t2, i)) {
                        zzxy.zzr(t, j, zzxy.zzd(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 15:
                    if (zzQ(t2, i)) {
                        zzxy.zzq(t, j, zzxy.zzc(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 16:
                    if (zzQ(t2, i)) {
                        zzxy.zzr(t, j, zzxy.zzd(t2, j));
                        zzM(t, i);
                    }
                    break;
                case 17:
                    zzJ(t, t2, i);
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
                    this.zzn.zzc(t, t2, j);
                    break;
                case 50:
                    zzwz.zzI(this.zzr, t, t2, j);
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
                    if (zzT(t2, i2, i)) {
                        zzxy.zzs(t, j, zzxy.zzf(t2, j));
                        zzN(t, i2, i);
                    }
                    break;
                case 60:
                    zzK(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzT(t2, i2, i)) {
                        zzxy.zzs(t, j, zzxy.zzf(t2, j));
                        zzN(t, i2, i);
                    }
                    break;
                case 68:
                    zzK(t, t2, i);
                    break;
            }
        }
        zzwz.zzF(this.zzo, t, t2);
        if (this.zzh) {
            zzwz.zzE(this.zzp, t, t2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzh(T t, zzww zzwwVar, zzuj zzujVar) {
        zzujVar.getClass();
        zzxo<?, ?> zzxoVar = this.zzo;
        zzuk<?> zzukVar = this.zzp;
        zzuo zzuoVarZzc = null;
        Object objZze = null;
        while (true) {
            try {
                int iZzc = zzwwVar.zzc();
                int iZzx = zzx(iZzc);
                if (iZzx >= 0) {
                    int iZzC = zzC(iZzx);
                    try {
                        switch (zzB(iZzC)) {
                            case 0:
                                zzxy.zzo(t, iZzC & 1048575, zzwwVar.zza());
                                zzM(t, iZzx);
                                break;
                            case 1:
                                zzxy.zzp(t, iZzC & 1048575, zzwwVar.zzb());
                                zzM(t, iZzx);
                                break;
                            case 2:
                                zzxy.zzr(t, iZzC & 1048575, zzwwVar.zzl());
                                zzM(t, iZzx);
                                break;
                            case 3:
                                zzxy.zzr(t, iZzC & 1048575, zzwwVar.zzo());
                                zzM(t, iZzx);
                                break;
                            case 4:
                                zzxy.zzq(t, iZzC & 1048575, zzwwVar.zzg());
                                zzM(t, iZzx);
                                break;
                            case 5:
                                zzxy.zzr(t, iZzC & 1048575, zzwwVar.zzk());
                                zzM(t, iZzx);
                                break;
                            case 6:
                                zzxy.zzq(t, iZzC & 1048575, zzwwVar.zzf());
                                zzM(t, iZzx);
                                break;
                            case 7:
                                zzxy.zzm(t, iZzC & 1048575, zzwwVar.zzS());
                                zzM(t, iZzx);
                                break;
                            case 8:
                                zzL(t, iZzC, zzwwVar);
                                zzM(t, iZzx);
                                break;
                            case 9:
                                if (zzQ(t, iZzx)) {
                                    long j = iZzC & 1048575;
                                    zzxy.zzs(t, j, zzvi.zzg(zzxy.zzf(t, j), zzwwVar.zzu(zzF(iZzx), zzujVar)));
                                } else {
                                    zzxy.zzs(t, iZzC & 1048575, zzwwVar.zzu(zzF(iZzx), zzujVar));
                                    zzM(t, iZzx);
                                }
                                break;
                            case 10:
                                zzxy.zzs(t, iZzC & 1048575, zzwwVar.zzq());
                                zzM(t, iZzx);
                                break;
                            case 11:
                                zzxy.zzq(t, iZzC & 1048575, zzwwVar.zzj());
                                zzM(t, iZzx);
                                break;
                            case 12:
                                int iZze = zzwwVar.zze();
                                zzvd zzvdVarZzE = zzE(iZzx);
                                if (zzvdVarZzE == null || zzvdVarZzE.zza(iZze)) {
                                    zzxy.zzq(t, iZzC & 1048575, iZze);
                                    zzM(t, iZzx);
                                } else {
                                    objZze = zzwz.zzD(iZzc, iZze, objZze, zzxoVar);
                                }
                                break;
                            case 13:
                                zzxy.zzq(t, iZzC & 1048575, zzwwVar.zzh());
                                zzM(t, iZzx);
                                break;
                            case 14:
                                zzxy.zzr(t, iZzC & 1048575, zzwwVar.zzm());
                                zzM(t, iZzx);
                                break;
                            case 15:
                                zzxy.zzq(t, iZzC & 1048575, zzwwVar.zzi());
                                zzM(t, iZzx);
                                break;
                            case 16:
                                zzxy.zzr(t, iZzC & 1048575, zzwwVar.zzn());
                                zzM(t, iZzx);
                                break;
                            case 17:
                                if (zzQ(t, iZzx)) {
                                    long j2 = iZzC & 1048575;
                                    zzxy.zzs(t, j2, zzvi.zzg(zzxy.zzf(t, j2), zzwwVar.zzs(zzF(iZzx), zzujVar)));
                                } else {
                                    zzxy.zzs(t, iZzC & 1048575, zzwwVar.zzs(zzF(iZzx), zzujVar));
                                    zzM(t, iZzx);
                                }
                                break;
                            case 18:
                                zzwwVar.zzA(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 19:
                                zzwwVar.zzE(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 20:
                                zzwwVar.zzH(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 21:
                                zzwwVar.zzR(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 22:
                                zzwwVar.zzG(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 23:
                                zzwwVar.zzD(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 24:
                                zzwwVar.zzC(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 25:
                                zzwwVar.zzy(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 26:
                                if (zzP(iZzC)) {
                                    zzwwVar.zzP(this.zzn.zza(t, iZzC & 1048575));
                                } else {
                                    zzwwVar.zzN(this.zzn.zza(t, iZzC & 1048575));
                                }
                                break;
                            case 27:
                                zzwwVar.zzI(this.zzn.zza(t, iZzC & 1048575), zzF(iZzx), zzujVar);
                                break;
                            case 28:
                                zzwwVar.zzz(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 29:
                                zzwwVar.zzQ(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 30:
                                List<Integer> listZza = this.zzn.zza(t, iZzC & 1048575);
                                zzwwVar.zzB(listZza);
                                objZze = zzwz.zzC(iZzc, listZza, zzE(iZzx), objZze, zzxoVar);
                                break;
                            case 31:
                                zzwwVar.zzJ(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 32:
                                zzwwVar.zzK(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 33:
                                zzwwVar.zzL(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 34:
                                zzwwVar.zzM(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 35:
                                zzwwVar.zzA(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 36:
                                zzwwVar.zzE(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 37:
                                zzwwVar.zzH(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 38:
                                zzwwVar.zzR(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 39:
                                zzwwVar.zzG(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 40:
                                zzwwVar.zzD(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 41:
                                zzwwVar.zzC(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 42:
                                zzwwVar.zzy(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 43:
                                zzwwVar.zzQ(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 44:
                                List<Integer> listZza2 = this.zzn.zza(t, iZzC & 1048575);
                                zzwwVar.zzB(listZza2);
                                objZze = zzwz.zzC(iZzc, listZza2, zzE(iZzx), objZze, zzxoVar);
                                break;
                            case 45:
                                zzwwVar.zzJ(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 46:
                                zzwwVar.zzK(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 47:
                                zzwwVar.zzL(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 48:
                                zzwwVar.zzM(this.zzn.zza(t, iZzC & 1048575));
                                break;
                            case 49:
                                zzwwVar.zzF(this.zzn.zza(t, iZzC & 1048575), zzF(iZzx), zzujVar);
                                break;
                            case 50:
                                Object objZzH = zzH(iZzx);
                                long jZzC = zzC(iZzx) & 1048575;
                                Object objZzf = zzxy.zzf(t, jZzC);
                                if (objZzf == null) {
                                    objZzf = zzwe.zza().zzb();
                                    zzxy.zzs(t, jZzC, objZzf);
                                } else if (zzwf.zzb(objZzf)) {
                                    Object objZzb = zzwe.zza().zzb();
                                    zzwf.zzc(objZzb, objZzf);
                                    zzxy.zzs(t, jZzC, objZzb);
                                    objZzf = objZzb;
                                }
                                throw null;
                            case 51:
                                zzxy.zzs(t, iZzC & 1048575, Double.valueOf(zzwwVar.zza()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 52:
                                zzxy.zzs(t, iZzC & 1048575, Float.valueOf(zzwwVar.zzb()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 53:
                                zzxy.zzs(t, iZzC & 1048575, Long.valueOf(zzwwVar.zzl()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 54:
                                zzxy.zzs(t, iZzC & 1048575, Long.valueOf(zzwwVar.zzo()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 55:
                                zzxy.zzs(t, iZzC & 1048575, Integer.valueOf(zzwwVar.zzg()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 56:
                                zzxy.zzs(t, iZzC & 1048575, Long.valueOf(zzwwVar.zzk()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 57:
                                zzxy.zzs(t, iZzC & 1048575, Integer.valueOf(zzwwVar.zzf()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 58:
                                zzxy.zzs(t, iZzC & 1048575, Boolean.valueOf(zzwwVar.zzS()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 59:
                                zzL(t, iZzC, zzwwVar);
                                zzN(t, iZzc, iZzx);
                                break;
                            case 60:
                                if (zzT(t, iZzc, iZzx)) {
                                    long j3 = iZzC & 1048575;
                                    zzxy.zzs(t, j3, zzvi.zzg(zzxy.zzf(t, j3), zzwwVar.zzu(zzF(iZzx), zzujVar)));
                                } else {
                                    zzxy.zzs(t, iZzC & 1048575, zzwwVar.zzu(zzF(iZzx), zzujVar));
                                    zzM(t, iZzx);
                                }
                                zzN(t, iZzc, iZzx);
                                break;
                            case 61:
                                zzxy.zzs(t, iZzC & 1048575, zzwwVar.zzq());
                                zzN(t, iZzc, iZzx);
                                break;
                            case 62:
                                zzxy.zzs(t, iZzC & 1048575, Integer.valueOf(zzwwVar.zzj()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 63:
                                int iZze2 = zzwwVar.zze();
                                zzvd zzvdVarZzE2 = zzE(iZzx);
                                if (zzvdVarZzE2 == null || zzvdVarZzE2.zza(iZze2)) {
                                    zzxy.zzs(t, iZzC & 1048575, Integer.valueOf(iZze2));
                                    zzN(t, iZzc, iZzx);
                                } else {
                                    objZze = zzwz.zzD(iZzc, iZze2, objZze, zzxoVar);
                                }
                                break;
                            case 64:
                                zzxy.zzs(t, iZzC & 1048575, Integer.valueOf(zzwwVar.zzh()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 65:
                                zzxy.zzs(t, iZzC & 1048575, Long.valueOf(zzwwVar.zzm()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 66:
                                zzxy.zzs(t, iZzC & 1048575, Integer.valueOf(zzwwVar.zzi()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 67:
                                zzxy.zzs(t, iZzC & 1048575, Long.valueOf(zzwwVar.zzn()));
                                zzN(t, iZzc, iZzx);
                                break;
                            case 68:
                                zzxy.zzs(t, iZzC & 1048575, zzwwVar.zzs(zzF(iZzx), zzujVar));
                                zzN(t, iZzc, iZzx);
                                break;
                            default:
                                if (objZze == null) {
                                    objZze = zzxoVar.zzf();
                                }
                                if (!zzxoVar.zzp((Object) objZze, zzwwVar)) {
                                    for (int i = this.zzl; i < this.zzm; i++) {
                                        zzG(t, this.zzk[i], objZze, zzxoVar);
                                    }
                                    zzxoVar.zzn(t, (Object) objZze);
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (zzvj unused) {
                        zzxoVar.zzq(zzwwVar);
                        if (objZze == null) {
                            objZze = zzxoVar.zzc(t);
                        }
                        if (!zzxoVar.zzp((Object) objZze, zzwwVar)) {
                            for (int i2 = this.zzl; i2 < this.zzm; i2++) {
                                zzG(t, this.zzk[i2], objZze, zzxoVar);
                            }
                            if (objZze != null) {
                                zzxoVar.zzn(t, (Object) objZze);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (iZzc == Integer.MAX_VALUE) {
                        for (int i3 = this.zzl; i3 < this.zzm; i3++) {
                            zzG(t, this.zzk[i3], objZze, zzxoVar);
                        }
                        if (objZze != null) {
                            zzxoVar.zzn(t, (Object) objZze);
                            return;
                        }
                        return;
                    }
                    Object objZzd = !this.zzh ? null : zzukVar.zzd(zzujVar, this.zzg, iZzc);
                    if (objZzd != null) {
                        if (zzuoVarZzc == null) {
                            zzuoVarZzc = zzukVar.zzc(t);
                        }
                        zzuo zzuoVar = zzuoVarZzc;
                        objZze = zzukVar.zze(zzwwVar, objZzd, zzujVar, zzuoVar, objZze, zzxoVar);
                        zzuoVarZzc = zzuoVar;
                    } else {
                        zzxoVar.zzq(zzwwVar);
                        if (objZze == null) {
                            objZze = zzxoVar.zzc(t);
                        }
                        if (!zzxoVar.zzp((Object) objZze, zzwwVar)) {
                            for (int i4 = this.zzl; i4 < this.zzm; i4++) {
                                zzG(t, this.zzk[i4], objZze, zzxoVar);
                            }
                            if (objZze != null) {
                                zzxoVar.zzn(t, (Object) objZze);
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                for (int i5 = this.zzl; i5 < this.zzm; i5++) {
                    zzG(t, this.zzk[i5], objZze, zzxoVar);
                }
                if (objZze != null) {
                    zzxoVar.zzn(t, (Object) objZze);
                }
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzi(T t, byte[] bArr, int i, int i2, zzsl zzslVar) throws zzvk {
        if (this.zzj) {
            zzv(t, bArr, i, i2, zzslVar);
        } else {
            zzc(t, bArr, i, i2, 0, zzslVar);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzj(T t, T t2) {
        boolean zZzH;
        int length = this.zzc.length;
        for (int i = 0; i < length; i += 3) {
            int iZzC = zzC(i);
            long j = iZzC & 1048575;
            switch (zzB(iZzC)) {
                case 0:
                    if (!zzO(t, t2, i) || Double.doubleToLongBits(zzxy.zza(t, j)) != Double.doubleToLongBits(zzxy.zza(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzO(t, t2, i) || Float.floatToIntBits(zzxy.zzb(t, j)) != Float.floatToIntBits(zzxy.zzb(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzO(t, t2, i) || zzxy.zzd(t, j) != zzxy.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzO(t, t2, i) || zzxy.zzd(t, j) != zzxy.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzO(t, t2, i) || zzxy.zzc(t, j) != zzxy.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzO(t, t2, i) || zzxy.zzd(t, j) != zzxy.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzO(t, t2, i) || zzxy.zzc(t, j) != zzxy.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzO(t, t2, i) || zzxy.zzw(t, j) != zzxy.zzw(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzO(t, t2, i) || !zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzO(t, t2, i) || !zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzO(t, t2, i) || !zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzO(t, t2, i) || zzxy.zzc(t, j) != zzxy.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzO(t, t2, i) || zzxy.zzc(t, j) != zzxy.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzO(t, t2, i) || zzxy.zzc(t, j) != zzxy.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzO(t, t2, i) || zzxy.zzd(t, j) != zzxy.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzO(t, t2, i) || zzxy.zzc(t, j) != zzxy.zzc(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzO(t, t2, i) || zzxy.zzd(t, j) != zzxy.zzd(t2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzO(t, t2, i) || !zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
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
                    zZzH = zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j));
                    break;
                case 50:
                    zZzH = zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j));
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
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzz = zzz(i) & 1048575;
                    if (zzxy.zzc(t, jZzz) != zzxy.zzc(t2, jZzz) || !zzwz.zzH(zzxy.zzf(t, j), zzxy.zzf(t2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    break;
            }
            if (!zZzH) {
                return false;
            }
        }
        if (!this.zzo.zzd(t).equals(this.zzo.zzd(t2))) {
            return false;
        }
        if (this.zzh) {
            return this.zzp.zzb(t).equals(this.zzp.zzb(t2));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009d  */
    @Override // com.google.android.gms.internal.gtm.zzwx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean zzk(T r18) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwn.zzk(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // com.google.android.gms.internal.gtm.zzwx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzn(T r13, com.google.android.gms.internal.gtm.zztp r14) {
        /*
            Method dump skipped, instruction units count: 1464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwn.zzn(java.lang.Object, com.google.android.gms.internal.gtm.zztp):void");
    }
}
