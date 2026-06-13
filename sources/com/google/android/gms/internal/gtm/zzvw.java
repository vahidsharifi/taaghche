package com.google.android.gms.internal.gtm;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzvw extends zzvy {
    public /* synthetic */ zzvw(zzvv zzvvVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.gtm.zzvy
    public final <L> List<L> zza(Object obj, long j) {
        zzvh zzvhVar = (zzvh) zzxy.zzf(obj, j);
        if (zzvhVar.zzc()) {
            return zzvhVar;
        }
        int size = zzvhVar.size();
        zzvh zzvhVarZzd = zzvhVar.zzd(size == 0 ? 10 : size + size);
        zzxy.zzs(obj, j, zzvhVarZzd);
        return zzvhVarZzd;
    }

    @Override // com.google.android.gms.internal.gtm.zzvy
    public final void zzb(Object obj, long j) {
        ((zzvh) zzxy.zzf(obj, j)).zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.google.android.gms.internal.gtm.zzvh, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // com.google.android.gms.internal.gtm.zzvy
    public final <E> void zzc(Object obj, Object obj2, long j) {
        zzvh zzvhVar = (zzvh) zzxy.zzf(obj, j);
        ?? r6 = (zzvh) zzxy.zzf(obj2, j);
        int size = zzvhVar.size();
        int size2 = r6.size();
        ?? r0 = zzvhVar;
        r0 = zzvhVar;
        if (size > 0 && size2 > 0) {
            boolean zZzc = zzvhVar.zzc();
            ?? Zzd = zzvhVar;
            if (!zZzc) {
                Zzd = zzvhVar.zzd(size2 + size);
            }
            Zzd.addAll(r6);
            r0 = Zzd;
        }
        if (size > 0) {
            r6 = r0;
        }
        zzxy.zzs(obj, j, r6);
    }
}
