package com.google.android.gms.internal.gtm;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzvy {
    private static final zzvy zza = new zzvu(null);
    private static final zzvy zzb = new zzvw(0 == true ? 1 : 0);

    public /* synthetic */ zzvy(zzvx zzvxVar) {
    }

    public static zzvy zzd() {
        return zza;
    }

    public static zzvy zze() {
        return zzb;
    }

    public abstract <L> List<L> zza(Object obj, long j);

    public abstract void zzb(Object obj, long j);

    public abstract <L> void zzc(Object obj, Object obj2, long j);
}
