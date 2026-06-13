package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes2.dex */
final class zzac {
    public final /* synthetic */ boolean zza;
    public final /* synthetic */ zzal zzb;
    private Long zzc;

    public zzac(zzal zzalVar, boolean z) {
        this.zzb = zzalVar;
        this.zza = z;
    }

    public final boolean zza(Container container) {
        if (!this.zza) {
            return !container.isDefault();
        }
        long lastRefreshTime = container.getLastRefreshTime();
        if (this.zzc == null) {
            this.zzc = Long.valueOf(this.zzb.zzi.zza());
        }
        return this.zzc.longValue() + lastRefreshTime >= this.zzb.zza.currentTimeMillis();
    }
}
