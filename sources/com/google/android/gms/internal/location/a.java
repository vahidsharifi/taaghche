package com.google.android.gms.internal.location;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends zzbs {
    public final transient int c;
    public final transient int d;
    public final /* synthetic */ zzbs e;

    public a(zzbs zzbsVar, int i, int i2) {
        this.e = zzbsVar;
        this.c = i;
        this.d = i2;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final Object[] a() {
        return this.e.a();
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final int b() {
        return this.e.b() + this.c;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final int c() {
        return this.e.b() + this.c + this.d;
    }

    @Override // com.google.android.gms.internal.location.zzbp
    public final boolean d() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzbm.zza(i, this.d, FirebaseAnalytics.Param.INDEX);
        return this.e.get(i + this.c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.d;
    }

    @Override // com.google.android.gms.internal.location.zzbs, java.util.List
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final zzbs subList(int i, int i2) {
        zzbm.zzc(i, i2, this.d);
        zzbs zzbsVar = this.e;
        int i3 = this.c;
        return zzbsVar.subList(i + i3, i2 + i3);
    }
}
