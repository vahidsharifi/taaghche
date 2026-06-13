package com.google.android.gms.maps;

import com.google.android.gms.internal.maps.zzo;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzy;
import com.google.android.gms.maps.model.GroundOverlay;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends zzy {
    public final /* synthetic */ GoogleMap.OnGroundOverlayClickListener a;

    public s(GoogleMap.OnGroundOverlayClickListener onGroundOverlayClickListener) {
        this.a = onGroundOverlayClickListener;
    }

    @Override // com.google.android.gms.maps.internal.zzz
    public final void zzb(zzo zzoVar) {
        this.a.onGroundOverlayClick(new GroundOverlay(zzoVar));
    }
}
