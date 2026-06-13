package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.places.internal.zzq;
import com.google.android.gms.location.places.zze;
import com.google.android.gms.location.places.zzf;

/* JADX INFO: loaded from: classes2.dex */
public final class eq4 extends zze<zzq> {
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eq4(Api api, GoogleApiClient googleApiClient, String str, int i, int i2, int i3) {
        super(api, googleApiClient);
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = i3;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzq) anyClient).zzb(new zzf(this), this.c, this.d, this.e, this.f);
    }
}
