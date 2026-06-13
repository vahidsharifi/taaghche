package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes2.dex */
public final class zzby extends com.google.android.gms.internal.maps.zza implements IUiSettingsDelegate {
    public zzby(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isCompassEnabled() {
        Parcel parcelQ0 = q0(10, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isIndoorLevelPickerEnabled() {
        Parcel parcelQ0 = q0(17, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isMapToolbarEnabled() {
        Parcel parcelQ0 = q0(19, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isMyLocationButtonEnabled() {
        Parcel parcelQ0 = q0(11, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isRotateGesturesEnabled() {
        Parcel parcelQ0 = q0(15, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isScrollGesturesEnabled() {
        Parcel parcelQ0 = q0(12, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isScrollGesturesEnabledDuringRotateOrZoom() {
        Parcel parcelQ0 = q0(21, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isTiltGesturesEnabled() {
        Parcel parcelQ0 = q0(14, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isZoomControlsEnabled() {
        Parcel parcelQ0 = q0(9, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isZoomGesturesEnabled() {
        Parcel parcelQ0 = q0(13, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setAllGesturesEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(8, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setCompassEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(2, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setIndoorLevelPickerEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(16, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setMapToolbarEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(18, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setMyLocationButtonEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(3, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setRotateGesturesEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(7, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setScrollGesturesEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(4, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setScrollGesturesEnabledDuringRotateOrZoom(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(20, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setTiltGesturesEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(6, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setZoomControlsEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(1, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setZoomGesturesEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(5, parcelR0);
    }
}
