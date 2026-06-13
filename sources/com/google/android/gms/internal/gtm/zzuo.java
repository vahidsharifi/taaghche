package com.google.android.gms.internal.gtm;

import com.google.android.gms.internal.gtm.zzun;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzuo<T extends zzun<T>> {
    private static final zzuo zzb = new zzuo(true);
    public final zzxk<T, Object> zza = new zzxa(16);
    private boolean zzc;
    private boolean zzd;

    private zzuo() {
    }

    public static int zza(zzun<?> zzunVar, Object obj) {
        zzye zzyeVarZzd = zzunVar.zzd();
        int iZza = zzunVar.zza();
        zzunVar.zzg();
        int iZzC = zzto.zzC(iZza);
        if (zzyeVarZzd == zzye.zzj) {
            zzvi.zzi((zzwk) obj);
            iZzC += iZzC;
        }
        zzyf zzyfVar = zzyf.INT;
        int iZzE = 4;
        switch (zzyeVarZzd.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                iZzE = 8;
                return iZzC + iZzE;
            case 1:
                ((Float) obj).floatValue();
                return iZzC + iZzE;
            case 2:
                iZzE = zzto.zzE(((Long) obj).longValue());
                return iZzC + iZzE;
            case 3:
                iZzE = zzto.zzE(((Long) obj).longValue());
                return iZzC + iZzE;
            case 4:
                iZzE = zzto.zzx(((Integer) obj).intValue());
                return iZzC + iZzE;
            case 5:
                ((Long) obj).longValue();
                iZzE = 8;
                return iZzC + iZzE;
            case 6:
                ((Integer) obj).intValue();
                return iZzC + iZzE;
            case 7:
                ((Boolean) obj).booleanValue();
                iZzE = 1;
                return iZzC + iZzE;
            case 8:
                iZzE = obj instanceof zztd ? zzto.zzu((zztd) obj) : zzto.zzB((String) obj);
                return iZzC + iZzE;
            case 9:
                iZzE = zzto.zzw((zzwk) obj);
                return iZzC + iZzE;
            case 10:
                iZzE = obj instanceof zzvp ? zzto.zzy((zzvp) obj) : zzto.zzz((zzwk) obj);
                return iZzC + iZzE;
            case 11:
                iZzE = obj instanceof zztd ? zzto.zzu((zztd) obj) : zzto.zzt((byte[]) obj);
                return iZzC + iZzE;
            case 12:
                iZzE = zzto.zzD(((Integer) obj).intValue());
                return iZzC + iZzE;
            case 13:
                iZzE = obj instanceof zzvb ? zzto.zzx(((zzvb) obj).zza()) : zzto.zzx(((Integer) obj).intValue());
                return iZzC + iZzE;
            case 14:
                ((Integer) obj).intValue();
                return iZzC + iZzE;
            case 15:
                ((Long) obj).longValue();
                iZzE = 8;
                return iZzC + iZzE;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iZzE = zzto.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iZzC + iZzE;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iZzE = zzto.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iZzC + iZzE;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static <T extends zzun<T>> zzuo<T> zzd() {
        return zzb;
    }

    private static Object zzl(Object obj) {
        if (obj instanceof zzwp) {
            return ((zzwp) obj).zzc();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void zzm(Map.Entry<T, Object> entry) {
        zzwk zzwkVarZzC;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzvp) {
            throw null;
        }
        key.zzg();
        if (key.zze() != zzyf.MESSAGE) {
            this.zza.put(key, zzl(value));
            return;
        }
        Object objZze = zze(key);
        if (objZze == null) {
            this.zza.put(key, zzl(value));
            return;
        }
        if (objZze instanceof zzwp) {
            zzwkVarZzC = key.zzc((zzwp) objZze, (zzwp) value);
        } else {
            zzwj zzwjVarZzap = ((zzwk) objZze).zzap();
            key.zzb(zzwjVarZzap, (zzwk) value);
            zzwkVarZzC = zzwjVarZzap.zzC();
        }
        this.zza.put(key, zzwkVarZzC);
    }

    private static <T extends zzun<T>> boolean zzn(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zze() == zzyf.MESSAGE) {
            key.zzg();
            Object value = entry.getValue();
            if (!(value instanceof zzwk)) {
                if (value instanceof zzvp) {
                    return true;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            if (!((zzwk) value).zzas()) {
                return false;
            }
        }
        return true;
    }

    private static final int zzo(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zze() != zzyf.MESSAGE) {
            return zza(key, value);
        }
        key.zzg();
        key.zzf();
        if (!(value instanceof zzvp)) {
            int iZza = entry.getKey().zza();
            int iZzD = zzto.zzD(8);
            return zzto.zzz((zzwk) value) + zzto.zzD(24) + zzto.zzD(iZza) + zzto.zzD(16) + iZzD + iZzD;
        }
        int iZza2 = entry.getKey().zza();
        int iZzD2 = zzto.zzD(8);
        int iZza3 = ((zzvp) value).zza();
        return zzto.zzD(iZza3) + iZza3 + zzto.zzD(24) + zzto.zzD(iZza2) + zzto.zzD(16) + iZzD2 + iZzD2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzuo) {
            return this.zza.equals(((zzuo) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzb() {
        int iZzo = 0;
        for (int i = 0; i < this.zza.zzb(); i++) {
            iZzo += zzo(this.zza.zzg(i));
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            iZzo += zzo((Map.Entry) it.next());
        }
        return iZzo;
    }

    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzuo<T> clone() {
        zzuo<T> zzuoVar = new zzuo<>();
        for (int i = 0; i < this.zza.zzb(); i++) {
            Map.Entry<K, Object> entryZzg = this.zza.zzg(i);
            zzuoVar.zzi((zzun) entryZzg.getKey(), entryZzg.getValue());
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzuoVar.zzi((zzun) entry.getKey(), entry.getValue());
        }
        zzuoVar.zzd = this.zzd;
        return zzuoVar;
    }

    public final Object zze(T t) {
        Object obj = this.zza.get(t);
        if (!(obj instanceof zzvp)) {
            return obj;
        }
        throw null;
    }

    public final Iterator<Map.Entry<T, Object>> zzf() {
        return this.zzd ? new zzvo(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzc) {
            return;
        }
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzh(zzuo<T> zzuoVar) {
        for (int i = 0; i < zzuoVar.zza.zzb(); i++) {
            zzm(zzuoVar.zza.zzg(i));
        }
        Iterator it = zzuoVar.zza.zzc().iterator();
        while (it.hasNext()) {
            zzm((Map.Entry) it.next());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if ((r7 instanceof com.google.android.gms.internal.gtm.zzvb) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0033, code lost:
    
        if ((r7 instanceof byte[]) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r7 instanceof com.google.android.gms.internal.gtm.zzvp) == false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzi(T r6, java.lang.Object r7) {
        /*
            r5 = this;
            r6.zzg()
            com.google.android.gms.internal.gtm.zzye r0 = r6.zzd()
            com.google.android.gms.internal.gtm.zzvi.zze(r7)
            com.google.android.gms.internal.gtm.zzye r1 = com.google.android.gms.internal.gtm.zzye.zza
            com.google.android.gms.internal.gtm.zzyf r1 = com.google.android.gms.internal.gtm.zzyf.INT
            com.google.android.gms.internal.gtm.zzyf r0 = r0.zza()
            int r0 = r0.ordinal()
            r1 = 1
            switch(r0) {
                case 0: goto L45;
                case 1: goto L42;
                case 2: goto L3f;
                case 3: goto L3c;
                case 4: goto L39;
                case 5: goto L36;
                case 6: goto L2d;
                case 7: goto L24;
                case 8: goto L1b;
                default: goto L1a;
            }
        L1a:
            goto L55
        L1b:
            boolean r0 = r7 instanceof com.google.android.gms.internal.gtm.zzwk
            if (r0 != 0) goto L49
            boolean r0 = r7 instanceof com.google.android.gms.internal.gtm.zzvp
            if (r0 == 0) goto L55
            goto L49
        L24:
            boolean r0 = r7 instanceof java.lang.Integer
            if (r0 != 0) goto L49
            boolean r0 = r7 instanceof com.google.android.gms.internal.gtm.zzvb
            if (r0 == 0) goto L55
            goto L49
        L2d:
            boolean r0 = r7 instanceof com.google.android.gms.internal.gtm.zztd
            if (r0 != 0) goto L49
            boolean r0 = r7 instanceof byte[]
            if (r0 == 0) goto L55
            goto L49
        L36:
            boolean r0 = r7 instanceof java.lang.String
            goto L47
        L39:
            boolean r0 = r7 instanceof java.lang.Boolean
            goto L47
        L3c:
            boolean r0 = r7 instanceof java.lang.Double
            goto L47
        L3f:
            boolean r0 = r7 instanceof java.lang.Float
            goto L47
        L42:
            boolean r0 = r7 instanceof java.lang.Long
            goto L47
        L45:
            boolean r0 = r7 instanceof java.lang.Integer
        L47:
            if (r0 == 0) goto L55
        L49:
            boolean r0 = r7 instanceof com.google.android.gms.internal.gtm.zzvp
            if (r0 == 0) goto L4f
            r5.zzd = r1
        L4f:
            com.google.android.gms.internal.gtm.zzxk<T extends com.google.android.gms.internal.gtm.zzun<T>, java.lang.Object> r0 = r5.zza
            r0.put(r6, r7)
            return
        L55:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r2 = 3
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 0
            int r4 = r6.zza()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r2[r3] = r4
            com.google.android.gms.internal.gtm.zzye r6 = r6.zzd()
            com.google.android.gms.internal.gtm.zzyf r6 = r6.zza()
            r2[r1] = r6
            r6 = 2
            java.lang.Class r7 = r7.getClass()
            java.lang.String r7 = r7.getName()
            r2[r6] = r7
            java.lang.String r6 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r6 = java.lang.String.format(r6, r2)
            r0.<init>(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzuo.zzi(com.google.android.gms.internal.gtm.zzun, java.lang.Object):void");
    }

    public final boolean zzj() {
        return this.zzc;
    }

    public final boolean zzk() {
        for (int i = 0; i < this.zza.zzb(); i++) {
            if (!zzn(this.zza.zzg(i))) {
                return false;
            }
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            if (!zzn((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzuo(boolean z) {
        zzg();
        zzg();
    }
}
