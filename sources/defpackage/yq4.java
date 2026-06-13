package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.location.LocationCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class yq4 extends o44 {
    public final /* synthetic */ LocationCallback c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq4(GoogleApiClient googleApiClient, LocationCallback locationCallback) {
        super(googleApiClient, 1);
        this.c = locationCallback;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* bridge */ /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzaz) anyClient).zzH(ListenerHolders.createListenerKey(this.c, "LocationCallback"), new st4(this));
    }
}
