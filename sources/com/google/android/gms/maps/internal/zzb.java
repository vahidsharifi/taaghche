package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import defpackage.s6;

/* JADX INFO: loaded from: classes2.dex */
public final class zzb extends com.google.android.gms.internal.maps.zza implements ICameraUpdateFactoryDelegate {
    public zzb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper newCameraPosition(CameraPosition cameraPosition) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, cameraPosition);
        return s6.a(q0(7, parcelR0));
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper newLatLng(LatLng latLng) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, latLng);
        return s6.a(q0(8, parcelR0));
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper newLatLngBounds(LatLngBounds latLngBounds, int i) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, latLngBounds);
        parcelR0.writeInt(i);
        return s6.a(q0(10, parcelR0));
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper newLatLngBoundsWithSize(LatLngBounds latLngBounds, int i, int i2, int i3) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, latLngBounds);
        parcelR0.writeInt(i);
        parcelR0.writeInt(i2);
        parcelR0.writeInt(i3);
        return s6.a(q0(11, parcelR0));
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper newLatLngZoom(LatLng latLng, float f) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, latLng);
        parcelR0.writeFloat(f);
        return s6.a(q0(9, parcelR0));
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper scrollBy(float f, float f2) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        parcelR0.writeFloat(f2);
        return s6.a(q0(3, parcelR0));
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper zoomBy(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        return s6.a(q0(5, parcelR0));
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper zoomByWithFocus(float f, int i, int i2) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        parcelR0.writeInt(i);
        parcelR0.writeInt(i2);
        return s6.a(q0(6, parcelR0));
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper zoomIn() {
        return s6.a(q0(1, r0()));
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper zoomOut() {
        return s6.a(q0(2, r0()));
    }

    @Override // com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate
    public final IObjectWrapper zoomTo(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        return s6.a(q0(4, parcelR0));
    }
}
