package com.google.android.gms.location.places.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.places.AddPlaceRequest;
import com.google.android.gms.location.places.AutocompleteFilter;
import com.google.android.gms.location.places.zzm;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzq extends GmsClient<zzt> {
    public final zzau M;

    public zzq(Context context, Looper looper, ClientSettings clientSettings, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener, String str) {
        super(context, looper, 65, clientSettings, connectionCallbacks, onConnectionFailedListener);
        this.M = new zzau(str, Locale.getDefault(), clientSettings.getAccount() != null ? clientSettings.getAccount().name : null, null, 0);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.places.internal.IGooglePlacesService");
        return iInterfaceQueryLocalInterface instanceof zzt ? (zzt) iInterfaceQueryLocalInterface : new zzw(iBinder);
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String e() {
        return "com.google.android.gms.location.places.internal.IGooglePlacesService";
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    public final String getStartServiceAction() {
        return "com.google.android.gms.location.places.GeoDataApi";
    }

    public final void zzb(zzm zzmVar, String str, @Nullable LatLngBounds latLngBounds, int i, @Nullable AutocompleteFilter autocompleteFilter) {
        Preconditions.checkNotNull(zzmVar, "callback == null");
        if (str == null) {
            str = "";
        }
        String str2 = str;
        if (autocompleteFilter == null) {
            autocompleteFilter = new AutocompleteFilter.Builder().build();
        }
        ((zzt) getService()).zzb(str2, latLngBounds, i, autocompleteFilter, this.M, zzmVar);
    }

    public final void zzb(zzm zzmVar, List<String> list) {
        Preconditions.checkNotNull(zzmVar, "callback == null");
        ((zzt) getService()).zzb(list, this.M, zzmVar);
    }

    public final void zzb(zzm zzmVar, AddPlaceRequest addPlaceRequest) {
        Preconditions.checkNotNull(zzmVar, "callback == null");
        ((zzt) getService()).zzb(addPlaceRequest, this.M, zzmVar);
    }

    public final void zzb(com.google.android.gms.location.places.zzf zzfVar, String str) {
        Preconditions.checkNotNull(zzfVar, "callback cannot be null");
        ((zzt) getService()).zzb(str, this.M, zzfVar);
    }

    public final void zzb(com.google.android.gms.location.places.zzf zzfVar, String str, int i, int i2, int i3) {
        Preconditions.checkNotNull(zzfVar, "callback cannot be null");
        ((zzt) getService()).zzb(str, i, i2, i3, this.M, zzfVar);
    }
}
