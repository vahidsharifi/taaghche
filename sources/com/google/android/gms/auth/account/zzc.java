package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class zzc extends com.google.android.gms.internal.auth.zza implements zze {
    public zzc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.account.IWorkAccountService");
    }

    @Override // com.google.android.gms.auth.account.zze
    public final void zzd(zzb zzbVar, String str) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.auth.zzc.zzd(parcelQ0, zzbVar);
        parcelQ0.writeString(str);
        s0(2, parcelQ0);
    }

    @Override // com.google.android.gms.auth.account.zze
    public final void zze(zzb zzbVar, Account account) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.auth.zzc.zzd(parcelQ0, zzbVar);
        com.google.android.gms.internal.auth.zzc.zzc(parcelQ0, account);
        s0(3, parcelQ0);
    }

    @Override // com.google.android.gms.auth.account.zze
    public final void zzf(boolean z) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.auth.zzc.zzb(parcelQ0, z);
        s0(1, parcelQ0);
    }
}
