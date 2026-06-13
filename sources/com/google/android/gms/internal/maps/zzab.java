package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.Cap;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import defpackage.s6;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzab extends zza implements zzad {
    public zzab(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IPolylineDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzA(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(9, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final boolean zzB(zzad zzadVar) {
        Parcel parcelR0 = r0();
        zzc.zzf(parcelR0, zzadVar);
        Parcel parcelQ0 = q0(15, parcelR0);
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final boolean zzC() {
        Parcel parcelQ0 = q0(18, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final boolean zzD() {
        Parcel parcelQ0 = q0(14, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final boolean zzE() {
        Parcel parcelQ0 = q0(12, r0());
        boolean zZzg = zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final float zzd() {
        Parcel parcelQ0 = q0(6, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final float zze() {
        Parcel parcelQ0 = q0(10, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final int zzf() {
        Parcel parcelQ0 = q0(8, r0());
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final int zzg() {
        Parcel parcelQ0 = q0(24, r0());
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final int zzh() {
        Parcel parcelQ0 = q0(16, r0());
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final IObjectWrapper zzi() {
        return s6.a(q0(28, r0()));
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final Cap zzj() {
        Parcel parcelQ0 = q0(22, r0());
        Cap cap = (Cap) zzc.zza(parcelQ0, Cap.CREATOR);
        parcelQ0.recycle();
        return cap;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final Cap zzk() {
        Parcel parcelQ0 = q0(20, r0());
        Cap cap = (Cap) zzc.zza(parcelQ0, Cap.CREATOR);
        parcelQ0.recycle();
        return cap;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final String zzl() {
        Parcel parcelQ0 = q0(2, r0());
        String string = parcelQ0.readString();
        parcelQ0.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final List<PatternItem> zzm() {
        Parcel parcelQ0 = q0(26, r0());
        ArrayList arrayListCreateTypedArrayList = parcelQ0.createTypedArrayList(PatternItem.CREATOR);
        parcelQ0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final List<LatLng> zzn() {
        Parcel parcelQ0 = q0(4, r0());
        ArrayList arrayListCreateTypedArrayList = parcelQ0.createTypedArrayList(LatLng.CREATOR);
        parcelQ0.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzo() {
        s0(1, r0());
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzp(boolean z) {
        Parcel parcelR0 = r0();
        zzc.zzc(parcelR0, z);
        s0(17, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzq(int i) {
        Parcel parcelR0 = r0();
        parcelR0.writeInt(i);
        s0(7, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzr(Cap cap) {
        Parcel parcelR0 = r0();
        zzc.zzd(parcelR0, cap);
        s0(21, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzs(boolean z) {
        Parcel parcelR0 = r0();
        zzc.zzc(parcelR0, z);
        s0(13, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzt(int i) {
        Parcel parcelR0 = r0();
        parcelR0.writeInt(i);
        s0(23, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzu(List<PatternItem> list) {
        Parcel parcelR0 = r0();
        parcelR0.writeTypedList(list);
        s0(25, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzv(List<LatLng> list) {
        Parcel parcelR0 = r0();
        parcelR0.writeTypedList(list);
        s0(3, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzw(Cap cap) {
        Parcel parcelR0 = r0();
        zzc.zzd(parcelR0, cap);
        s0(19, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzx(IObjectWrapper iObjectWrapper) {
        Parcel parcelR0 = r0();
        zzc.zzf(parcelR0, iObjectWrapper);
        s0(27, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzy(boolean z) {
        Parcel parcelR0 = r0();
        zzc.zzc(parcelR0, z);
        s0(11, parcelR0);
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final void zzz(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(5, parcelR0);
    }
}
