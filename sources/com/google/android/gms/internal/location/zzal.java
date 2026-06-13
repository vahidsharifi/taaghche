package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.SleepSegmentRequest;
import com.google.android.gms.location.zzbq;

/* JADX INFO: loaded from: classes2.dex */
public final class zzal extends zza implements zzam {
    public zzal(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzd(GeofencingRequest geofencingRequest, PendingIntent pendingIntent, zzak zzakVar) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, geofencingRequest);
        zzc.zzc(parcelQ0, pendingIntent);
        zzc.zzd(parcelQ0, zzakVar);
        s0(57, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zze(PendingIntent pendingIntent, zzak zzakVar, String str) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, pendingIntent);
        zzc.zzd(parcelQ0, zzakVar);
        parcelQ0.writeString(str);
        s0(2, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzf(String[] strArr, zzak zzakVar, String str) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeStringArray(strArr);
        zzc.zzd(parcelQ0, zzakVar);
        parcelQ0.writeString(str);
        s0(3, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzg(zzbq zzbqVar, zzak zzakVar) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, zzbqVar);
        zzc.zzd(parcelQ0, zzakVar);
        s0(74, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzh(long j, boolean z, PendingIntent pendingIntent) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeLong(j);
        zzc.zza(parcelQ0, true);
        zzc.zzc(parcelQ0, pendingIntent);
        s0(5, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzi(ActivityTransitionRequest activityTransitionRequest, PendingIntent pendingIntent, IStatusCallback iStatusCallback) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, activityTransitionRequest);
        zzc.zzc(parcelQ0, pendingIntent);
        zzc.zzd(parcelQ0, iStatusCallback);
        s0(72, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzj(PendingIntent pendingIntent, IStatusCallback iStatusCallback) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, pendingIntent);
        zzc.zzd(parcelQ0, iStatusCallback);
        s0(73, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzk(PendingIntent pendingIntent) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, pendingIntent);
        s0(6, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzl(PendingIntent pendingIntent, IStatusCallback iStatusCallback) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, pendingIntent);
        zzc.zzd(parcelQ0, iStatusCallback);
        s0(69, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final Location zzm() {
        Parcel parcelR0 = r0(7, q0());
        Location location = (Location) zzc.zzb(parcelR0, Location.CREATOR);
        parcelR0.recycle();
        return location;
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final Location zzn(String str) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        Parcel parcelR0 = r0(80, parcelQ0);
        Location location = (Location) zzc.zzb(parcelR0, Location.CREATOR);
        parcelR0.recycle();
        return location;
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzo(zzbc zzbcVar) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, zzbcVar);
        s0(59, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzp(boolean z) {
        Parcel parcelQ0 = q0();
        zzc.zza(parcelQ0, z);
        s0(12, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzq(Location location) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, location);
        s0(13, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzr(zzai zzaiVar) {
        Parcel parcelQ0 = q0();
        zzc.zzd(parcelQ0, zzaiVar);
        s0(67, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final LocationAvailability zzs(String str) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        Parcel parcelR0 = r0(34, parcelQ0);
        LocationAvailability locationAvailability = (LocationAvailability) zzc.zzb(parcelR0, LocationAvailability.CREATOR);
        parcelR0.recycle();
        return locationAvailability;
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzt(LocationSettingsRequest locationSettingsRequest, zzao zzaoVar, String str) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, locationSettingsRequest);
        zzc.zzd(parcelQ0, zzaoVar);
        parcelQ0.writeString(null);
        s0(63, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzu(zzl zzlVar) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, zzlVar);
        s0(75, parcelQ0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzv(PendingIntent pendingIntent, SleepSegmentRequest sleepSegmentRequest, IStatusCallback iStatusCallback) {
        Parcel parcelQ0 = q0();
        zzc.zzc(parcelQ0, pendingIntent);
        zzc.zzc(parcelQ0, sleepSegmentRequest);
        zzc.zzd(parcelQ0, iStatusCallback);
        s0(79, parcelQ0);
    }
}
