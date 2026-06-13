package com.google.android.gms.analytics;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzbv;
import com.google.android.gms.internal.gtm.zzet;
import com.google.android.gms.internal.gtm.zzeu;
import com.google.android.gms.internal.gtm.zzfa;
import com.google.android.gms.internal.gtm.zzfq;
import com.google.android.gms.internal.gtm.zzfr;
import com.google.android.gms.internal.gtm.zzft;
import defpackage.ft4;
import defpackage.je4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class GoogleAnalytics extends zza {

    @Nullable
    public static List<Runnable> l = new ArrayList();
    public boolean f;
    public Set<ft4> g;
    public boolean h;
    public boolean i;
    public volatile boolean j;
    public boolean k;

    @VisibleForTesting
    public GoogleAnalytics(zzbv zzbvVar) {
        super(zzbvVar);
        this.g = new HashSet();
    }

    @NonNull
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public static GoogleAnalytics getInstance(@NonNull Context context) {
        return zzbv.zzg(context).zzc();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList, java.util.List<java.lang.Runnable>] */
    public static void zzf() {
        synchronized (GoogleAnalytics.class) {
            ?? r1 = l;
            if (r1 != 0) {
                Iterator it = r1.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                l = null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashSet, java.util.Set<ft4>] */
    @VisibleForTesting
    public final void b(Activity activity) {
        String canonicalName;
        for (ft4 ft4Var : this.g) {
            if (ft4Var.b == 0) {
                if (ft4Var.zzC().elapsedRealtime() >= Math.max(1000L, ft4Var.c) + ft4Var.e) {
                    ft4Var.d = true;
                }
            }
            ft4Var.b++;
            if (ft4Var.a) {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    ft4Var.f.setCampaignParamsOnNextHit(intent.getData());
                }
                HashMap map = new HashMap();
                map.put("&t", "screenview");
                Tracker tracker = ft4Var.f;
                zzfr zzfrVar = tracker.g;
                if (zzfrVar != null) {
                    canonicalName = activity.getClass().getCanonicalName();
                    String str = zzfrVar.zzg.get(canonicalName);
                    if (str != null) {
                        canonicalName = str;
                    }
                } else {
                    canonicalName = activity.getClass().getCanonicalName();
                }
                tracker.set("&cd", canonicalName);
                if (TextUtils.isEmpty((CharSequence) map.get("&dr"))) {
                    Preconditions.checkNotNull(activity);
                    Intent intent2 = activity.getIntent();
                    String str2 = null;
                    if (intent2 != null) {
                        String stringExtra = intent2.getStringExtra("android.intent.extra.REFERRER_NAME");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            str2 = stringExtra;
                        }
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        map.put("&dr", str2);
                    }
                }
                ft4Var.f.send(map);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashSet, java.util.Set<ft4>] */
    @VisibleForTesting
    public final void c() {
        for (ft4 ft4Var : this.g) {
            int i = ft4Var.b - 1;
            ft4Var.b = i;
            int iMax = Math.max(0, i);
            ft4Var.b = iMax;
            if (iMax == 0) {
                ft4Var.e = ft4Var.zzC().elapsedRealtime();
            }
        }
    }

    public void dispatchLocalHits() {
        this.d.zzf().zzc();
    }

    @TargetApi(14)
    public void enableAutoActivityReports(@NonNull Application application) {
        if (this.h) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new je4(this));
        this.h = true;
    }

    public boolean getAppOptOut() {
        return this.j;
    }

    @NonNull
    @Deprecated
    public Logger getLogger() {
        return zzfa.zza();
    }

    public boolean isDryRunEnabled() {
        return this.i;
    }

    @NonNull
    public Tracker newTracker(int i) {
        Tracker tracker;
        zzfr zzfrVarZza;
        synchronized (this) {
            tracker = new Tracker(this.d, null);
            if (i > 0 && (zzfrVarZza = new zzfq(this.d).zza(i)) != null) {
                tracker.b(zzfrVarZza);
            }
            tracker.zzX();
        }
        return tracker;
    }

    public void reportActivityStart(@NonNull Activity activity) {
        if (this.h) {
            return;
        }
        b(activity);
    }

    public void reportActivityStop(@NonNull Activity activity) {
        if (this.h) {
            return;
        }
        c();
    }

    public void setAppOptOut(boolean z) {
        this.j = z;
        if (this.j) {
            this.d.zzf().zzg();
        }
    }

    public void setDryRun(boolean z) {
        this.i = z;
    }

    public void setLocalDispatchPeriod(int i) {
        this.d.zzf().zzl(i);
    }

    @Deprecated
    public void setLogger(@NonNull Logger logger) {
        zzfa.zzc(logger);
        if (this.k) {
            return;
        }
        zzet<String> zzetVar = zzeu.zzc;
        zzetVar.zzb();
        new StringBuilder(zzetVar.zzb().length() + 112);
        this.k = true;
    }

    public final void zzg() {
        zzft zzftVarZzq = this.d.zzq();
        zzftVarZzq.zzf();
        if (zzftVarZzq.zze()) {
            setDryRun(zzftVarZzq.zzc());
        }
        zzftVarZzq.zzf();
        this.f = true;
    }

    public final boolean zzj() {
        return this.f;
    }

    @NonNull
    public Tracker newTracker(@NonNull String str) {
        Tracker tracker;
        synchronized (this) {
            tracker = new Tracker(this.d, str);
            tracker.zzX();
        }
        return tracker;
    }
}
