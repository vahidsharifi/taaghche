package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.core.app.NotificationCompat;
import defpackage.go4;
import defpackage.jm4;
import defpackage.jt0;
import defpackage.v54;

/* JADX INFO: loaded from: classes2.dex */
public final class zzkb extends go4 {
    public final AlarmManager d;
    public jm4 e;
    public Integer f;

    public zzkb(zzkn zzknVar) {
        super(zzknVar);
        this.d = (AlarmManager) this.a.zzau().getSystemService(NotificationCompat.CATEGORY_ALARM);
    }

    @Override // defpackage.go4
    public final void b() {
        AlarmManager alarmManager = this.d;
        if (alarmManager != null) {
            alarmManager.cancel(d());
        }
        if (Build.VERSION.SDK_INT >= 24) {
            zzj();
        }
    }

    public final int c() {
        if (this.f == null) {
            String strValueOf = String.valueOf(this.a.zzau().getPackageName());
            this.f = Integer.valueOf((strValueOf.length() != 0 ? "measurement".concat(strValueOf) : new String("measurement")).hashCode());
        }
        return this.f.intValue();
    }

    public final PendingIntent d() {
        Context contextZzau = this.a.zzau();
        return com.google.android.gms.internal.measurement.zzbs.zza(contextZzau, 0, new Intent().setClassName(contextZzau, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), com.google.android.gms.internal.measurement.zzbs.zza);
    }

    public final v54 e() {
        if (this.e == null) {
            this.e = new jm4(this, this.b.l, 1);
        }
        return this.e;
    }

    public final void zza() {
        a();
        jt0.b(this.a, "Unscheduling upload");
        AlarmManager alarmManager = this.d;
        if (alarmManager != null) {
            alarmManager.cancel(d());
        }
        e().a();
        if (Build.VERSION.SDK_INT >= 24) {
            zzj();
        }
    }

    public final void zzd(long j) {
        a();
        this.a.zzaw();
        Context contextZzau = this.a.zzau();
        if (!zzku.C(contextZzau)) {
            this.a.zzay().zzc().zza("Receiver not registered/enabled");
        }
        if (!zzku.D(contextZzau)) {
            this.a.zzay().zzc().zza("Service not registered/enabled");
        }
        zza();
        this.a.zzay().zzj().zzb("Scheduling upload, millis", Long.valueOf(j));
        long jElapsedRealtime = this.a.zzav().elapsedRealtime() + j;
        this.a.zzf();
        if (j < Math.max(0L, zzdw.zzw.zza(null).longValue())) {
            if (!(e().c != 0)) {
                e().c(j);
            }
        }
        this.a.zzaw();
        if (Build.VERSION.SDK_INT < 24) {
            AlarmManager alarmManager = this.d;
            if (alarmManager != null) {
                this.a.zzf();
                alarmManager.setInexactRepeating(2, jElapsedRealtime, Math.max(zzdw.zzr.zza(null).longValue(), j), d());
                return;
            }
            return;
        }
        Context contextZzau2 = this.a.zzau();
        ComponentName componentName = new ComponentName(contextZzau2, "com.google.android.gms.measurement.AppMeasurementJobService");
        int iC = c();
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
        com.google.android.gms.internal.measurement.zzbt.zza(contextZzau2, new JobInfo.Builder(iC, componentName).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
    }

    @TargetApi(24)
    public final void zzj() {
        JobScheduler jobScheduler = (JobScheduler) this.a.zzau().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(c());
        }
    }
}
