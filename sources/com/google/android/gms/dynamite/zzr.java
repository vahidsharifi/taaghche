package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;
import defpackage.s6;

/* JADX INFO: loaded from: classes2.dex */
public final class zzr extends zza {
    public zzr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final IObjectWrapper zze(IObjectWrapper iObjectWrapper, String str, int i, IObjectWrapper iObjectWrapper2) {
        Parcel parcelR0 = r0();
        zzc.zze(parcelR0, iObjectWrapper);
        parcelR0.writeString(str);
        parcelR0.writeInt(i);
        zzc.zze(parcelR0, iObjectWrapper2);
        return s6.a(q0(2, parcelR0));
    }

    public final IObjectWrapper zzf(IObjectWrapper iObjectWrapper, String str, int i, IObjectWrapper iObjectWrapper2) {
        Parcel parcelR0 = r0();
        zzc.zze(parcelR0, iObjectWrapper);
        parcelR0.writeString(str);
        parcelR0.writeInt(i);
        zzc.zze(parcelR0, iObjectWrapper2);
        return s6.a(q0(3, parcelR0));
    }
}
