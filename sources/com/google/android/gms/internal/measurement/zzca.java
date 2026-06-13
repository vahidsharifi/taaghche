package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzca extends zzbm implements zzcc {
    public zzca(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void beginAdUnitExposure(String str, long j) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        parcelQ0.writeLong(j);
        s0(23, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        parcelQ0.writeString(str2);
        zzbo.zzd(parcelQ0, bundle);
        s0(9, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void clearMeasurementEnabled(long j) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeLong(j);
        s0(43, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void endAdUnitExposure(String str, long j) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        parcelQ0.writeLong(j);
        s0(24, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void generateEventId(zzcf zzcfVar) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, zzcfVar);
        s0(22, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getAppInstanceId(zzcf zzcfVar) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, zzcfVar);
        s0(20, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getCachedAppInstanceId(zzcf zzcfVar) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, zzcfVar);
        s0(19, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getConditionalUserProperties(String str, String str2, zzcf zzcfVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        parcelQ0.writeString(str2);
        zzbo.zze(parcelQ0, zzcfVar);
        s0(10, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getCurrentScreenClass(zzcf zzcfVar) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, zzcfVar);
        s0(17, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getCurrentScreenName(zzcf zzcfVar) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, zzcfVar);
        s0(16, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getGmpAppId(zzcf zzcfVar) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, zzcfVar);
        s0(21, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getMaxUserProperties(String str, zzcf zzcfVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        zzbo.zze(parcelQ0, zzcfVar);
        s0(6, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getTestFlag(zzcf zzcfVar, int i) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, zzcfVar);
        parcelQ0.writeInt(i);
        s0(38, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void getUserProperties(String str, String str2, boolean z, zzcf zzcfVar) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        parcelQ0.writeString(str2);
        zzbo.zzc(parcelQ0, z);
        zzbo.zze(parcelQ0, zzcfVar);
        s0(5, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void initForTests(Map map) {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void initialize(IObjectWrapper iObjectWrapper, zzcl zzclVar, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, iObjectWrapper);
        zzbo.zzd(parcelQ0, zzclVar);
        parcelQ0.writeLong(j);
        s0(1, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void isDataCollectionEnabled(zzcf zzcfVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        parcelQ0.writeString(str2);
        zzbo.zzd(parcelQ0, bundle);
        zzbo.zzc(parcelQ0, z);
        zzbo.zzc(parcelQ0, z2);
        parcelQ0.writeLong(j);
        s0(2, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void logEventAndBundle(String str, String str2, Bundle bundle, zzcf zzcfVar, long j) {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void logHealthData(int i, String str, IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeInt(5);
        parcelQ0.writeString(str);
        zzbo.zze(parcelQ0, iObjectWrapper);
        zzbo.zze(parcelQ0, iObjectWrapper2);
        zzbo.zze(parcelQ0, iObjectWrapper3);
        s0(33, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityCreated(IObjectWrapper iObjectWrapper, Bundle bundle, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, iObjectWrapper);
        zzbo.zzd(parcelQ0, bundle);
        parcelQ0.writeLong(j);
        s0(27, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityDestroyed(IObjectWrapper iObjectWrapper, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, iObjectWrapper);
        parcelQ0.writeLong(j);
        s0(28, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityPaused(IObjectWrapper iObjectWrapper, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, iObjectWrapper);
        parcelQ0.writeLong(j);
        s0(29, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityResumed(IObjectWrapper iObjectWrapper, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, iObjectWrapper);
        parcelQ0.writeLong(j);
        s0(30, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper, zzcf zzcfVar, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, iObjectWrapper);
        zzbo.zze(parcelQ0, zzcfVar);
        parcelQ0.writeLong(j);
        s0(31, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityStarted(IObjectWrapper iObjectWrapper, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, iObjectWrapper);
        parcelQ0.writeLong(j);
        s0(25, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void onActivityStopped(IObjectWrapper iObjectWrapper, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, iObjectWrapper);
        parcelQ0.writeLong(j);
        s0(26, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void performAction(Bundle bundle, zzcf zzcfVar, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zzd(parcelQ0, bundle);
        zzbo.zze(parcelQ0, zzcfVar);
        parcelQ0.writeLong(j);
        s0(32, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void registerOnMeasurementEventListener(zzci zzciVar) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, zzciVar);
        s0(35, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void resetAnalyticsData(long j) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeLong(j);
        s0(12, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setConditionalUserProperty(Bundle bundle, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zzd(parcelQ0, bundle);
        parcelQ0.writeLong(j);
        s0(8, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setConsent(Bundle bundle, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zzd(parcelQ0, bundle);
        parcelQ0.writeLong(j);
        s0(44, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setConsentThirdParty(Bundle bundle, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zzd(parcelQ0, bundle);
        parcelQ0.writeLong(j);
        s0(45, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setCurrentScreen(IObjectWrapper iObjectWrapper, String str, String str2, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, iObjectWrapper);
        parcelQ0.writeString(str);
        parcelQ0.writeString(str2);
        parcelQ0.writeLong(j);
        s0(15, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setDataCollectionEnabled(boolean z) {
        Parcel parcelQ0 = q0();
        zzbo.zzc(parcelQ0, z);
        s0(39, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setDefaultEventParameters(Bundle bundle) {
        Parcel parcelQ0 = q0();
        zzbo.zzd(parcelQ0, bundle);
        s0(42, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setEventInterceptor(zzci zzciVar) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, zzciVar);
        s0(34, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setInstanceIdProvider(zzck zzckVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setMeasurementEnabled(boolean z, long j) {
        Parcel parcelQ0 = q0();
        zzbo.zzc(parcelQ0, z);
        parcelQ0.writeLong(j);
        s0(11, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setMinimumSessionDuration(long j) {
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setSessionTimeoutDuration(long j) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeLong(j);
        s0(14, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setUserId(String str, long j) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        parcelQ0.writeLong(j);
        s0(7, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void setUserProperty(String str, String str2, IObjectWrapper iObjectWrapper, boolean z, long j) {
        Parcel parcelQ0 = q0();
        parcelQ0.writeString(str);
        parcelQ0.writeString(str2);
        zzbo.zze(parcelQ0, iObjectWrapper);
        zzbo.zzc(parcelQ0, z);
        parcelQ0.writeLong(j);
        s0(4, parcelQ0);
    }

    @Override // com.google.android.gms.internal.measurement.zzcc
    public final void unregisterOnMeasurementEventListener(zzci zzciVar) {
        Parcel parcelQ0 = q0();
        zzbo.zze(parcelQ0, zzciVar);
        s0(36, parcelQ0);
    }
}
