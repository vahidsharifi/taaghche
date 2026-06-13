package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.service.zah;
import com.google.android.gms.common.internal.service.zal;

/* JADX INFO: loaded from: classes.dex */
public final class w04 extends m14 {
    public w04(GoogleApiClient googleApiClient) {
        super(googleApiClient);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* bridge */ /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zal) ((zah) anyClient).getService()).zae(new f14(this));
    }
}
