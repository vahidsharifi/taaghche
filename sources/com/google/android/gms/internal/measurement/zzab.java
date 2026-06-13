package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzab {
    public zzaa a;
    public zzaa b;
    public final List<zzaa> c;

    public zzab() {
        this.a = new zzaa("", 0L, null);
        this.b = new zzaa("", 0L, null);
        this.c = new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzaa>] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzaa>] */
    public final /* bridge */ /* synthetic */ Object clone() {
        zzab zzabVar = new zzab(this.a.clone());
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            zzabVar.c.add(((zzaa) it.next()).clone());
        }
        return zzabVar;
    }

    public final zzaa zza() {
        return this.a;
    }

    public final zzaa zzb() {
        return this.b;
    }

    public final List<zzaa> zzc() {
        return this.c;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzaa>] */
    public final void zzd(zzaa zzaaVar) {
        this.a = zzaaVar;
        this.b = zzaaVar.clone();
        this.c.clear();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzaa>] */
    public final void zze(String str, long j, Map<String, Object> map) {
        this.c.add(new zzaa(str, j, map));
    }

    public final void zzf(zzaa zzaaVar) {
        this.b = zzaaVar;
    }

    public zzab(zzaa zzaaVar) {
        this.a = zzaaVar;
        this.b = zzaaVar.clone();
        this.c = new ArrayList();
    }
}
