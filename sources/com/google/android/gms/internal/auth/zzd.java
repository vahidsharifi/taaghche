package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.auth.AccountChangeEventsResponse;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd extends zza implements zzf {
    public zzd(IBinder iBinder) {
        super(iBinder, "com.google.android.auth.IAuthManagerService");
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzd(String str, Bundle bundle) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        zzc.zzc(parcelQ0, bundle);
        Parcel parcelR0 = r0(2, parcelQ0);
        Bundle bundle2 = (Bundle) zzc.zza(parcelR0, Bundle.CREATOR);
        parcelR0.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zze(Account account, String str, Bundle bundle) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, account);
        parcelQ0.writeString(str);
        zzc.zzc(parcelQ0, bundle);
        Parcel parcelR0 = r0(5, parcelQ0);
        Bundle bundle2 = (Bundle) zzc.zza(parcelR0, Bundle.CREATOR);
        parcelR0.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzf(Account account) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, account);
        Parcel parcelR0 = r0(7, parcelQ0);
        Bundle bundle = (Bundle) zzc.zza(parcelR0, Bundle.CREATOR);
        parcelR0.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzg(String str) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        Parcel parcelR0 = r0(8, parcelQ0);
        Bundle bundle = (Bundle) zzc.zza(parcelR0, Bundle.CREATOR);
        parcelR0.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final AccountChangeEventsResponse zzh(AccountChangeEventsRequest accountChangeEventsRequest) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, accountChangeEventsRequest);
        Parcel parcelR0 = r0(3, parcelQ0);
        AccountChangeEventsResponse accountChangeEventsResponse = (AccountChangeEventsResponse) zzc.zza(parcelR0, AccountChangeEventsResponse.CREATOR);
        parcelR0.recycle();
        return accountChangeEventsResponse;
    }
}
