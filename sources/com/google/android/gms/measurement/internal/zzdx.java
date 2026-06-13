package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdx extends com.google.android.gms.internal.measurement.zzbm implements zzdz {
    public zzdx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final String zzd(zzp zzpVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzpVar);
        Parcel parcelR0 = r0(11, parcelQ0);
        String string = parcelR0.readString();
        parcelR0.recycle();
        return string;
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final List<zzkq> zze(zzp zzpVar, boolean z) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzpVar);
        com.google.android.gms.internal.measurement.zzbo.zzc(parcelQ0, z);
        Parcel parcelR0 = r0(7, parcelQ0);
        ArrayList arrayListCreateTypedArrayList = parcelR0.createTypedArrayList(zzkq.CREATOR);
        parcelR0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final List<zzab> zzf(String str, String str2, zzp zzpVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        parcelQ0.writeString(str2);
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzpVar);
        Parcel parcelR0 = r0(16, parcelQ0);
        ArrayList arrayListCreateTypedArrayList = parcelR0.createTypedArrayList(zzab.CREATOR);
        parcelR0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final List<zzab> zzg(String str, String str2, String str3) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(null);
        parcelQ0.writeString(str2);
        parcelQ0.writeString(str3);
        Parcel parcelR0 = r0(17, parcelQ0);
        ArrayList arrayListCreateTypedArrayList = parcelR0.createTypedArrayList(zzab.CREATOR);
        parcelR0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final List<zzkq> zzh(String str, String str2, boolean z, zzp zzpVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        parcelQ0.writeString(str2);
        com.google.android.gms.internal.measurement.zzbo.zzc(parcelQ0, z);
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzpVar);
        Parcel parcelR0 = r0(14, parcelQ0);
        ArrayList arrayListCreateTypedArrayList = parcelR0.createTypedArrayList(zzkq.CREATOR);
        parcelR0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final List<zzkq> zzi(String str, String str2, String str3, boolean z) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(null);
        parcelQ0.writeString(str2);
        parcelQ0.writeString(str3);
        com.google.android.gms.internal.measurement.zzbo.zzc(parcelQ0, z);
        Parcel parcelR0 = r0(15, parcelQ0);
        ArrayList arrayListCreateTypedArrayList = parcelR0.createTypedArrayList(zzkq.CREATOR);
        parcelR0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final void zzj(zzp zzpVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzpVar);
        s0(4, parcelQ0);
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final void zzk(zzat zzatVar, zzp zzpVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzatVar);
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzpVar);
        s0(1, parcelQ0);
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final void zzl(zzat zzatVar, String str, String str2) {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final void zzm(zzp zzpVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzpVar);
        s0(18, parcelQ0);
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final void zzn(zzab zzabVar, zzp zzpVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzabVar);
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzpVar);
        s0(12, parcelQ0);
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final void zzo(zzab zzabVar) {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final void zzp(zzp zzpVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzpVar);
        s0(20, parcelQ0);
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final void zzq(long j, String str, String str2, String str3) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeLong(j);
        parcelQ0.writeString(str);
        parcelQ0.writeString(str2);
        parcelQ0.writeString(str3);
        s0(10, parcelQ0);
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final void zzr(Bundle bundle, zzp zzpVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, bundle);
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzpVar);
        s0(19, parcelQ0);
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final void zzs(zzp zzpVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzpVar);
        s0(6, parcelQ0);
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final void zzt(zzkq zzkqVar, zzp zzpVar) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzkqVar);
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzpVar);
        s0(2, parcelQ0);
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    public final byte[] zzu(zzat zzatVar, String str) {
        Parcel parcelQ0 = q0();
        com.google.android.gms.internal.measurement.zzbo.zzd(parcelQ0, zzatVar);
        parcelQ0.writeString(str);
        Parcel parcelR0 = r0(9, parcelQ0);
        byte[] bArrCreateByteArray = parcelR0.createByteArray();
        parcelR0.recycle();
        return bArrCreateByteArray;
    }
}
