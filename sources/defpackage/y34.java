package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.places.PlaceReport;
import com.google.android.gms.location.places.internal.zzae;
import com.google.android.gms.location.places.zzm;

/* JADX INFO: loaded from: classes2.dex */
public final class y34 extends zzm.zzf<zzae> {
    public final /* synthetic */ PlaceReport c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y34(Api api, GoogleApiClient googleApiClient, PlaceReport placeReport) {
        super(api, googleApiClient);
        this.c = placeReport;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzae) anyClient).zzb(new zzm(this), this.c);
    }
}
