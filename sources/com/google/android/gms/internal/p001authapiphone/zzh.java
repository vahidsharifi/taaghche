package com.google.android.gms.internal.p001authapiphone;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class zzh extends zza {
    public zzh(IBinder iBinder) {
        super(iBinder);
    }

    public final void zzc(zze zzeVar) {
        Parcel parcelQ0 = q0();
        zzc.zzb(parcelQ0, zzeVar);
        r0(4, parcelQ0);
    }

    public final void zzd(String str, zzg zzgVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        zzc.zzb(parcelQ0, zzgVar);
        r0(5, parcelQ0);
    }

    public final void zze(IStatusCallback iStatusCallback) {
        Parcel parcelQ0 = q0();
        zzc.zzb(parcelQ0, iStatusCallback);
        r0(3, parcelQ0);
    }

    public final void zzf(IStatusCallback iStatusCallback) {
        Parcel parcelQ0 = q0();
        zzc.zzb(parcelQ0, iStatusCallback);
        r0(6, parcelQ0);
    }

    public final void zzg(zzj zzjVar) {
        Parcel parcelQ0 = q0();
        zzc.zzb(parcelQ0, zzjVar);
        r0(1, parcelQ0);
    }

    public final void zzh(String str, zzj zzjVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        zzc.zzb(parcelQ0, zzjVar);
        r0(2, parcelQ0);
    }
}
