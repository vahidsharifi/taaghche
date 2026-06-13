package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzae extends zza implements zzag {
    public zzae(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ITileOverlayDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final float zzd() {
        Parcel parcelQ0 = q0(13, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final float zze() {
        Parcel parcelQ0 = q0(5, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final int zzf() {
        Parcel parcelQ0 = q0(9, r0());
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final String zzg() {
        Parcel parcelQ0 = q0(3, r0());
        String string = parcelQ0.readString();
        parcelQ0.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final void zzh() {
        s0(2, r0());
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final void zzi() {
        s0(1, r0());
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final void zzj(boolean z) {
        Parcel parcelR0 = r0();
        zzc.zzc(parcelR0, z);
        s0(10, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final void zzk(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(12, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final void zzl(boolean z) {
        Parcel parcelR0 = r0();
        zzc.zzc(parcelR0, z);
        s0(6, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final void zzm(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(4, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final boolean zzn(zzag zzagVar) {
        Parcel parcelR0 = r0();
        zzc.zzf(parcelR0, zzagVar);
        Parcel parcelQ0 = q0(8, parcelR0);
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final boolean zzo() {
        Parcel parcelQ0 = q0(11, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzag
    public final boolean zzp() {
        Parcel parcelQ0 = q0(7, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }
}
