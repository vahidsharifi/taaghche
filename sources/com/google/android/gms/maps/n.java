package com.google.android.gms.maps;

import android.location.Location;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzba;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends zzba {
    public final /* synthetic */ GoogleMap.OnMyLocationClickListener a;

    public n(GoogleMap.OnMyLocationClickListener onMyLocationClickListener) {
        this.a = onMyLocationClickListener;
    }

    @Override // com.google.android.gms.maps.internal.zzbb
    public final void zzb(Location location) {
        this.a.onMyLocationClick(location);
    }
}
