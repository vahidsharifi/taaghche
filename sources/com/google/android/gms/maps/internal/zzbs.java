package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.VisibleRegion;
import defpackage.s6;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbs extends com.google.android.gms.internal.maps.zza implements IProjectionDelegate {
    public zzbs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IProjectionDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IProjectionDelegate
    public final LatLng fromScreenLocation(IObjectWrapper iObjectWrapper) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, iObjectWrapper);
        Parcel parcelQ0 = q0(1, parcelR0);
        LatLng latLng = (LatLng) com.google.android.gms.internal.maps.zzc.zza(parcelQ0, LatLng.CREATOR);
        parcelQ0.recycle();
        return latLng;
    }

    @Override // com.google.android.gms.maps.internal.IProjectionDelegate
    public final VisibleRegion getVisibleRegion() {
        Parcel parcelQ0 = q0(3, r0());
        VisibleRegion visibleRegion = (VisibleRegion) com.google.android.gms.internal.maps.zzc.zza(parcelQ0, VisibleRegion.CREATOR);
        parcelQ0.recycle();
        return visibleRegion;
    }

    @Override // com.google.android.gms.maps.internal.IProjectionDelegate
    public final IObjectWrapper toScreenLocation(LatLng latLng) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, latLng);
        return s6.a(q0(2, parcelR0));
    }
}
