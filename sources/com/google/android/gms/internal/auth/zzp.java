package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: loaded from: classes2.dex */
public final class zzp extends zza {
    public zzp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.account.data.IGoogleAuthService");
    }

    public final void zzd(IStatusCallback iStatusCallback, zzbw zzbwVar) {
        Parcel parcelQ0 = q0();
        zzc.zzd(parcelQ0, iStatusCallback);
        zzc.zzc(parcelQ0, zzbwVar);
        s0(2, parcelQ0);
    }

    public final void zze(zzm zzmVar, AccountChangeEventsRequest accountChangeEventsRequest) {
        Parcel parcelQ0 = q0();
        zzc.zzd(parcelQ0, zzmVar);
        zzc.zzc(parcelQ0, accountChangeEventsRequest);
        s0(4, parcelQ0);
    }

    public final void zzf(zzo zzoVar, Account account, String str, Bundle bundle) {
        Parcel parcelQ0 = q0();
        zzc.zzd(parcelQ0, zzoVar);
        zzc.zzc(parcelQ0, account);
        parcelQ0.writeString(str);
        zzc.zzc(parcelQ0, bundle);
        s0(1, parcelQ0);
    }

    public final void zzg(zzk zzkVar, Account account) {
        Parcel parcelQ0 = q0();
        zzc.zzd(parcelQ0, zzkVar);
        zzc.zzc(parcelQ0, account);
        s0(6, parcelQ0);
    }

    public final void zzh(zzk zzkVar, String str) {
        Parcel parcelQ0 = q0();
        zzc.zzd(parcelQ0, zzkVar);
        parcelQ0.writeString(str);
        s0(3, parcelQ0);
    }
}
