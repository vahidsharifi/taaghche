package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class zbai extends zba {
    public zbai(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService");
    }

    public final void zbc(zby zbyVar, BeginSignInRequest beginSignInRequest) {
        Parcel parcelQ0 = q0();
        zbc.zbc(parcelQ0, zbyVar);
        zbc.zbb(parcelQ0, beginSignInRequest);
        r0(1, parcelQ0);
    }

    public final void zbd(zbab zbabVar, GetPhoneNumberHintIntentRequest getPhoneNumberHintIntentRequest, String str) {
        Parcel parcelQ0 = q0();
        zbc.zbc(parcelQ0, zbabVar);
        zbc.zbb(parcelQ0, getPhoneNumberHintIntentRequest);
        parcelQ0.writeString(str);
        r0(4, parcelQ0);
    }

    public final void zbe(zbad zbadVar, GetSignInIntentRequest getSignInIntentRequest) {
        Parcel parcelQ0 = q0();
        zbc.zbc(parcelQ0, zbadVar);
        zbc.zbb(parcelQ0, getSignInIntentRequest);
        r0(3, parcelQ0);
    }

    public final void zbf(IStatusCallback iStatusCallback, String str) {
        Parcel parcelQ0 = q0();
        zbc.zbc(parcelQ0, iStatusCallback);
        parcelQ0.writeString(str);
        r0(2, parcelQ0);
    }
}
