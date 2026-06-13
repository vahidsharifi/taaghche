package com.google.android.gms.location.places.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.location.places.AddPlaceRequest;
import com.google.android.gms.location.places.AutocompleteFilter;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzw extends com.google.android.gms.internal.places.zzc implements zzt {
    public zzw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.places.internal.IGooglePlacesService");
    }

    @Override // com.google.android.gms.location.places.internal.zzt
    public final void zzb(List<String> list, zzau zzauVar, zzx zzxVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeStringList(list);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzauVar);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzxVar);
        r0(17, parcelQ0);
    }

    @Override // com.google.android.gms.location.places.internal.zzt
    public final void zzb(String str, LatLngBounds latLngBounds, int i, AutocompleteFilter autocompleteFilter, zzau zzauVar, zzx zzxVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, latLngBounds);
        parcelQ0.writeInt(i);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, autocompleteFilter);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzauVar);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzxVar);
        r0(28, parcelQ0);
    }

    @Override // com.google.android.gms.location.places.internal.zzt
    public final void zzb(AddPlaceRequest addPlaceRequest, zzau zzauVar, zzx zzxVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, addPlaceRequest);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzauVar);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzxVar);
        r0(14, parcelQ0);
    }

    @Override // com.google.android.gms.location.places.internal.zzt
    public final void zzb(String str, zzau zzauVar, zzv zzvVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzauVar);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzvVar);
        r0(19, parcelQ0);
    }

    @Override // com.google.android.gms.location.places.internal.zzt
    public final void zzb(String str, int i, int i2, int i3, zzau zzauVar, zzv zzvVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        parcelQ0.writeInt(i);
        parcelQ0.writeInt(i2);
        parcelQ0.writeInt(i3);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzauVar);
        com.google.android.gms.internal.places.zze.zzb(parcelQ0, zzvVar);
        r0(20, parcelQ0);
    }
}
