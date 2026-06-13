package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Size;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.wrappers.Wrappers;
import defpackage.dj4;
import defpackage.r44;
import defpackage.s6;
import java.lang.reflect.InvocationTargetException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class zzaf extends dj4 {
    public Boolean b;
    public r44 c;
    public Boolean d;

    public zzaf(zzfs zzfsVar) {
        super(zzfsVar);
        this.c = new r44() { // from class: com.google.android.gms.measurement.internal.zzad
            @Override // defpackage.r44
            public final String zza(String str, String str2) {
                return null;
            }
        };
    }

    public static final long zzA() {
        return zzdw.zzC.zza(null).longValue();
    }

    public static final long zzz() {
        return zzdw.zzc.zza(null).longValue();
    }

    public final String a(String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            Preconditions.checkNotNull(str2);
            return str2;
        } catch (ClassNotFoundException e) {
            this.a.zzay().zzd().zzb("Could not find SystemProperties class", e);
            return "";
        } catch (IllegalAccessException e2) {
            this.a.zzay().zzd().zzb("Could not access SystemProperties.get()", e2);
            return "";
        } catch (NoSuchMethodException e3) {
            this.a.zzay().zzd().zzb("Could not find SystemProperties.get() method", e3);
            return "";
        } catch (InvocationTargetException e4) {
            this.a.zzay().zzd().zzb("SystemProperties.get() threw an exception", e4);
            return "";
        }
    }

    public final int b(@Size(min = 1) String str) {
        return zzf(str, zzdw.zzG, 500, 2000);
    }

    @VisibleForTesting
    public final Bundle c() {
        try {
            if (this.a.zzau().getPackageManager() == null) {
                this.a.zzay().zzd().zza("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfo = Wrappers.packageManager(this.a.zzau()).getApplicationInfo(this.a.zzau().getPackageName(), 128);
            if (applicationInfo != null) {
                return applicationInfo.metaData;
            }
            this.a.zzay().zzd().zza("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            this.a.zzay().zzd().zzb("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    @VisibleForTesting
    public final Boolean d(@Size(min = 1) String str) {
        Preconditions.checkNotEmpty(str);
        Bundle bundleC = c();
        if (bundleC == null) {
            s6.e(this.a, "Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleC.containsKey(str)) {
            return Boolean.valueOf(bundleC.getBoolean(str));
        }
        return null;
    }

    @WorkerThread
    public final boolean e() {
        if (this.b == null) {
            Boolean boolD = d("app_measurement_lite");
            this.b = boolD;
            if (boolD == null) {
                this.b = Boolean.FALSE;
            }
        }
        return this.b.booleanValue() || !this.a.zzN();
    }

    @WorkerThread
    public final double zza(String str, zzdv<Double> zzdvVar) {
        if (str == null) {
            return zzdvVar.zza(null).doubleValue();
        }
        String strZza = this.c.zza(str, zzdvVar.zzb());
        if (TextUtils.isEmpty(strZza)) {
            return zzdvVar.zza(null).doubleValue();
        }
        try {
            return zzdvVar.zza(Double.valueOf(Double.parseDouble(strZza))).doubleValue();
        } catch (NumberFormatException unused) {
            return zzdvVar.zza(null).doubleValue();
        }
    }

    public final int zzc() {
        zzku zzkuVarZzv = this.a.zzv();
        Boolean bool = zzkuVarZzv.a.zzt().e;
        if (zzkuVarZzv.zzm() < 201500) {
            return (bool == null || bool.booleanValue()) ? 25 : 100;
        }
        return 100;
    }

    public final int zzd(@Size(min = 1) String str) {
        return zzf(str, zzdw.zzH, 25, 100);
    }

    @WorkerThread
    public final int zze(String str, zzdv<Integer> zzdvVar) {
        if (str == null) {
            return zzdvVar.zza(null).intValue();
        }
        String strZza = this.c.zza(str, zzdvVar.zzb());
        if (TextUtils.isEmpty(strZza)) {
            return zzdvVar.zza(null).intValue();
        }
        try {
            return zzdvVar.zza(Integer.valueOf(Integer.parseInt(strZza))).intValue();
        } catch (NumberFormatException unused) {
            return zzdvVar.zza(null).intValue();
        }
    }

    @WorkerThread
    public final int zzf(String str, zzdv<Integer> zzdvVar, int i, int i2) {
        return Math.max(Math.min(zze(str, zzdvVar), i2), i);
    }

    public final long zzh() {
        this.a.zzaw();
        return 42097L;
    }

    @WorkerThread
    public final long zzi(String str, zzdv<Long> zzdvVar) {
        if (str == null) {
            return zzdvVar.zza(null).longValue();
        }
        String strZza = this.c.zza(str, zzdvVar.zzb());
        if (TextUtils.isEmpty(strZza)) {
            return zzdvVar.zza(null).longValue();
        }
        try {
            return zzdvVar.zza(Long.valueOf(Long.parseLong(strZza))).longValue();
        } catch (NumberFormatException unused) {
            return zzdvVar.zza(null).longValue();
        }
    }

    public final String zzl() {
        return a("debug.firebase.analytics.app");
    }

    public final String zzm() {
        return a("debug.deferred.deeplink");
    }

    @WorkerThread
    public final String zzo(String str, zzdv<String> zzdvVar) {
        return str == null ? zzdvVar.zza(null) : zzdvVar.zza(this.c.zza(str, zzdvVar.zzb()));
    }

    public final boolean zzr() {
        Boolean boolD = d("google_analytics_adid_collection_enabled");
        return boolD == null || boolD.booleanValue();
    }

    @WorkerThread
    public final boolean zzs(String str, zzdv<Boolean> zzdvVar) {
        if (str == null) {
            return zzdvVar.zza(null).booleanValue();
        }
        String strZza = this.c.zza(str, zzdvVar.zzb());
        return TextUtils.isEmpty(strZza) ? zzdvVar.zza(null).booleanValue() : zzdvVar.zza(Boolean.valueOf(Boolean.parseBoolean(strZza))).booleanValue();
    }

    public final boolean zzt(String str) {
        return "1".equals(this.c.zza(str, "gaia_collection_enabled"));
    }

    public final boolean zzu() {
        Boolean boolD = d("google_analytics_automatic_screen_reporting_enabled");
        return boolD == null || boolD.booleanValue();
    }

    public final boolean zzv() {
        this.a.zzaw();
        Boolean boolD = d("firebase_analytics_collection_deactivated");
        return boolD != null && boolD.booleanValue();
    }

    public final boolean zzw(String str) {
        return "1".equals(this.c.zza(str, "measurement.event_sampling_enabled"));
    }

    @EnsuresNonNull({"this.isMainProcess"})
    public final boolean zzy() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    ApplicationInfo applicationInfo = this.a.zzau().getApplicationInfo();
                    String myProcessName = ProcessUtils.getMyProcessName();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        boolean z = false;
                        if (str != null && str.equals(myProcessName)) {
                            z = true;
                        }
                        this.d = Boolean.valueOf(z);
                    }
                    if (this.d == null) {
                        this.d = Boolean.TRUE;
                        this.a.zzay().zzd().zza("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.d.booleanValue();
    }
}
