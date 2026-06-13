package com.google.android.gms.maps;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzo;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends zzo {
    public final /* synthetic */ GoogleMap.OnCameraIdleListener a;

    public d0(GoogleMap.OnCameraIdleListener onCameraIdleListener) {
        this.a = onCameraIdleListener;
    }

    @Override // com.google.android.gms.maps.internal.zzp
    public final void zzb() {
        this.a.onCameraIdle();
    }
}
