package com.google.android.gms.maps;

import android.location.Location;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzay;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends zzay {
    public final /* synthetic */ GoogleMap.OnMyLocationChangeListener a;

    public l(GoogleMap.OnMyLocationChangeListener onMyLocationChangeListener) {
        this.a = onMyLocationChangeListener;
    }

    @Override // com.google.android.gms.maps.internal.zzaz
    public final void zzb(IObjectWrapper iObjectWrapper) {
        this.a.onMyLocationChange((Location) ObjectWrapper.unwrap(iObjectWrapper));
    }
}
