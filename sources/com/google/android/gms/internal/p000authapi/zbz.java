package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;

/* JADX INFO: loaded from: classes2.dex */
public final class zbz extends zba {
    public zbz(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.identity.internal.ICredentialSavingService");
    }

    public final void zbc(zbaf zbafVar, SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest) {
        Parcel parcelQ0 = q0();
        zbc.zbc(parcelQ0, zbafVar);
        zbc.zbb(parcelQ0, saveAccountLinkingTokenRequest);
        r0(1, parcelQ0);
    }

    public final void zbd(zbah zbahVar, SavePasswordRequest savePasswordRequest) {
        Parcel parcelQ0 = q0();
        zbc.zbc(parcelQ0, zbahVar);
        zbc.zbb(parcelQ0, savePasswordRequest);
        r0(2, parcelQ0);
    }
}
