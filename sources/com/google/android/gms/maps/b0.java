package com.google.android.gms.maps;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzs;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends zzs {
    public final /* synthetic */ GoogleMap.OnCameraMoveListener a;

    public b0(GoogleMap.OnCameraMoveListener onCameraMoveListener) {
        this.a = onCameraMoveListener;
    }

    @Override // com.google.android.gms.maps.internal.zzt
    public final void zzb() {
        this.a.onCameraMove();
    }
}
