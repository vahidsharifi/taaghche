package com.google.android.gms.maps.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.StreetViewPanoramaOptions;
import defpackage.s6;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbw extends com.google.android.gms.internal.maps.zza implements IStreetViewPanoramaFragmentDelegate {
    public zzbw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final IStreetViewPanoramaDelegate getStreetViewPanorama() {
        IStreetViewPanoramaDelegate zzbvVar;
        Parcel parcelQ0 = q0(1, r0());
        IBinder strongBinder = parcelQ0.readStrongBinder();
        if (strongBinder == null) {
            zzbvVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate");
            zzbvVar = iInterfaceQueryLocalInterface instanceof IStreetViewPanoramaDelegate ? (IStreetViewPanoramaDelegate) iInterfaceQueryLocalInterface : new zzbv(strongBinder);
        }
        parcelQ0.recycle();
        return zzbvVar;
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final void getStreetViewPanoramaAsync(zzbr zzbrVar) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, zzbrVar);
        s0(12, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final boolean isReady() {
        Parcel parcelQ0 = q0(11, r0());
        boolean zZzg = com.google.android.gms.internal.maps.zzc.zzg(parcelQ0);
        parcelQ0.recycle();
        return zZzg;
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final void onCreate(Bundle bundle) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, bundle);
        s0(3, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final IObjectWrapper onCreateView(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, Bundle bundle) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, iObjectWrapper);
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, iObjectWrapper2);
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, bundle);
        return s6.a(q0(4, parcelR0));
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final void onDestroy() {
        s0(8, r0());
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final void onDestroyView() {
        s0(7, r0());
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final void onInflate(IObjectWrapper iObjectWrapper, StreetViewPanoramaOptions streetViewPanoramaOptions, Bundle bundle) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzf(parcelR0, iObjectWrapper);
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, streetViewPanoramaOptions);
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, bundle);
        s0(2, parcelR0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final void onLowMemory() {
        s0(9, r0());
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final void onPause() {
        s0(6, r0());
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final void onResume() {
        s0(5, r0());
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final void onSaveInstanceState(Bundle bundle) {
        Parcel parcelR0 = r0();
        com.google.android.gms.internal.maps.zzc.zzd(parcelR0, bundle);
        Parcel parcelQ0 = q0(10, parcelR0);
        if (parcelQ0.readInt() != 0) {
            bundle.readFromParcel(parcelQ0);
        }
        parcelQ0.recycle();
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final void onStart() {
        s0(13, r0());
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate
    public final void onStop() {
        s0(14, r0());
    }
}
