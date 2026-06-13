package defpackage;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: loaded from: classes2.dex */
public final class ss4 extends o44 {
    public final /* synthetic */ LocationRequest c;
    public final /* synthetic */ PendingIntent d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss4(GoogleApiClient googleApiClient, LocationRequest locationRequest, PendingIntent pendingIntent) {
        super(googleApiClient, 1);
        this.c = locationRequest;
        this.d = pendingIntent;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* bridge */ /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzaz) anyClient).zzE(this.c, this.d, new st4(this));
    }
}
