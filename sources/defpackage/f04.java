package defpackage;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.StatusPendingResult;
import com.google.android.gms.common.api.internal.zabe;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.service.Common;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class f04 implements GoogleApiClient.ConnectionCallbacks {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ StatusPendingResult b;
    public final /* synthetic */ zabe c;

    public f04(zabe zabeVar, AtomicReference atomicReference, StatusPendingResult statusPendingResult) {
        this.c = zabeVar;
        this.a = atomicReference;
        this.b = statusPendingResult;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(@Nullable Bundle bundle) {
        zabe zabeVar = this.c;
        GoogleApiClient googleApiClient = (GoogleApiClient) Preconditions.checkNotNull((GoogleApiClient) this.a.get());
        StatusPendingResult statusPendingResult = this.b;
        int i = zabe.z;
        zabeVar.getClass();
        Common.zaa.zaa(googleApiClient).setResultCallback(new k04(zabeVar, statusPendingResult, true, googleApiClient));
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
    }
}
