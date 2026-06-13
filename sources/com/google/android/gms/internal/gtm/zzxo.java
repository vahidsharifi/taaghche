package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzxo<T, B> {
    public abstract int zza(T t);

    public abstract int zzb(T t);

    public abstract B zzc(Object obj);

    public abstract T zzd(Object obj);

    public abstract T zze(T t, T t2);

    public abstract B zzf();

    public abstract T zzg(B b);

    public abstract void zzh(B b, int i, int i2);

    public abstract void zzi(B b, int i, long j);

    public abstract void zzj(B b, int i, T t);

    public abstract void zzk(B b, int i, zztd zztdVar);

    public abstract void zzl(B b, int i, long j);

    public abstract void zzm(Object obj);

    public abstract void zzn(Object obj, B b);

    public abstract void zzo(Object obj, T t);

    public final boolean zzp(B b, zzww zzwwVar) throws zzvk {
        int iZzd = zzwwVar.zzd();
        int i = iZzd >>> 3;
        int i2 = iZzd & 7;
        if (i2 == 0) {
            zzl(b, i, zzwwVar.zzl());
            return true;
        }
        if (i2 == 1) {
            zzi(b, i, zzwwVar.zzk());
            return true;
        }
        if (i2 == 2) {
            zzk(b, i, zzwwVar.zzq());
            return true;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw zzvk.zza();
            }
            zzh(b, i, zzwwVar.zzf());
            return true;
        }
        B bZzf = zzf();
        int i3 = 4 | (i << 3);
        while (zzwwVar.zzc() != Integer.MAX_VALUE && zzp(bZzf, zzwwVar)) {
        }
        if (i3 != zzwwVar.zzd()) {
            throw zzvk.zzb();
        }
        zzg(bZzf);
        zzj(b, i, bZzf);
        return true;
    }

    public abstract boolean zzq(zzww zzwwVar);

    public abstract void zzr(T t, zztp zztpVar);

    public abstract void zzs(T t, zztp zztpVar);
}
