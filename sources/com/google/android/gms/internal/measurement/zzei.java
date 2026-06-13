package com.google.android.gms.internal.measurement;

import defpackage.nu;

/* JADX INFO: loaded from: classes2.dex */
public final class zzei extends zzjv<zzej, zzei> implements zzlh {
    public zzei() {
        super(zzej.zza);
    }

    public final int zza() {
        return ((zzej) this.b).zza();
    }

    public final zzei zzb(String str) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzej.l((zzej) this.b, str);
        return this;
    }

    public final zzei zzc(int i, zzel zzelVar) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzej.m((zzej) this.b, i, zzelVar);
        return this;
    }

    public final zzel zzd(int i) {
        return ((zzej) this.b).zze(i);
    }

    public final String zze() {
        return ((zzej) this.b).zzg();
    }

    public /* synthetic */ zzei(nu nuVar) {
        super(zzej.zza);
    }
}
