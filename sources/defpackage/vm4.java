package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.places.internal.zzq;
import com.google.android.gms.location.places.zzf;
import com.google.android.gms.location.places.zzg;

/* JADX INFO: loaded from: classes2.dex */
public final class vm4 extends zzg<zzq> {
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm4(Api api, GoogleApiClient googleApiClient, String str) {
        super(api, googleApiClient);
        this.c = str;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzq) anyClient).zzb(new zzf(this), this.c);
    }
}
