package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzjo;
import defpackage.mk4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzjp<T extends Context & zzjo> {
    public final T a;

    public zzjp(T t) {
        Preconditions.checkNotNull(t);
        this.a = t;
    }

    public final zzei a() {
        return zzfs.zzp(this.a, null, null).zzay();
    }

    @MainThread
    public final int zza(final Intent intent, int i, final int i2) {
        zzfs zzfsVarZzp = zzfs.zzp(this.a, null, null);
        final zzei zzeiVarZzay = zzfsVarZzp.zzay();
        if (intent == null) {
            zzeiVarZzay.zzk().zza("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        zzfsVarZzp.zzaw();
        zzeiVarZzay.zzj().zzc("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            zzh(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjl
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzc(i2, zzeiVarZzay, intent);
                }
            });
        }
        return 2;
    }

    @MainThread
    public final IBinder zzb(Intent intent) {
        if (intent == null) {
            a().zzd().zza("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzgk(zzkn.zzt(this.a), null);
        }
        a().zzk().zzb("onBind received unknown action", action);
        return null;
    }

    public final /* synthetic */ void zzc(int i, zzei zzeiVar, Intent intent) {
        if (this.a.zzc(i)) {
            zzeiVar.zzj().zzb("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            a().zzj().zza("Completed wakeful intent.");
            this.a.zza(intent);
        }
    }

    public final /* synthetic */ void zzd(zzei zzeiVar, JobParameters jobParameters) {
        zzeiVar.zzj().zza("AppMeasurementJobService processed last upload request.");
        this.a.zzb(jobParameters, false);
    }

    @MainThread
    public final void zze() {
        zzfs zzfsVarZzp = zzfs.zzp(this.a, null, null);
        zzei zzeiVarZzay = zzfsVarZzp.zzay();
        zzfsVarZzp.zzaw();
        zzeiVarZzay.zzj().zza("Local AppMeasurementService is starting up");
    }

    @MainThread
    public final void zzf() {
        zzfs zzfsVarZzp = zzfs.zzp(this.a, null, null);
        zzei zzeiVarZzay = zzfsVarZzp.zzay();
        zzfsVarZzp.zzaw();
        zzeiVarZzay.zzj().zza("Local AppMeasurementService is shutting down");
    }

    @MainThread
    public final void zzg(Intent intent) {
        if (intent == null) {
            a().zzd().zza("onRebind called with null intent");
        } else {
            a().zzj().zzb("onRebind called. action", intent.getAction());
        }
    }

    public final void zzh(Runnable runnable) {
        zzkn zzknVarZzt = zzkn.zzt(this.a);
        zzknVarZzt.zzaz().zzp(new mk4(zzknVarZzt, runnable));
    }

    @TargetApi(24)
    @MainThread
    public final boolean zzi(final JobParameters jobParameters) {
        zzfs zzfsVarZzp = zzfs.zzp(this.a, null, null);
        final zzei zzeiVarZzay = zzfsVarZzp.zzay();
        String string = jobParameters.getExtras().getString("action");
        zzfsVarZzp.zzaw();
        zzeiVarZzay.zzj().zzb("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        zzh(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjm
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzd(zzeiVarZzay, jobParameters);
            }
        });
        return true;
    }

    @MainThread
    public final boolean zzj(Intent intent) {
        if (intent == null) {
            a().zzd().zza("onUnbind called with null intent");
            return true;
        }
        a().zzj().zzb("onUnbind called for intent. action", intent.getAction());
        return true;
    }
}
