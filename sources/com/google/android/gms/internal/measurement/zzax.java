package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzax {
    public final Map<String, zzaw> a = new HashMap();
    public final zzbj b = new zzbj();

    public zzax() {
        a(new zzav());
        a(new zzay());
        a(new zzaz());
        a(new zzbc());
        a(new zzbh());
        a(new zzbi());
        a(new zzbk());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.HashMap, java.util.Map<java.lang.String, com.google.android.gms.internal.measurement.zzaw>] */
    public final void a(zzaw zzawVar) {
        Iterator it = zzawVar.a.iterator();
        while (it.hasNext()) {
            this.a.put(((zzbl) it.next()).zzb().toString(), zzawVar);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<java.lang.String, com.google.android.gms.internal.measurement.zzaw>] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.HashMap, java.util.Map<java.lang.String, com.google.android.gms.internal.measurement.zzaw>] */
    public final zzap zza(zzg zzgVar, zzap zzapVar) {
        zzh.zzc(zzgVar);
        if (!(zzapVar instanceof zzaq)) {
            return zzapVar;
        }
        zzaq zzaqVar = (zzaq) zzapVar;
        ArrayList<zzap> arrayListZzc = zzaqVar.zzc();
        String strZzb = zzaqVar.zzb();
        return (this.a.containsKey(strZzb) ? (zzaw) this.a.get(strZzb) : this.b).zza(strZzb, zzgVar, arrayListZzc);
    }
}
