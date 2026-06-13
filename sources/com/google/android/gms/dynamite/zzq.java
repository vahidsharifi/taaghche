package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;
import com.google.android.gms.internal.common.zzc;
import defpackage.s6;

/* JADX INFO: loaded from: classes2.dex */
public final class zzq extends zza {
    public zzq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int zze() {
        Parcel parcelQ0 = q0(6, r0());
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    public final int zzf(IObjectWrapper iObjectWrapper, String str, boolean z) {
        Parcel parcelR0 = r0();
        zzc.zze(parcelR0, iObjectWrapper);
        parcelR0.writeString(str);
        zzc.zzb(parcelR0, z);
        Parcel parcelQ0 = q0(3, parcelR0);
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    public final int zzg(IObjectWrapper iObjectWrapper, String str, boolean z) {
        Parcel parcelR0 = r0();
        zzc.zze(parcelR0, iObjectWrapper);
        parcelR0.writeString(str);
        zzc.zzb(parcelR0, z);
        Parcel parcelQ0 = q0(5, parcelR0);
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    public final IObjectWrapper zzh(IObjectWrapper iObjectWrapper, String str, int i) {
        Parcel parcelR0 = r0();
        zzc.zze(parcelR0, iObjectWrapper);
        parcelR0.writeString(str);
        parcelR0.writeInt(i);
        return s6.a(q0(2, parcelR0));
    }

    public final IObjectWrapper zzi(IObjectWrapper iObjectWrapper, String str, int i, IObjectWrapper iObjectWrapper2) {
        Parcel parcelR0 = r0();
        zzc.zze(parcelR0, iObjectWrapper);
        parcelR0.writeString(str);
        parcelR0.writeInt(i);
        zzc.zze(parcelR0, iObjectWrapper2);
        return s6.a(q0(8, parcelR0));
    }

    public final IObjectWrapper zzj(IObjectWrapper iObjectWrapper, String str, int i) {
        Parcel parcelR0 = r0();
        zzc.zze(parcelR0, iObjectWrapper);
        parcelR0.writeString(str);
        parcelR0.writeInt(i);
        return s6.a(q0(4, parcelR0));
    }

    public final IObjectWrapper zzk(IObjectWrapper iObjectWrapper, String str, boolean z, long j) {
        Parcel parcelR0 = r0();
        zzc.zze(parcelR0, iObjectWrapper);
        parcelR0.writeString(str);
        zzc.zzb(parcelR0, z);
        parcelR0.writeLong(j);
        return s6.a(q0(7, parcelR0));
    }
}
