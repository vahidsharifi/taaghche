package com.google.android.gms.common.internal;

import android.os.Bundle;
import androidx.annotation.BinderThread;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import defpackage.o34;

/* JADX INFO: loaded from: classes.dex */
public final class zzg extends o34 {
    public final /* synthetic */ BaseGmsClient e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @BinderThread
    public zzg(BaseGmsClient baseGmsClient, @Nullable int i, Bundle bundle) {
        super(baseGmsClient, i, null);
        this.e = baseGmsClient;
    }

    @Override // defpackage.o34
    public final void c(ConnectionResult connectionResult) {
        this.e.getClass();
        this.e.p.onReportServiceBinding(connectionResult);
        this.e.g(connectionResult);
    }

    @Override // defpackage.o34
    public final boolean d() {
        this.e.p.onReportServiceBinding(ConnectionResult.RESULT_SUCCESS);
        return true;
    }
}
