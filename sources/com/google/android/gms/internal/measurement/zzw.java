package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzw extends zzai {
    public final zzj c;
    public final Map<String, zzai> d;

    public zzw(zzj zzjVar) {
        super("require");
        this.d = new HashMap();
        this.c = zzjVar;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.HashMap, java.util.Map<java.lang.String, java.util.concurrent.Callable<? extends com.google.android.gms.internal.measurement.zzai>>] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.HashMap, java.util.Map<java.lang.String, com.google.android.gms.internal.measurement.zzai>] */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.util.HashMap, java.util.Map<java.lang.String, com.google.android.gms.internal.measurement.zzai>] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.HashMap, java.util.Map<java.lang.String, com.google.android.gms.internal.measurement.zzai>] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.HashMap, java.util.Map<java.lang.String, java.util.concurrent.Callable<? extends com.google.android.gms.internal.measurement.zzai>>] */
    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg zzgVar, List<zzap> list) {
        zzap zzapVar;
        zzh.zzh("require", 1, list);
        String strZzi = zzgVar.zzb(list.get(0)).zzi();
        if (this.d.containsKey(strZzi)) {
            return (zzap) this.d.get(strZzi);
        }
        zzj zzjVar = this.c;
        if (zzjVar.a.containsKey(strZzi)) {
            try {
                zzapVar = (zzap) ((Callable) zzjVar.a.get(strZzi)).call();
            } catch (Exception unused) {
                String strValueOf = String.valueOf(strZzi);
                throw new IllegalStateException(strValueOf.length() != 0 ? "Failed to create API implementation: ".concat(strValueOf) : new String("Failed to create API implementation: "));
            }
        } else {
            zzapVar = zzap.zzf;
        }
        if (zzapVar instanceof zzai) {
            this.d.put(strZzi, (zzai) zzapVar);
        }
        return zzapVar;
    }
}
