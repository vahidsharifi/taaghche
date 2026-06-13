package com.google.android.gms.signin.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.IAccountAccessor;

/* JADX INFO: loaded from: classes2.dex */
public final class zaf extends com.google.android.gms.internal.base.zaa {
    public zaf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void zae(int i) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeInt(i);
        r0(7, parcelQ0);
    }

    public final void zaf(IAccountAccessor iAccountAccessor, int i, boolean z) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.base.zac.zad(parcelQ0, iAccountAccessor);
        parcelQ0.writeInt(i);
        com.google.android.gms.internal.base.zac.zab(parcelQ0, z);
        r0(9, parcelQ0);
    }

    public final void zag(zai zaiVar, zae zaeVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.base.zac.zac(parcelQ0, zaiVar);
        com.google.android.gms.internal.base.zac.zad(parcelQ0, zaeVar);
        r0(12, parcelQ0);
    }
}
