package com.google.android.gms.internal.gtm;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzxs implements Iterator<String> {
    public final Iterator<String> zza;
    public final /* synthetic */ zzxt zzb;

    public zzxs(zzxt zzxtVar) {
        this.zzb = zzxtVar;
        this.zza = zzxtVar.zza.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ String next() {
        return this.zza.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
