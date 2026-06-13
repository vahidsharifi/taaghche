package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.places.AddPlaceRequest;
import com.google.android.gms.location.places.internal.zzq;
import com.google.android.gms.location.places.zzm;

/* JADX INFO: loaded from: classes2.dex */
public final class co4 extends zzm.zze<zzq> {
    public final /* synthetic */ AddPlaceRequest c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co4(Api api, GoogleApiClient googleApiClient, AddPlaceRequest addPlaceRequest) {
        super(api, googleApiClient);
        this.c = addPlaceRequest;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzq) anyClient).zzb(new zzm(this), this.c);
    }
}
