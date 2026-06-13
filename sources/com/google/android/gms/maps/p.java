package com.google.android.gms.maps;

import com.google.android.gms.internal.maps.zzr;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzaa;
import com.google.android.gms.maps.model.IndoorBuilding;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends zzaa {
    public final /* synthetic */ GoogleMap.OnIndoorStateChangeListener a;

    public p(GoogleMap.OnIndoorStateChangeListener onIndoorStateChangeListener) {
        this.a = onIndoorStateChangeListener;
    }

    @Override // com.google.android.gms.maps.internal.zzab
    public final void zzb() {
        this.a.onIndoorBuildingFocused();
    }

    @Override // com.google.android.gms.maps.internal.zzab
    public final void zzc(zzr zzrVar) {
        this.a.onIndoorLevelActivated(new IndoorBuilding(zzrVar));
    }
}
