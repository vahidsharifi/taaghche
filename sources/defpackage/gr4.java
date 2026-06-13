package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.location.zzaz;

/* JADX INFO: loaded from: classes2.dex */
public final class gr4 extends o44 {
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr4(GoogleApiClient googleApiClient, boolean z) {
        super(googleApiClient, 1);
        this.c = z;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* bridge */ /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzaz) anyClient).zzI(this.c);
        setResult(Status.RESULT_SUCCESS);
    }
}
