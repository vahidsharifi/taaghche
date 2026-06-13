package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.places.AutocompleteFilter;
import com.google.android.gms.location.places.internal.zzq;
import com.google.android.gms.location.places.zzm;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes2.dex */
public final class hr4 extends zzm.zzc<zzq> {
    public final /* synthetic */ String c;
    public final /* synthetic */ LatLngBounds d;
    public final /* synthetic */ int e;
    public final /* synthetic */ AutocompleteFilter f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr4(Api api, GoogleApiClient googleApiClient, String str, LatLngBounds latLngBounds, int i, AutocompleteFilter autocompleteFilter) {
        super(api, googleApiClient);
        this.c = str;
        this.d = latLngBounds;
        this.e = i;
        this.f = autocompleteFilter;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzq) anyClient).zzb(new zzm(this), this.c, this.d, this.e, this.f);
    }
}
