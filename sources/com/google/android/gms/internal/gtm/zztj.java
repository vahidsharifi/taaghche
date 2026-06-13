package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zztj {
    public static final /* synthetic */ int zzd = 0;
    private static volatile int zze = 100;
    public int zza;
    public final int zzb = zze;
    public zztk zzc;

    public /* synthetic */ zztj(zzti zztiVar) {
    }

    public static int zzs(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public static long zzt(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public abstract int zza();

    public abstract int zzb(int i);

    public abstract int zzc();

    public abstract zztd zzd();

    public abstract String zze();

    public abstract String zzf();

    public abstract void zzg(int i);

    public abstract void zzh(int i);

    public abstract boolean zzi();

    public abstract boolean zzj();

    public abstract boolean zzk(int i);
}
