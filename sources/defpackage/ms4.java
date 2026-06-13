package defpackage;

import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.internal.location.zzba;
import com.google.android.gms.internal.location.zzbj;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;

/* JADX INFO: loaded from: classes2.dex */
public final class ms4 extends o44 {
    public final /* synthetic */ LocationRequest c;
    public final /* synthetic */ LocationCallback d;
    public final /* synthetic */ Looper e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms4(GoogleApiClient googleApiClient, LocationRequest locationRequest, LocationCallback locationCallback, Looper looper) {
        super(googleApiClient, 1);
        this.c = locationRequest;
        this.d = locationCallback;
        this.e = looper;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* bridge */ /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzaz) anyClient).zzB(zzba.zza(null, this.c), ListenerHolders.createListenerHolder(this.d, zzbj.zza(this.e), "LocationCallback"), new st4(this));
    }
}
