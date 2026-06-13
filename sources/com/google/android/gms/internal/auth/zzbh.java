package com.google.android.gms.internal.auth;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.auth.api.proxy.ProxyRequest;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbh extends zza {
    public zzbh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.internal.IAuthService");
    }

    public final void zzd(zzbg zzbgVar) {
        Parcel parcelQ0 = q0();
        zzc.zzd(parcelQ0, zzbgVar);
        s0(3, parcelQ0);
    }

    public final void zze(zzbg zzbgVar, ProxyRequest proxyRequest) {
        Parcel parcelQ0 = q0();
        zzc.zzd(parcelQ0, zzbgVar);
        zzc.zzc(parcelQ0, proxyRequest);
        s0(1, parcelQ0);
    }
}
