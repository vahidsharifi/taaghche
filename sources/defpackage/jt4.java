package defpackage;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.location.zzaz;

/* JADX INFO: loaded from: classes2.dex */
public final class jt4 extends o44 {
    public final /* synthetic */ PendingIntent c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt4(GoogleApiClient googleApiClient, PendingIntent pendingIntent) {
        super(googleApiClient, 1);
        this.c = pendingIntent;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* bridge */ /* synthetic */ void a(Api.AnyClient anyClient) {
        ((zzaz) anyClient).zzG(this.c, new st4(this));
    }
}
