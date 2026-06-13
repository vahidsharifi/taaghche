package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.location.LocationListener;

/* JADX INFO: loaded from: classes2.dex */
public final class bt4 extends o44 {
    public final /* synthetic */ LocationListener c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt4(GoogleApiClient googleApiClient, LocationListener locationListener) {
        super(googleApiClient, 1);
        this.c = locationListener;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* bridge */ /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzaz) anyClient).zzF(ListenerHolders.createListenerKey(this.c, "LocationListener"), new st4(this));
    }
}
