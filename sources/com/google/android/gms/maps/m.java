package com.google.android.gms.maps;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzaw;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends zzaw {
    public final /* synthetic */ GoogleMap.OnMyLocationButtonClickListener a;

    public m(GoogleMap.OnMyLocationButtonClickListener onMyLocationButtonClickListener) {
        this.a = onMyLocationButtonClickListener;
    }

    @Override // com.google.android.gms.maps.internal.zzax
    public final boolean zzb() {
        return this.a.onMyLocationButtonClick();
    }
}
