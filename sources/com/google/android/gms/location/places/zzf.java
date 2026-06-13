package com.google.android.gms.location.places;

import com.google.android.gms.location.places.internal.zzy;

/* JADX INFO: loaded from: classes2.dex */
public final class zzf extends zzy {
    public final zzg a;
    public final zze b;

    public zzf(zzg zzgVar) {
        this.a = zzgVar;
        this.b = null;
    }

    @Override // com.google.android.gms.location.places.internal.zzv
    public final void zzb(PlacePhotoMetadataResult placePhotoMetadataResult) {
        this.a.setResult(placePhotoMetadataResult);
    }

    @Override // com.google.android.gms.location.places.internal.zzv
    public final void zzb(PlacePhotoResult placePhotoResult) {
        this.b.setResult(placePhotoResult);
    }

    public zzf(zze zzeVar) {
        this.a = null;
        this.b = zzeVar;
    }
}
