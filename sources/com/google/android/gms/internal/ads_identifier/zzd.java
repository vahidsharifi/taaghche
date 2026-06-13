package com.google.android.gms.internal.ads_identifier;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd extends zza implements zzf {
    public zzd(IBinder iBinder) {
        super(iBinder);
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final String zzc() {
        Parcel parcelR0 = r0(1, q0());
        String string = parcelR0.readString();
        parcelR0.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final boolean zzd() {
        Parcel parcelR0 = r0(6, q0());
        boolean zZzb = zzc.zzb(parcelR0);
        parcelR0.recycle();
        return zZzb;
    }

    @Override // com.google.android.gms.internal.ads_identifier.zzf
    public final boolean zze(boolean z) {
        Parcel parcelQ0 = q0();
        zzc.zza(parcelQ0, true);
        Parcel parcelR0 = r0(2, parcelQ0);
        boolean zZzb = zzc.zzb(parcelR0);
        parcelR0.recycle();
        return zZzb;
    }
}
