package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzao extends zzai {
    public final List<String> c;
    public final List<zzap> d;
    public zzg e;

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzap>] */
    public zzao(zzao zzaoVar) {
        super(zzaoVar.a);
        ArrayList arrayList = new ArrayList(zzaoVar.c.size());
        this.c = arrayList;
        arrayList.addAll(zzaoVar.c);
        ArrayList arrayList2 = new ArrayList(zzaoVar.d.size());
        this.d = arrayList2;
        arrayList2.addAll(zzaoVar.d);
        this.e = zzaoVar.e;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzap>] */
    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg zzgVar, List<zzap> list) {
        zzg zzgVarZza = this.e.zza();
        for (int i = 0; i < this.c.size(); i++) {
            if (i < list.size()) {
                zzgVarZza.zze((String) this.c.get(i), zzgVar.zzb(list.get(i)));
            } else {
                zzgVarZza.zze((String) this.c.get(i), zzap.zzf);
            }
        }
        for (zzap zzapVar : this.d) {
            zzap zzapVarZzb = zzgVarZza.zzb(zzapVar);
            if (zzapVarZzb instanceof zzaq) {
                zzapVarZzb = zzgVarZza.zzb(zzapVar);
            }
            if (zzapVarZzb instanceof zzag) {
                return ((zzag) zzapVarZzb).zzb();
            }
        }
        return zzap.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzai, com.google.android.gms.internal.measurement.zzap
    public final zzap zzd() {
        return new zzao(this);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList, java.util.List<java.lang.String>] */
    public zzao(String str, List<zzap> list, List<zzap> list2, zzg zzgVar) {
        super(str);
        this.c = new ArrayList();
        this.e = zzgVar;
        if (!list.isEmpty()) {
            Iterator<zzap> it = list.iterator();
            while (it.hasNext()) {
                this.c.add(it.next().zzi());
            }
        }
        this.d = new ArrayList(list2);
    }
}
