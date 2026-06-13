package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.d44;
import defpackage.j44;
import defpackage.v1;
import io.adtrace.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class zzae implements Iterable<zzap>, zzap, zzal {
    public final SortedMap<Integer, zzap> a;
    public final Map<String, zzap> b;

    public zzae() {
        this.a = new TreeMap();
        this.b = new TreeMap();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzae)) {
            return false;
        }
        zzae zzaeVar = (zzae) obj;
        if (zzc() != zzaeVar.zzc()) {
            return false;
        }
        if (this.a.isEmpty()) {
            return zzaeVar.a.isEmpty();
        }
        for (int iIntValue = ((Integer) this.a.firstKey()).intValue(); iIntValue <= ((Integer) this.a.lastKey()).intValue(); iIntValue++) {
            if (!zze(iIntValue).equals(zzaeVar.zze(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator<zzap> iterator() {
        return new j44(this);
    }

    public final String toString() {
        return zzj(",");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    public final int zzb() {
        return this.a.size();
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzbK(String str, zzg zzgVar, List<zzap> list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || Constants.PUSH.equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? zzbb.zza(str, this, zzgVar, list) : zzaj.zza(this, new zzat(str), zzgVar, list);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    public final int zzc() {
        if (this.a.isEmpty()) {
            return 0;
        }
        return ((Integer) this.a.lastKey()).intValue() + 1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzd() {
        zzae zzaeVar = new zzae();
        for (Map.Entry entry : this.a.entrySet()) {
            if (entry.getValue() instanceof zzal) {
                zzaeVar.a.put((Integer) entry.getKey(), (zzap) entry.getValue());
            } else {
                zzaeVar.a.put((Integer) entry.getKey(), ((zzap) entry.getValue()).zzd());
            }
        }
        return zzaeVar;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    public final zzap zze(int i) {
        zzap zzapVar;
        if (i < zzc()) {
            return (!zzs(i) || (zzapVar = (zzap) this.a.get(Integer.valueOf(i))) == null) ? zzap.zzf : zzapVar;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map<java.lang.String, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    @Override // com.google.android.gms.internal.measurement.zzal
    public final zzap zzf(String str) {
        zzap zzapVar;
        return "length".equals(str) ? new zzah(Double.valueOf(zzc())) : (!zzt(str) || (zzapVar = (zzap) this.b.get(str)) == null) ? zzap.zzf : zzapVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Boolean zzg() {
        return Boolean.TRUE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    @Override // com.google.android.gms.internal.measurement.zzap
    public final Double zzh() {
        return this.a.size() == 1 ? zze(0).zzh() : this.a.size() <= 0 ? Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final String zzi() {
        return zzj(",");
    }

    public final String zzj(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        if (!this.a.isEmpty()) {
            for (int i = 0; i < zzc(); i++) {
                zzap zzapVarZze = zze(i);
                sb.append(str);
                if (!(zzapVarZze instanceof zzau) && !(zzapVarZze instanceof zzan)) {
                    sb.append(zzapVarZze.zzi());
                }
            }
            sb.delete(0, str.length());
        }
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    public final Iterator<Integer> zzk() {
        return this.a.keySet().iterator();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map<java.lang.String, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    @Override // com.google.android.gms.internal.measurement.zzap
    public final Iterator<zzap> zzl() {
        return new d44(this.a.keySet().iterator(), this.b.keySet().iterator());
    }

    public final List<zzap> zzm() {
        ArrayList arrayList = new ArrayList(zzc());
        for (int i = 0; i < zzc(); i++) {
            arrayList.add(zze(i));
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    public final void zzn() {
        this.a.clear();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    public final void zzo(int i, zzap zzapVar) {
        if (i < 0) {
            throw new IllegalArgumentException(v1.b(32, "Invalid value index: ", i));
        }
        if (i >= zzc()) {
            zzq(i, zzapVar);
            return;
        }
        for (int iIntValue = ((Integer) this.a.lastKey()).intValue(); iIntValue >= i; iIntValue--) {
            ?? r1 = this.a;
            Integer numValueOf = Integer.valueOf(iIntValue);
            zzap zzapVar2 = (zzap) r1.get(numValueOf);
            if (zzapVar2 != null) {
                zzq(iIntValue + 1, zzapVar2);
                this.a.remove(numValueOf);
            }
        }
        zzq(i, zzapVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    public final void zzp(int i) {
        int iIntValue = ((Integer) this.a.lastKey()).intValue();
        if (i > iIntValue || i < 0) {
            return;
        }
        this.a.remove(Integer.valueOf(i));
        if (i == iIntValue) {
            ?? r0 = this.a;
            int i2 = i - 1;
            Integer numValueOf = Integer.valueOf(i2);
            if (r0.containsKey(numValueOf) || i2 < 0) {
                return;
            }
            this.a.put(numValueOf, zzap.zzf);
            return;
        }
        while (true) {
            i++;
            if (i > ((Integer) this.a.lastKey()).intValue()) {
                return;
            }
            ?? r02 = this.a;
            Integer numValueOf2 = Integer.valueOf(i);
            zzap zzapVar = (zzap) r02.get(numValueOf2);
            if (zzapVar != null) {
                this.a.put(Integer.valueOf(i - 1), zzapVar);
                this.a.remove(numValueOf2);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    @RequiresNonNull({"elements"})
    public final void zzq(int i, zzap zzapVar) {
        if (i > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i < 0) {
            throw new IndexOutOfBoundsException(v1.b(32, "Out of bounds index: ", i));
        }
        if (zzapVar == null) {
            this.a.remove(Integer.valueOf(i));
        } else {
            this.a.put(Integer.valueOf(i), zzapVar);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map<java.lang.String, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map<java.lang.String, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    @Override // com.google.android.gms.internal.measurement.zzal
    public final void zzr(String str, zzap zzapVar) {
        if (zzapVar == null) {
            this.b.remove(str);
        } else {
            this.b.put(str, zzapVar);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.SortedMap<java.lang.Integer, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    public final boolean zzs(int i) {
        if (i < 0 || i > ((Integer) this.a.lastKey()).intValue()) {
            throw new IndexOutOfBoundsException(v1.b(32, "Out of bounds index: ", i));
        }
        return this.a.containsKey(Integer.valueOf(i));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map<java.lang.String, com.google.android.gms.internal.measurement.zzap>, java.util.TreeMap] */
    @Override // com.google.android.gms.internal.measurement.zzal
    public final boolean zzt(String str) {
        return "length".equals(str) || this.b.containsKey(str);
    }

    public zzae(List<zzap> list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                zzq(i, list.get(i));
            }
        }
    }
}
