package com.google.android.gms.internal.measurement;

import defpackage.nu;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeg extends zzjv<zzeh, zzeg> implements zzlh {
    public zzeg() {
        super(zzeh.zza);
    }

    public final int zza() {
        return ((zzeh) this.b).zzb();
    }

    public final int zzb() {
        return ((zzeh) this.b).zzc();
    }

    public final zzeg zzc(int i, zzei zzeiVar) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzeh.m((zzeh) this.b, i, zzeiVar.zzaA());
        return this;
    }

    public final zzeg zzd(int i, zzer zzerVar) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzeh.l((zzeh) this.b, i, zzerVar.zzaA());
        return this;
    }

    public final zzej zze(int i) {
        return ((zzeh) this.b).zze(i);
    }

    public final zzes zzf(int i) {
        return ((zzeh) this.b).zzf(i);
    }

    public /* synthetic */ zzeg(nu nuVar) {
        super(zzeh.zza);
    }
}
