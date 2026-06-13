package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzwo<T> implements zzwx<T> {
    private final zzwk zza;
    private final zzxo<?, ?> zzb;
    private final boolean zzc;
    private final zzuk<?> zzd;

    private zzwo(zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwk zzwkVar) {
        this.zzb = zzxoVar;
        this.zzc = zzukVar.zzi(zzwkVar);
        this.zzd = zzukVar;
        this.zza = zzwkVar;
    }

    public static <T> zzwo<T> zzc(zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwk zzwkVar) {
        return new zzwo<>(zzxoVar, zzukVar, zzwkVar);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zza(T t) {
        zzxo<?, ?> zzxoVar = this.zzb;
        int iZzb = zzxoVar.zzb(zzxoVar.zzd(t));
        return this.zzc ? iZzb + this.zzd.zzb(t).zzb() : iZzb;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zzb(T t) {
        int iHashCode = this.zzb.zzd(t).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zzb(t).zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final T zze() {
        return (T) this.zza.zzao().zzD();
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzf(T t) {
        this.zzb.zzm(t);
        this.zzd.zzf(t);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzg(T t, T t2) {
        zzwz.zzF(this.zzb, t, t2);
        if (this.zzc) {
            zzwz.zzE(this.zzd, t, t2);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzh(T t, zzww zzwwVar, zzuj zzujVar) {
        boolean zZzT;
        zzxo<?, ?> zzxoVar = this.zzb;
        zzuk<?> zzukVar = this.zzd;
        Object objZzc = zzxoVar.zzc(t);
        zzuo<T> zzuoVarZzc = zzukVar.zzc(t);
        while (zzwwVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zzwwVar.zzd();
                if (iZzd != 11) {
                    if ((iZzd & 7) == 2) {
                        Object objZzd = zzukVar.zzd(zzujVar, this.zza, iZzd >>> 3);
                        if (objZzd != null) {
                            zzukVar.zzg(zzwwVar, objZzd, zzujVar, zzuoVarZzc);
                        } else {
                            zZzT = zzxoVar.zzp(objZzc, zzwwVar);
                        }
                    } else {
                        zZzT = zzwwVar.zzT();
                    }
                    if (!zZzT) {
                        return;
                    }
                } else {
                    int iZzj = 0;
                    Object objZzd2 = null;
                    zztd zztdVarZzq = null;
                    while (zzwwVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zzwwVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zzwwVar.zzj();
                            objZzd2 = zzukVar.zzd(zzujVar, this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (objZzd2 != null) {
                                zzukVar.zzg(zzwwVar, objZzd2, zzujVar, zzuoVarZzc);
                            } else {
                                zztdVarZzq = zzwwVar.zzq();
                            }
                        } else if (!zzwwVar.zzT()) {
                            break;
                        }
                    }
                    if (zzwwVar.zzd() != 12) {
                        throw zzvk.zzb();
                    }
                    if (zztdVarZzq != null) {
                        if (objZzd2 != null) {
                            zzukVar.zzh(zztdVarZzq, objZzd2, zzujVar, zzuoVarZzc);
                        } else {
                            zzxoVar.zzk(objZzc, iZzj, zztdVarZzq);
                        }
                    }
                }
            } finally {
                zzxoVar.zzn(t, objZzc);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bf A[EDGE_INSN: B:58:0x00bf->B:33:0x00bf BREAK  A[LOOP:1: B:18:0x0067->B:61:0x0067], SYNTHETIC] */
    @Override // com.google.android.gms.internal.gtm.zzwx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzi(T r11, byte[] r12, int r13, int r14, com.google.android.gms.internal.gtm.zzsl r15) throws com.google.android.gms.internal.gtm.zzvk {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwo.zzi(java.lang.Object, byte[], int, int, com.google.android.gms.internal.gtm.zzsl):void");
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzj(T t, T t2) {
        if (!this.zzb.zzd(t).equals(this.zzb.zzd(t2))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zzb(t).equals(this.zzd.zzb(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzk(T t) {
        return this.zzd.zzb(t).zzk();
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzn(T t, zztp zztpVar) {
        Iterator itZzf = this.zzd.zzb(t).zzf();
        while (itZzf.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzf.next();
            zzun zzunVar = (zzun) entry.getKey();
            if (zzunVar.zze() != zzyf.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzunVar.zzg();
            zzunVar.zzf();
            if (entry instanceof zzvn) {
                zztpVar.zzw(zzunVar.zza(), ((zzvn) entry).zza().zzb());
            } else {
                zztpVar.zzw(zzunVar.zza(), entry.getValue());
            }
        }
        zzxo<?, ?> zzxoVar = this.zzb;
        zzxoVar.zzr(zzxoVar.zzd(t), zztpVar);
    }
}
