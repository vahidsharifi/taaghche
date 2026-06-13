package com.google.android.gms.internal.appset;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzg extends zza {
    public zzg(IBinder iBinder) {
        super(iBinder);
    }

    public final void zzc(com.google.android.gms.appset.zza zzaVar, zzf zzfVar) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken("com.google.android.gms.appset.internal.IAppSetService");
        zzc.zzb(parcelObtain, zzaVar);
        zzc.zzc(parcelObtain, zzfVar);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            this.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }
}
