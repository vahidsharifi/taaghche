package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbp extends zzbm implements zzbr {
    public zzbp(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.zzbr
    public final Bundle zzd(Bundle bundle) {
        Parcel parcelQ0 = q0();
        zzbo.zzd(parcelQ0, bundle);
        Parcel parcelR0 = r0(1, parcelQ0);
        Bundle bundle2 = (Bundle) zzbo.zza(parcelR0, Bundle.CREATOR);
        parcelR0.recycle();
        return bundle2;
    }
}
