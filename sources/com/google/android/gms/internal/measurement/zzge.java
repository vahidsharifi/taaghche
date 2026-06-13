package com.google.android.gms.internal.measurement;

import defpackage.fp0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzge extends zzjv<zzgf, zzge> implements zzlh {
    public zzge() {
        super(zzgf.zza);
    }

    public final zzge zza(Iterable<? extends Long> iterable) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzgf.m((zzgf) this.b, iterable);
        return this;
    }

    public final zzge zzb(int i) {
        if (this.c) {
            c();
            this.c = false;
        }
        zzgf.l((zzgf) this.b, i);
        return this;
    }

    public /* synthetic */ zzge(fp0 fp0Var) {
        super(zzgf.zza);
    }
}
