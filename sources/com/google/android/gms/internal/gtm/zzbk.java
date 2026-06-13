package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes2.dex */
final class zzbk implements Runnable {
    public final /* synthetic */ String zza;
    public final /* synthetic */ Runnable zzb;
    public final /* synthetic */ zzbq zzc;

    public zzbk(zzbq zzbqVar, String str, Runnable runnable) {
        this.zzc = zzbqVar;
        this.zza = str;
        this.zzb = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.zzc.zza.zzn(this.zza);
        this.zzb.run();
    }
}
