package com.google.android.gms.internal.measurement;

import defpackage.dq4;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzn extends zzai {
    public final zzo c;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public zzn(String str, zzo zzoVar) {
        super("internal.remoteConfig");
        this.c = zzoVar;
        this.b.put("getValue", new dq4(zzoVar));
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg zzgVar, List<zzap> list) {
        return zzap.zzf;
    }
}
