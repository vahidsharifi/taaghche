package com.google.android.gms.maps.internal;

import android.location.Location;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.TileOverlayOptions;

/* JADX INFO: loaded from: classes2.dex */
public final class zzg extends com.google.android.gms.internal.maps.zza implements IGoogleMapDelegate {
    public zzg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final com.google.android.gms.internal.maps.zzl addCircle(CircleOptions circleOptions) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, circleOptions);
        Parcel parcelQ0 = q0(35, parcelR0);
        com.google.android.gms.internal.maps.zzl zzlVarZzb = com.google.android.gms.internal.maps.zzk.zzb(parcelQ0.readStrongBinder());
        parcelQ0.recycle();
        return zzlVarZzb;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final com.google.android.gms.internal.maps.zzo addGroundOverlay(GroundOverlayOptions groundOverlayOptions) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, groundOverlayOptions);
        Parcel parcelQ0 = q0(12, parcelR0);
        com.google.android.gms.internal.maps.zzo zzoVarZzb = com.google.android.gms.internal.maps.zzn.zzb(parcelQ0.readStrongBinder());
        parcelQ0.recycle();
        return zzoVarZzb;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final com.google.android.gms.internal.maps.zzx addMarker(MarkerOptions markerOptions) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, markerOptions);
        Parcel parcelQ0 = q0(11, parcelR0);
        com.google.android.gms.internal.maps.zzx zzxVarZzb = com.google.android.gms.internal.maps.zzw.zzb(parcelQ0.readStrongBinder());
        parcelQ0.recycle();
        return zzxVarZzb;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final com.google.android.gms.internal.maps.zzaa addPolygon(PolygonOptions polygonOptions) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, polygonOptions);
        Parcel parcelQ0 = q0(10, parcelR0);
        com.google.android.gms.internal.maps.zzaa zzaaVarZzb = com.google.android.gms.internal.maps.zzz.zzb(parcelQ0.readStrongBinder());
        parcelQ0.recycle();
        return zzaaVarZzb;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final com.google.android.gms.internal.maps.zzad addPolyline(PolylineOptions polylineOptions) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, polylineOptions);
        Parcel parcelQ0 = q0(9, parcelR0);
        com.google.android.gms.internal.maps.zzad zzadVarZzb = com.google.android.gms.internal.maps.zzac.zzb(parcelQ0.readStrongBinder());
        parcelQ0.recycle();
        return zzadVarZzb;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final com.google.android.gms.internal.maps.zzag addTileOverlay(TileOverlayOptions tileOverlayOptions) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, tileOverlayOptions);
        Parcel parcelQ0 = q0(13, parcelR0);
        com.google.android.gms.internal.maps.zzag zzagVarZzb = com.google.android.gms.internal.maps.zzaf.zzb(parcelQ0.readStrongBinder());
        parcelQ0.recycle();
        return zzagVarZzb;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void animateCamera(IObjectWrapper iObjectWrapper) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, iObjectWrapper);
        s0(5, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void animateCameraWithCallback(IObjectWrapper iObjectWrapper, zzd zzdVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, iObjectWrapper);
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzdVar);
        s0(6, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void animateCameraWithDurationAndCallback(IObjectWrapper iObjectWrapper, int i, zzd zzdVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, iObjectWrapper);
        parcelR0.writeInt(i);
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzdVar);
        s0(7, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void clear() {
        s0(14, r0());
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final CameraPosition getCameraPosition() {
        Parcel parcelQ0 = q0(1, r0());
        CameraPosition cameraPosition = (CameraPosition) com.google.android.gms.internal.maps.zzc.zza(parcelQ0, CameraPosition.CREATOR);
        parcelQ0.recycle();
        return cameraPosition;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final com.google.android.gms.internal.maps.zzr getFocusedBuilding() {
        Parcel parcelQ0 = q0(44, r0());
        com.google.android.gms.internal.maps.zzr zzrVarZzb = com.google.android.gms.internal.maps.zzq.zzb(parcelQ0.readStrongBinder());
        parcelQ0.recycle();
        return zzrVarZzb;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void getMapAsync(zzar zzarVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzarVar);
        s0(53, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final int getMapType() {
        Parcel parcelQ0 = q0(15, r0());
        int i = parcelQ0.readInt();
        parcelQ0.recycle();
        return i;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final float getMaxZoomLevel() {
        Parcel parcelQ0 = q0(2, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final float getMinZoomLevel() {
        Parcel parcelQ0 = q0(3, r0());
        float f = parcelQ0.readFloat();
        parcelQ0.recycle();
        return f;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final Location getMyLocation() {
        Parcel parcelQ0 = q0(23, r0());
        Location location = (Location) com.google.android.gms.internal.maps.zzc.zza(parcelQ0, Location.CREATOR);
        parcelQ0.recycle();
        return location;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final IProjectionDelegate getProjection() {
        IProjectionDelegate zzbsVar;
        Parcel parcelQ0 = q0(26, r0());
        IBinder strongBinder = parcelQ0.readStrongBinder();
        if (strongBinder == null) {
            zzbsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IProjectionDelegate");
            zzbsVar = iInterfaceQueryLocalInterface instanceof IProjectionDelegate ? (IProjectionDelegate) iInterfaceQueryLocalInterface : new zzbs(strongBinder);
        }
        parcelQ0.recycle();
        return zzbsVar;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final IUiSettingsDelegate getUiSettings() {
        IUiSettingsDelegate zzbyVar;
        Parcel parcelQ0 = q0(25, r0());
        IBinder strongBinder = parcelQ0.readStrongBinder();
        if (strongBinder == null) {
            zzbyVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
            zzbyVar = iInterfaceQueryLocalInterface instanceof IUiSettingsDelegate ? (IUiSettingsDelegate) iInterfaceQueryLocalInterface : new zzby(strongBinder);
        }
        parcelQ0.recycle();
        return zzbyVar;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final boolean isBuildingsEnabled() {
        Parcel parcelQ0 = q0(40, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final boolean isIndoorEnabled() {
        Parcel parcelQ0 = q0(19, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final boolean isMyLocationEnabled() {
        Parcel parcelQ0 = q0(21, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final boolean isTrafficEnabled() {
        Parcel parcelQ0 = q0(17, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void moveCamera(IObjectWrapper iObjectWrapper) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, iObjectWrapper);
        s0(4, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void onCreate(Bundle bundle) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, bundle);
        s0(54, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void onDestroy() {
        s0(57, r0());
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void onEnterAmbient(Bundle bundle) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, bundle);
        s0(81, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void onExitAmbient() {
        s0(82, r0());
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void onLowMemory() {
        s0(58, r0());
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void onPause() {
        s0(56, r0());
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void onResume() {
        s0(55, r0());
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void onSaveInstanceState(Bundle bundle) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, bundle);
        Parcel parcelQ0 = q0(60, parcelR0);
        if (parcelQ0.readInt() != 0) {
            bundle.readFromParcel(parcelQ0);
        }
        parcelQ0.recycle();
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void onStart() {
        s0(101, r0());
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void onStop() {
        s0(102, r0());
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void resetMinMaxZoomPreference() {
        s0(94, r0());
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setBuildingsEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(41, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setContentDescription(String str) {
        Parcel parcelR0 = r0();
        parcelR0.writeString(str);
        s0(61, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final boolean setIndoorEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        Parcel parcelQ0 = q0(20, parcelR0);
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setInfoWindowAdapter(zzi zziVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zziVar);
        s0(33, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setLatLngBoundsForCameraTarget(LatLngBounds latLngBounds) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, latLngBounds);
        s0(95, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setLocationSource(ILocationSourceDelegate iLocationSourceDelegate) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, iLocationSourceDelegate);
        s0(24, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final boolean setMapStyle(MapStyleOptions mapStyleOptions) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, mapStyleOptions);
        Parcel parcelQ0 = q0(91, parcelR0);
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setMapType(int i) {
        Parcel parcelR0 = r0();
        parcelR0.writeInt(i);
        s0(16, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setMaxZoomPreference(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(93, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setMinZoomPreference(float f) {
        Parcel parcelR0 = r0();
        parcelR0.writeFloat(f);
        s0(92, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setMyLocationEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(22, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnCameraChangeListener(zzn zznVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zznVar);
        s0(27, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnCameraIdleListener(zzp zzpVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzpVar);
        s0(99, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnCameraMoveCanceledListener(zzr zzrVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzrVar);
        s0(98, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnCameraMoveListener(zzt zztVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zztVar);
        s0(97, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnCameraMoveStartedListener(zzv zzvVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzvVar);
        s0(96, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnCircleClickListener(zzx zzxVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzxVar);
        s0(89, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnGroundOverlayClickListener(zzz zzzVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzzVar);
        s0(83, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnIndoorStateChangeListener(zzab zzabVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzabVar);
        s0(45, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnInfoWindowClickListener(zzad zzadVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzadVar);
        s0(32, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnInfoWindowCloseListener(zzaf zzafVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzafVar);
        s0(86, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnInfoWindowLongClickListener(zzah zzahVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzahVar);
        s0(84, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnMapClickListener(zzal zzalVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzalVar);
        s0(28, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnMapLoadedCallback(zzan zzanVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzanVar);
        s0(42, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnMapLongClickListener(zzap zzapVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzapVar);
        s0(29, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnMarkerClickListener(zzat zzatVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzatVar);
        s0(30, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnMarkerDragListener(zzav zzavVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzavVar);
        s0(31, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnMyLocationButtonClickListener(zzax zzaxVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzaxVar);
        s0(37, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnMyLocationChangeListener(zzaz zzazVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzazVar);
        s0(36, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnMyLocationClickListener(zzbb zzbbVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzbbVar);
        s0(107, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnPoiClickListener(zzbd zzbdVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzbdVar);
        s0(80, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnPolygonClickListener(zzbf zzbfVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzbfVar);
        s0(85, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setOnPolylineClickListener(zzbh zzbhVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzbhVar);
        s0(87, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setPadding(int i, int i2, int i3, int i4) {
        Parcel parcelR0 = r0();
        parcelR0.writeInt(i);
        parcelR0.writeInt(i2);
        parcelR0.writeInt(i3);
        parcelR0.writeInt(i4);
        s0(39, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setTrafficEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(18, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void setWatermarkEnabled(boolean z) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzc(parcelR0, z);
        s0(51, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void snapshot(zzbu zzbuVar, IObjectWrapper iObjectWrapper) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzbuVar);
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, iObjectWrapper);
        s0(38, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void snapshotForTest(zzbu zzbuVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzbuVar);
        s0(71, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final void stopAnimation() {
        s0(8, r0());
    }

    @Override // com.google.android.gms.maps.internal.IGoogleMapDelegate
    public final boolean useViewLifecycleWhenInFragment() {
        Parcel parcelQ0 = q0(59, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }
}
