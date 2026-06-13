package com.google.android.gms.location.places.internal;

import android.os.IInterface;
import com.google.android.gms.location.places.AddPlaceRequest;
import com.google.android.gms.location.places.AutocompleteFilter;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface zzt extends IInterface {
    void zzb(AddPlaceRequest addPlaceRequest, zzau zzauVar, zzx zzxVar);

    void zzb(String str, int i, int i2, int i3, zzau zzauVar, zzv zzvVar);

    void zzb(String str, zzau zzauVar, zzv zzvVar);

    void zzb(String str, LatLngBounds latLngBounds, int i, AutocompleteFilter autocompleteFilter, zzau zzauVar, zzx zzxVar);

    void zzb(List<String> list, zzau zzauVar, zzx zzxVar);
}
