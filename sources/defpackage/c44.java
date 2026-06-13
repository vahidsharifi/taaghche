package defpackage;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.location.GeofencingRequest;

/* JADX INFO: loaded from: classes2.dex */
public final class c44 extends o44 {
    public final /* synthetic */ GeofencingRequest c;
    public final /* synthetic */ PendingIntent d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c44(GoogleApiClient googleApiClient, GeofencingRequest geofencingRequest, PendingIntent pendingIntent) {
        super(googleApiClient, 0);
        this.c = geofencingRequest;
        this.d = pendingIntent;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* bridge */ /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzaz) anyClient).zzv(this.c, this.d, this);
    }
}
