package com.google.android.gms.maps;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzbc;
import com.google.android.gms.maps.model.PointOfInterest;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends zzbc {
    public final /* synthetic */ GoogleMap.OnPoiClickListener a;

    public x(GoogleMap.OnPoiClickListener onPoiClickListener) {
        this.a = onPoiClickListener;
    }

    @Override // com.google.android.gms.maps.internal.zzbd
    public final void zzb(PointOfInterest pointOfInterest) {
        this.a.onPoiClick(pointOfInterest);
    }
}
