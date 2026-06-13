package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import defpackage.s6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzj extends zza implements zzl {
    public zzj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ICircleDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final boolean zzA() {
        Parcel parcelQ0 = q0(16, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final double zzd() {
        Parcel parcelQ0 = q0(6, r0());
        double d = parcelQ0.readDouble();
        parcelQ0.recycle();
        return d;
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final float zze() {
        Parcel parcelQ0 = q0(8, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final float zzf() {
        Parcel parcelQ0 = q0(14, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final int zzg() {
        Parcel parcelQ0 = q0(12, r0());
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final int zzh() {
        Parcel parcelQ0 = q0(10, r0());
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final int zzi() {
        Parcel parcelQ0 = q0(18, r0());
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final IObjectWrapper zzj() {
        return s6.a(q0(24, r0()));
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final LatLng zzk() {
        Parcel parcelQ0 = q0(4, r0());
        LatLng latLng = (LatLng) zzc.zza(parcelQ0, LatLng.CREATOR);
        parcelQ0.recycle();
        return latLng;
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final String zzl() {
        Parcel parcelQ0 = q0(2, r0());
        String string = parcelQ0.readString();
        parcelQ0.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final List<PatternItem> zzm() {
        Parcel parcelQ0 = q0(22, r0());
        ArrayList arrayListCreateTypedArrayList = parcelQ0.createTypedArrayList(PatternItem.CREATOR);
        parcelQ0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final void zzn() {
        s0(1, r0());
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final void zzo(LatLng latLng) {
        Parcel parcelR0 = r0();
        zzc.zzd(parcelR0, latLng);
        s0(3, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final void zzp(boolean z) {
        Parcel parcelR0 = r0();
        zzc.zzc(parcelR0, z);
        s0(19, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final void zzq(int i) {
        Parcel parcelR0 = r0();
        parcelR0.writeInt(i);
        s0(11, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final void zzr(double d) {
        Parcel parcelR0 = r0();
        parcelR0.writeDouble(d);
        s0(5, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final void zzs(int i) {
        Parcel parcelR0 = r0();
        parcelR0.writeInt(i);
        s0(9, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final void zzt(List<PatternItem> list) {
        Parcel parcelR0 = r0();
        parcelR0.writeTypedList(list);
        s0(21, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final void zzu(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(7, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final void zzv(IObjectWrapper iObjectWrapper) {
        Parcel parcelR0 = r0();
        zzc.zzf(parcelR0, iObjectWrapper);
        s0(23, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final void zzw(boolean z) {
        Parcel parcelR0 = r0();
        zzc.zzc(parcelR0, z);
        s0(15, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final void zzx(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(13, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final boolean zzy(zzl zzlVar) {
        Parcel parcelR0 = r0();
        zzc.zzf(parcelR0, zzlVar);
        Parcel parcelQ0 = q0(17, parcelR0);
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzl
    public final boolean zzz() {
        Parcel parcelQ0 = q0(20, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }
}
