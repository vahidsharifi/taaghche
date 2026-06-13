package defpackage;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000authapi.zbt;

/* JADX INFO: loaded from: classes2.dex */
public final class z24 extends e34 {
    public z24(GoogleApiClient googleApiClient) {
        super(googleApiClient);
    }

    @Override // defpackage.e34
    public final void b(zbt zbtVar) {
        zbtVar.zbf(new b34(this));
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ Result createFailedResult(Status status) {
        return status;
    }
}
