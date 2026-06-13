package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class zzdu implements zzfi {
    public final /* synthetic */ zzdw zza;

    public zzdu(zzdw zzdwVar) {
        this.zza = zzdwVar;
    }

    @Override // com.google.android.gms.tagmanager.zzfi
    public final void zza(zzca zzcaVar) {
        long jZza = zzcaVar.zza();
        if (jZza == 0) {
            zzdw.zzi(this.zza, zzcaVar.zzb(), this.zza.zzg.currentTimeMillis());
            return;
        }
        if (jZza + 14400000 < this.zza.zzg.currentTimeMillis()) {
            this.zza.zzl(zzcaVar.zzb());
            long jZzb = zzcaVar.zzb();
            StringBuilder sb = new StringBuilder(47);
            sb.append("Giving up on failed hitId: ");
            sb.append(jZzb);
            zzdh.zzb.zzd(sb.toString());
        }
    }
}
