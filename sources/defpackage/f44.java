package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.places.PlaceFilter;
import com.google.android.gms.location.places.internal.zzae;
import com.google.android.gms.location.places.zzm;

/* JADX INFO: loaded from: classes2.dex */
public final class f44 extends zzm.zzd<zzae> {
    public final /* synthetic */ PlaceFilter c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f44(Api api, GoogleApiClient googleApiClient, PlaceFilter placeFilter) {
        super(api, googleApiClient);
        this.c = placeFilter;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzae) anyClient).zzb(new zzm(this), this.c);
    }
}
