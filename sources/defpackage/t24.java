package defpackage;

import com.google.android.gms.auth.api.credentials.CredentialRequest;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000authapi.zbe;
import com.google.android.gms.internal.p000authapi.zbt;

/* JADX INFO: loaded from: classes2.dex */
public final class t24 extends e34 {
    public final /* synthetic */ CredentialRequest c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t24(GoogleApiClient googleApiClient, CredentialRequest credentialRequest) {
        super(googleApiClient);
        this.c = credentialRequest;
    }

    @Override // defpackage.e34
    public final void b(zbt zbtVar) {
        zbtVar.zbd(new r24(this), this.c);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ Result createFailedResult(Status status) {
        return new zbe(status, null);
    }
}
