package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes2.dex */
final class zzbl implements Runnable {
    public final /* synthetic */ int zza;
    public final /* synthetic */ zzbq zzb;

    public zzbl(zzbq zzbqVar, int i) {
        this.zzb = zzbqVar;
        this.zza = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzZ(((long) this.zza) * 1000);
    }
}
