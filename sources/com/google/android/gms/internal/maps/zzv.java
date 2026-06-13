package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import defpackage.s6;

/* JADX INFO: loaded from: classes2.dex */
public final class zzv extends zza implements zzx {
    public zzv(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzA(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(27, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzB() {
        s0(11, r0());
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final boolean zzC(zzx zzxVar) {
        Parcel parcelR0 = r0();
        zzc.zzf(parcelR0, zzxVar);
        Parcel parcelQ0 = q0(16, parcelR0);
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final boolean zzD() {
        Parcel parcelQ0 = q0(10, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final boolean zzE() {
        Parcel parcelQ0 = q0(21, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final boolean zzF() {
        Parcel parcelQ0 = q0(13, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final boolean zzG() {
        Parcel parcelQ0 = q0(15, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final float zzd() {
        Parcel parcelQ0 = q0(26, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final float zze() {
        Parcel parcelQ0 = q0(23, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final float zzf() {
        Parcel parcelQ0 = q0(28, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final int zzg() {
        Parcel parcelQ0 = q0(17, r0());
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final IObjectWrapper zzh() {
        return s6.a(q0(30, r0()));
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final LatLng zzi() {
        Parcel parcelQ0 = q0(4, r0());
        LatLng latLng = (LatLng) zzc.zza(parcelQ0, LatLng.CREATOR);
        parcelQ0.recycle();
        return latLng;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final String zzj() {
        Parcel parcelQ0 = q0(2, r0());
        String string = parcelQ0.readString();
        parcelQ0.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final String zzk() {
        Parcel parcelQ0 = q0(8, r0());
        String string = parcelQ0.readString();
        parcelQ0.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final String zzl() {
        Parcel parcelQ0 = q0(6, r0());
        String string = parcelQ0.readString();
        parcelQ0.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzm() {
        s0(12, r0());
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzn() {
        s0(1, r0());
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzo(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(25, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzp(float f, float f2) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        parcelR0.writeFloat(f2);
        s0(19, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzq(boolean z) {
        Parcel parcelR0 = r0();
        zzc.zzc(parcelR0, z);
        s0(9, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzr(boolean z) {
        Parcel parcelR0 = r0();
        zzc.zzc(parcelR0, z);
        s0(20, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzs(IObjectWrapper iObjectWrapper) {
        Parcel parcelR0 = r0();
        zzc.zzf(parcelR0, iObjectWrapper);
        s0(18, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzt(float f, float f2) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        parcelR0.writeFloat(f2);
        s0(24, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzu(LatLng latLng) {
        Parcel parcelR0 = r0();
        zzc.zzd(parcelR0, latLng);
        s0(3, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzv(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(22, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzw(String str) {
        Parcel parcelR0 = r0();
        parcelR0.writeString(str);
        s0(7, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzx(IObjectWrapper iObjectWrapper) {
        Parcel parcelR0 = r0();
        zzc.zzf(parcelR0, iObjectWrapper);
        s0(29, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzy(String str) {
        Parcel parcelR0 = r0();
        parcelR0.writeString(str);
        s0(5, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzx
    public final void zzz(boolean z) {
        Parcel parcelR0 = r0();
        zzc.zzc(parcelR0, z);
        s0(14, parcelR0);
    }
}
