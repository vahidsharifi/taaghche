package com.google.android.gms.maps;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzm;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes2.dex */
public final class z extends zzm {
    public final /* synthetic */ GoogleMap.OnCameraChangeListener a;

    public z(GoogleMap.OnCameraChangeListener onCameraChangeListener) {
        this.a = onCameraChangeListener;
    }

    @Override // com.google.android.gms.maps.internal.zzn
    public final void zzb(CameraPosition cameraPosition) {
        this.a.onCameraChange(cameraPosition);
    }
}
