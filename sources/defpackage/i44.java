package defpackage;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.location.zzaz;
import com.google.android.gms.location.zzbq;

/* JADX INFO: loaded from: classes2.dex */
public final class i44 extends o44 {
    public final /* synthetic */ zzbq c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i44(GoogleApiClient googleApiClient, zzbq zzbqVar) {
        super(googleApiClient, 0);
        this.c = zzbqVar;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* bridge */ /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzaz) anyClient).zzw(this.c, this);
    }
}
