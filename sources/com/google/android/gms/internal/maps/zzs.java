package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzs extends zza implements zzu {
    public zzs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IIndoorLevelDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzu
    public final int zzd() {
        Parcel parcelQ0 = q0(5, r0());
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.maps.zzu
    public final String zze() {
        Parcel parcelQ0 = q0(1, r0());
        String string = parcelQ0.readString();
        parcelQ0.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzu
    public final String zzf() {
        Parcel parcelQ0 = q0(2, r0());
        String string = parcelQ0.readString();
        parcelQ0.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzu
    public final void zzg() {
        s0(3, r0());
    }

    @Override // com.google.android.gms.internal.maps.zzu
    public final boolean zzh(zzu zzuVar) {
        Parcel parcelR0 = r0();
        zzc.zzf(parcelR0, zzuVar);
        Parcel parcelQ0 = q0(4, parcelR0);
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }
}
