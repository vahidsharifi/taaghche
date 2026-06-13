package com.google.android.gms.internal.auth;

import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbv implements ProxyApi.SpatulaHeaderResult {
    public final Status a;
    public final String b;

    public zzbv(Status status) {
        this.a = (Status) Preconditions.checkNotNull(status);
        this.b = "";
    }

    @Override // com.google.android.gms.auth.api.proxy.ProxyApi.SpatulaHeaderResult
    public final String getSpatulaHeader() {
        return this.b;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.a;
    }

    public zzbv(String str) {
        this.b = (String) Preconditions.checkNotNull(str);
        this.a = Status.RESULT_SUCCESS;
    }
}
