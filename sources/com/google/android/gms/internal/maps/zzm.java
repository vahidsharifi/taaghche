package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import defpackage.s6;

/* JADX INFO: loaded from: classes2.dex */
public final class zzm extends zza implements zzo {
    public zzm(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final boolean zzA() {
        Parcel parcelQ0 = q0(23, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final boolean zzB() {
        Parcel parcelQ0 = q0(16, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final float zzd() {
        Parcel parcelQ0 = q0(12, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final float zze() {
        Parcel parcelQ0 = q0(8, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final float zzf() {
        Parcel parcelQ0 = q0(18, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final float zzg() {
        Parcel parcelQ0 = q0(7, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final float zzh() {
        Parcel parcelQ0 = q0(14, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final int zzi() {
        Parcel parcelQ0 = q0(20, r0());
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final IObjectWrapper zzj() {
        return s6.a(q0(25, r0()));
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final LatLng zzk() {
        Parcel parcelQ0 = q0(4, r0());
        LatLng latLng = (LatLng) zzc.zza(parcelQ0, LatLng.CREATOR);
        parcelQ0.recycle();
        return latLng;
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final LatLngBounds zzl() {
        Parcel parcelQ0 = q0(10, r0());
        LatLngBounds latLngBounds = (LatLngBounds) zzc.zza(parcelQ0, LatLngBounds.CREATOR);
        parcelQ0.recycle();
        return latLngBounds;
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final String zzm() {
        Parcel parcelQ0 = q0(2, r0());
        String string = parcelQ0.readString();
        parcelQ0.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final void zzn() {
        s0(1, r0());
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final void zzo(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(11, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final void zzp(boolean z) {
        Parcel parcelR0 = r0();
        zzc.zzc(parcelR0, z);
        s0(22, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final void zzq(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(5, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final void zzr(float f, float f2) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        parcelR0.writeFloat(f2);
        s0(6, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final void zzs(IObjectWrapper iObjectWrapper) {
        Parcel parcelR0 = r0();
        zzc.zzf(parcelR0, iObjectWrapper);
        s0(21, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final void zzt(LatLng latLng) {
        Parcel parcelR0 = r0();
        zzc.zzd(parcelR0, latLng);
        s0(3, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final void zzu(LatLngBounds latLngBounds) {
        Parcel parcelR0 = r0();
        zzc.zzd(parcelR0, latLngBounds);
        s0(9, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final void zzv(IObjectWrapper iObjectWrapper) {
        Parcel parcelR0 = r0();
        zzc.zzf(parcelR0, iObjectWrapper);
        s0(24, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final void zzw(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(17, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final void zzx(boolean z) {
        Parcel parcelR0 = r0();
        zzc.zzc(parcelR0, z);
        s0(15, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final void zzy(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(13, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzo
    public final boolean zzz(zzo zzoVar) {
        Parcel parcelR0 = r0();
        zzc.zzf(parcelR0, zzoVar);
        Parcel parcelQ0 = q0(19, parcelR0);
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }
}
