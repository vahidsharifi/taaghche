package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.GuardedBy;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import defpackage.ex3;
import defpackage.mg4;
import defpackage.p94;
import defpackage.sl4;
import defpackage.ul4;
import defpackage.vl4;
import defpackage.vn4;
import defpackage.wl4;
import defpackage.xo4;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzij extends mg4 {
    public volatile zzic c;
    public volatile zzic d;

    @VisibleForTesting
    public zzic e;
    public final Map<Activity, zzic> f;

    @GuardedBy("activityLock")
    public Activity g;

    @GuardedBy("activityLock")
    public volatile boolean h;
    public volatile zzic i;
    public zzic j;

    @GuardedBy("activityLock")
    public boolean k;
    public final Object l;

    @GuardedBy("this")
    public String m;

    public zzij(zzfs zzfsVar) {
        super(zzfsVar);
        this.l = new Object();
        this.f = new ConcurrentHashMap();
    }

    @Override // defpackage.mg4
    public final boolean b() {
        return false;
    }

    @MainThread
    public final void c(Activity activity, zzic zzicVar, boolean z) {
        zzic zzicVar2;
        zzic zzicVar3 = this.c == null ? this.d : this.c;
        if (zzicVar.zzb == null) {
            zzicVar2 = new zzic(zzicVar.zza, activity != null ? f(activity.getClass()) : null, zzicVar.zzc, zzicVar.zze, zzicVar.zzf);
        } else {
            zzicVar2 = zzicVar;
        }
        this.d = this.c;
        this.c = zzicVar2;
        this.a.zzaz().zzp(new sl4(this, zzicVar2, zzicVar3, this.a.zzav().elapsedRealtime(), z));
    }

    @WorkerThread
    public final void d(zzic zzicVar, zzic zzicVar2, long j, boolean z, Bundle bundle) {
        long j2;
        long j3;
        zzg();
        boolean z2 = false;
        boolean z3 = (zzicVar2 != null && zzicVar2.zzc == zzicVar.zzc && zzku.E(zzicVar2.zzb, zzicVar.zzb) && zzku.E(zzicVar2.zza, zzicVar.zza)) ? false : true;
        if (z && this.e != null) {
            z2 = true;
        }
        if (z3) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            zzku.zzJ(zzicVar, bundle2, true);
            if (zzicVar2 != null) {
                String str = zzicVar2.zza;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = zzicVar2.zzb;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", zzicVar2.zzc);
            }
            if (z2) {
                vn4 vn4Var = this.a.zzu().e;
                long j4 = j - vn4Var.b;
                vn4Var.b = j;
                if (j4 > 0) {
                    this.a.zzv().i(bundle2, j4);
                }
            }
            if (!this.a.zzf().zzu()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != zzicVar.zze ? TtmlNode.TEXT_EMPHASIS_AUTO : SettingsJsonConstants.APP_KEY;
            long jCurrentTimeMillis = this.a.zzav().currentTimeMillis();
            if (zzicVar.zze) {
                j2 = jCurrentTimeMillis;
                long j5 = zzicVar.zzf;
                if (j5 != 0) {
                    j3 = j5;
                }
                this.a.zzq().d(str3, "_vs", j3, bundle2);
            } else {
                j2 = jCurrentTimeMillis;
            }
            j3 = j2;
            this.a.zzq().d(str3, "_vs", j3, bundle2);
        }
        if (z2) {
            e(this.e, true, j);
        }
        this.e = zzicVar;
        if (zzicVar.zze) {
            this.j = zzicVar;
        }
        zzjj zzjjVarZzt = this.a.zzt();
        zzjjVarZzt.zzg();
        zzjjVarZzt.zza();
        zzjjVarZzt.j(new xo4(zzjjVarZzt, zzicVar, 3));
    }

    @WorkerThread
    public final void e(zzic zzicVar, boolean z, long j) {
        this.a.zzd().zzf(this.a.zzav().elapsedRealtime());
        if (!this.a.zzu().e.a(zzicVar != null && zzicVar.a, z, j) || zzicVar == null) {
            return;
        }
        zzicVar.a = false;
    }

    @VisibleForTesting
    public final String f(Class cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        int length = strArrSplit.length;
        String str = length > 0 ? strArrSplit[length - 1] : "";
        int length2 = str.length();
        this.a.zzf();
        if (length2 <= 100) {
            return str;
        }
        this.a.zzf();
        return str.substring(0, 100);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map<android.app.Activity, com.google.android.gms.measurement.internal.zzic>, java.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.Map<android.app.Activity, com.google.android.gms.measurement.internal.zzic>, java.util.concurrent.ConcurrentHashMap] */
    @MainThread
    public final zzic g(@NonNull Activity activity) {
        Preconditions.checkNotNull(activity);
        zzic zzicVar = (zzic) this.f.get(activity);
        if (zzicVar == null) {
            zzic zzicVar2 = new zzic(null, f(activity.getClass()), this.a.zzv().zzq());
            this.f.put(activity, zzicVar2);
            zzicVar = zzicVar2;
        }
        return this.i != null ? this.i : zzicVar;
    }

    public final zzic zzi() {
        return this.c;
    }

    @WorkerThread
    public final zzic zzj(boolean z) {
        zza();
        zzg();
        if (!z) {
            return this.e;
        }
        zzic zzicVar = this.e;
        return zzicVar != null ? zzicVar : this.j;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.Map<android.app.Activity, com.google.android.gms.measurement.internal.zzic>, java.util.concurrent.ConcurrentHashMap] */
    @MainThread
    public final void zzr(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.a.zzf().zzu() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f.put(activity, new zzic(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Map<android.app.Activity, com.google.android.gms.measurement.internal.zzic>, java.util.concurrent.ConcurrentHashMap] */
    @MainThread
    public final void zzs(Activity activity) {
        synchronized (this.l) {
            if (activity == this.g) {
                this.g = null;
            }
        }
        if (this.a.zzf().zzu()) {
            this.f.remove(activity);
        }
    }

    @MainThread
    public final void zzt(Activity activity) {
        synchronized (this.l) {
            this.k = false;
            this.h = true;
        }
        long jElapsedRealtime = this.a.zzav().elapsedRealtime();
        if (!this.a.zzf().zzu()) {
            this.c = null;
            this.a.zzaz().zzp(new ul4(this, jElapsedRealtime));
        } else {
            zzic zzicVarG = g(activity);
            this.d = this.c;
            this.c = null;
            this.a.zzaz().zzp(new vl4(this, zzicVarG, jElapsedRealtime));
        }
    }

    @MainThread
    public final void zzu(Activity activity) {
        int i;
        synchronized (this.l) {
            i = 1;
            this.k = true;
            if (activity != this.g) {
                synchronized (this.l) {
                    this.g = activity;
                    this.h = false;
                }
                if (this.a.zzf().zzu()) {
                    this.i = null;
                    this.a.zzaz().zzp(new wl4(this));
                }
            }
        }
        if (!this.a.zzf().zzu()) {
            this.c = this.i;
            this.a.zzaz().zzp(new ex3(this, i));
        } else {
            c(activity, g(activity), false);
            zzd zzdVarZzd = this.a.zzd();
            zzdVarZzd.a.zzaz().zzp(new p94(zzdVarZzd, zzdVarZzd.a.zzav().elapsedRealtime()));
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map<android.app.Activity, com.google.android.gms.measurement.internal.zzic>, java.util.concurrent.ConcurrentHashMap] */
    @MainThread
    public final void zzv(Activity activity, Bundle bundle) {
        zzic zzicVar;
        if (!this.a.zzf().zzu() || bundle == null || (zzicVar = (zzic) this.f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", zzicVar.zzc);
        bundle2.putString("name", zzicVar.zza);
        bundle2.putString("referrer_name", zzicVar.zzb);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        if (r1 <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b2, code lost:
    
        if (r1 <= 100) goto L39;
     */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map<android.app.Activity, com.google.android.gms.measurement.internal.zzic>, java.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map<android.app.Activity, com.google.android.gms.measurement.internal.zzic>, java.util.concurrent.ConcurrentHashMap] */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzw(@androidx.annotation.NonNull android.app.Activity r4, @androidx.annotation.Size(max = 36, min = 1) java.lang.String r5, @androidx.annotation.Size(max = 36, min = 1) java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzij.zzw(android.app.Activity, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        if (r2 > 100) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        if (r4 > 100) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzx(android.os.Bundle r13, long r14) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzij.zzx(android.os.Bundle, long):void");
    }

    @WorkerThread
    public final void zzy(String str, zzic zzicVar) {
        zzg();
        synchronized (this) {
            String str2 = this.m;
            if (str2 == null || str2.equals(str) || zzicVar != null) {
                this.m = str;
            }
        }
    }
}
