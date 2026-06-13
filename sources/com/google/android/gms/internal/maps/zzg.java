package com.google.android.gms.internal.maps;

import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import defpackage.s6;

/* JADX INFO: loaded from: classes2.dex */
public final class zzg extends zza implements zzi {
    public zzg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final IObjectWrapper zzd() {
        return s6.a(q0(4, r0()));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final IObjectWrapper zze(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        return s6.a(q0(5, parcelR0));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final IObjectWrapper zzf(String str) {
        Parcel parcelR0 = r0();
        parcelR0.writeString(str);
        return s6.a(q0(2, parcelR0));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final IObjectWrapper zzg(Bitmap bitmap) {
        Parcel parcelR0 = r0();
        zzc.zzd(parcelR0, bitmap);
        return s6.a(q0(6, parcelR0));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final IObjectWrapper zzh(String str) {
        Parcel parcelR0 = r0();
        parcelR0.writeString(str);
        return s6.a(q0(3, parcelR0));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final IObjectWrapper zzi(String str) {
        Parcel parcelR0 = r0();
        parcelR0.writeString(str);
        return s6.a(q0(7, parcelR0));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final IObjectWrapper zzj(int i) {
        Parcel parcelR0 = r0();
        parcelR0.writeInt(i);
        return s6.a(q0(1, parcelR0));
    }
}
