package defpackage;

import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000authapi.zbt;
import com.google.android.gms.internal.p000authapi.zbu;

/* JADX INFO: loaded from: classes2.dex */
public final class v24 extends e34 {
    public final /* synthetic */ Credential c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v24(GoogleApiClient googleApiClient, Credential credential) {
        super(googleApiClient);
        this.c = credential;
    }

    @Override // defpackage.e34
    public final void b(zbt zbtVar) {
        zbtVar.zbe(new b34(this), new zbu(this.c));
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ Result createFailedResult(Status status) {
        return status;
    }
}
