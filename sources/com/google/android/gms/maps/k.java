package com.google.android.gms.maps;

import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.maps.zzx;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.internal.zzh;
import com.google.android.gms.maps.model.Marker;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends zzh {
    public final /* synthetic */ GoogleMap.InfoWindowAdapter a;

    public k(GoogleMap.InfoWindowAdapter infoWindowAdapter) {
        this.a = infoWindowAdapter;
    }

    @Override // com.google.android.gms.maps.internal.zzi
    public final IObjectWrapper zzb(zzx zzxVar) {
        return ObjectWrapper.wrap(this.a.getInfoContents(new Marker(zzxVar)));
    }

    @Override // com.google.android.gms.maps.internal.zzi
    public final IObjectWrapper zzc(zzx zzxVar) {
        return ObjectWrapper.wrap(this.a.getInfoWindow(new Marker(zzxVar)));
    }
}
