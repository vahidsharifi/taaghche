package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes2.dex */
final class zzcb implements Runnable {
    public final /* synthetic */ long zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ zzcc zzc;
    public final /* synthetic */ zzcc zzd;

    public zzcb(zzcc zzccVar, zzcc zzccVar2, long j, String str, byte[] bArr) {
        this.zzc = zzccVar;
        this.zzd = zzccVar2;
        this.zza = j;
        this.zzb = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzc.zze == null) {
            zzff zzffVarZzg = zzff.zzg();
            zzffVarZzg.zzl(this.zzc.zzf, this.zzd);
            this.zzc.zze = zzffVarZzg.zzf();
        }
        this.zzc.zze.zzb(this.zza, this.zzb);
    }
}
