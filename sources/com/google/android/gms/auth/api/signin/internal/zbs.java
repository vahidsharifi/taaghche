package com.google.android.gms.auth.api.signin.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: loaded from: classes.dex */
public final class zbs extends com.google.android.gms.internal.p000authapi.zba {
    public zbs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    public final void zbc(zbr zbrVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.p000authapi.zbc.zbc(parcelQ0, zbrVar);
        com.google.android.gms.internal.p000authapi.zbc.zbb(parcelQ0, googleSignInOptions);
        r0(103, parcelQ0);
    }

    public final void zbd(zbr zbrVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.p000authapi.zbc.zbc(parcelQ0, zbrVar);
        com.google.android.gms.internal.p000authapi.zbc.zbb(parcelQ0, googleSignInOptions);
        r0(102, parcelQ0);
    }

    public final void zbe(zbr zbrVar, GoogleSignInOptions googleSignInOptions) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.p000authapi.zbc.zbc(parcelQ0, zbrVar);
        com.google.android.gms.internal.p000authapi.zbc.zbb(parcelQ0, googleSignInOptions);
        r0(101, parcelQ0);
    }
}
