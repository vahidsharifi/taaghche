package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.zzq;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;

/* JADX INFO: loaded from: classes.dex */
public final class zzad extends zza implements zzaf {
    public zzad(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.zzaf
    public final zzq zze(com.google.android.gms.common.zzn zznVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.common.zzc.zzc(parcelR0, zznVar);
        Parcel parcelQ0 = q0(6, parcelR0);
        zzq zzqVar = (zzq) com.google.android.gms.internal.common.zzc.zza(parcelQ0, zzq.CREATOR);
        parcelQ0.recycle();
        return zzqVar;
    }

    @Override // com.google.android.gms.common.internal.zzaf
    public final boolean zzf(com.google.android.gms.common.zzs zzsVar, IObjectWrapper iObjectWrapper) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.common.zzc.zzc(parcelR0, zzsVar);
        com.google.android.gms.internal.common.zzc.zze(parcelR0, iObjectWrapper);
        Parcel parcelQ0 = q0(5, parcelR0);
        boolean zZzf = com.google.android.gms.internal.common.zzc.zzf(parcelQ0);
        parcelQ0.recycle();
        return zZzf;
    }

    @Override // com.google.android.gms.common.internal.zzaf
    public final boolean zzg() {
        Parcel parcelQ0 = q0(7, r0());
        boolean zZzf = com.google.android.gms.internal.common.zzc.zzf(parcelQ0);
        parcelQ0.recycle();
        return zZzf;
    }
}
