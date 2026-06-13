package com.google.android.gms.internal.measurement;

import defpackage.l2;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbc extends zzaw {
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    public zzbc() {
        this.a.add(zzbl.AND);
        this.a.add(zzbl.NOT);
        this.a.add(zzbl.OR);
    }

    @Override // com.google.android.gms.internal.measurement.zzaw
    public final zzap zza(String str, zzg zzgVar, List<zzap> list) {
        zzbl zzblVar = zzbl.ADD;
        int iOrdinal = zzh.zze(str).ordinal();
        if (iOrdinal == 1) {
            zzap zzapVarZzb = zzgVar.zzb((zzap) l2.a(zzbl.AND, 2, list, 0));
            return !zzapVarZzb.zzg().booleanValue() ? zzapVarZzb : zzgVar.zzb(list.get(1));
        }
        if (iOrdinal == 47) {
            return new zzaf(Boolean.valueOf(!zzgVar.zzb((zzap) l2.a(zzbl.NOT, 1, list, 0)).zzg().booleanValue()));
        }
        if (iOrdinal == 50) {
            zzap zzapVarZzb2 = zzgVar.zzb((zzap) l2.a(zzbl.OR, 2, list, 0));
            return zzapVarZzb2.zzg().booleanValue() ? zzapVarZzb2 : zzgVar.zzb(list.get(1));
        }
        a(str);
        throw null;
    }
}
