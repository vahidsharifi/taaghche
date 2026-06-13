package com.google.android.gms.internal.measurement;

import defpackage.ug1;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfb extends zzjv<zzfc, zzfb> implements zzlh {
    public zzfb() {
        super(zzfc.zza);
    }

    public final int zza() {
        return ((zzfc) this.b).zzb();
    }

    public final zzfa zzb(int i) {
        return ((zzfc) this.b).zzd(i);
    }

    public final zzfb zzc() {
        if (this.c) {
            c();
            this.c = false;
        }
        zzfc.m((zzfc) this.b);
        return this;
    }

    public final zzfb zzd(int i, zzez zzezVar) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzfc.l((zzfc) this.b, i, zzezVar.zzaA());
        return this;
    }

    public final List<zzeh> zze() {
        return Collections.unmodifiableList(((zzfc) this.b).zzi());
    }

    public /* synthetic */ zzfb(ug1 ug1Var) {
        super(zzfc.zza);
    }
}
