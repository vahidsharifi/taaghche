package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.auth.api.credentials.CredentialRequest;

/* JADX INFO: loaded from: classes2.dex */
public final class zbt extends zba {
    public zbt(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
    }

    public final void zbc(zbs zbsVar, zbp zbpVar) {
        Parcel parcelQ0 = q0();
        zbc.zbc(parcelQ0, zbsVar);
        zbc.zbb(parcelQ0, zbpVar);
        r0(3, parcelQ0);
    }

    public final void zbd(zbs zbsVar, CredentialRequest credentialRequest) {
        Parcel parcelQ0 = q0();
        zbc.zbc(parcelQ0, zbsVar);
        zbc.zbb(parcelQ0, credentialRequest);
        r0(1, parcelQ0);
    }

    public final void zbe(zbs zbsVar, zbu zbuVar) {
        Parcel parcelQ0 = q0();
        zbc.zbc(parcelQ0, zbsVar);
        zbc.zbb(parcelQ0, zbuVar);
        r0(2, parcelQ0);
    }

    public final void zbf(zbs zbsVar) {
        Parcel parcelQ0 = q0();
        zbc.zbc(parcelQ0, zbsVar);
        r0(4, parcelQ0);
    }
}
