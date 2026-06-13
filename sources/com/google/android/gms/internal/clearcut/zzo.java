package com.google.android.gms.internal.clearcut;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzo extends zza implements zzn {
    public zzo(IBinder iBinder) {
        super(iBinder);
    }

    @Override // com.google.android.gms.internal.clearcut.zzn
    public final void zza(zzl zzlVar, com.google.android.gms.clearcut.zze zzeVar) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.b);
        zzc.zza(parcelObtain, zzlVar);
        zzc.zza(parcelObtain, zzeVar);
        try {
            this.a.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
