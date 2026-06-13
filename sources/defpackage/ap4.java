package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.places.internal.zzq;
import com.google.android.gms.location.places.zzm;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class ap4 extends zzm.zze<zzq> {
    public final /* synthetic */ String[] c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap4(Api api, GoogleApiClient googleApiClient, String[] strArr) {
        super(api, googleApiClient);
        this.c = strArr;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzq) anyClient).zzb(new zzm(this), Arrays.asList(this.c));
    }
}
