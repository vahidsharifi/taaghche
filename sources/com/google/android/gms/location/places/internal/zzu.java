package com.google.android.gms.location.places.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.location.places.PlaceFilter;
import com.google.android.gms.location.places.PlaceReport;

/* JADX INFO: loaded from: classes2.dex */
public final class zzu extends com.google.android.gms.internal.places.zzc implements zzr {
    public zzu(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.places.internal.IGooglePlaceDetectionService");
    }

    @Override // com.google.android.gms.location.places.internal.zzr
    public final void zzb(PlaceFilter placeFilter, zzau zzauVar, zzx zzxVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, placeFilter);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzauVar);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzxVar);
        r0(6, parcelQ0);
    }

    @Override // com.google.android.gms.location.places.internal.zzr
    public final void zzb(PlaceReport placeReport, zzau zzauVar, zzx zzxVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, placeReport);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzauVar);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzxVar);
        r0(7, parcelQ0);
    }
}
