package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Pair;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import defpackage.ad4;
import defpackage.bc4;
import defpackage.db4;
import defpackage.ec4;
import defpackage.fb4;
import defpackage.fd4;
import defpackage.ga4;
import defpackage.ib4;
import defpackage.ic4;
import defpackage.id4;
import defpackage.ja4;
import defpackage.ka4;
import defpackage.la4;
import defpackage.lc4;
import defpackage.ld4;
import defpackage.ma4;
import defpackage.mc4;
import defpackage.oa4;
import defpackage.pc4;
import defpackage.pd4;
import defpackage.qa4;
import defpackage.qd4;
import defpackage.qe4;
import defpackage.rb4;
import defpackage.sc4;
import defpackage.ta4;
import defpackage.ub4;
import defpackage.ud4;
import defpackage.wa4;
import defpackage.xc4;
import defpackage.yb4;
import defpackage.za4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class zzee {
    public static volatile zzee i;
    public final Clock a = DefaultClock.getInstance();
    public final ExecutorService b = zzbx.zza().zzb(new pc4(), 1);
    public final AppMeasurementSdk c = new AppMeasurementSdk(this);

    @GuardedBy("listenerList")
    public final List<Pair<com.google.android.gms.measurement.internal.zzgt, ud4>> d = new ArrayList();
    public int e;
    public boolean f;
    public final String g;
    public volatile zzcc h;

    public zzee(Context context, String str, String str2, String str3, Bundle bundle) {
        try {
            com.google.android.gms.measurement.internal.zzib.zzc(context, "google_app_id", com.google.android.gms.measurement.internal.zzfk.zza(context));
        } catch (IllegalStateException unused) {
        }
        this.g = "fa";
        c(new db4(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new qe4(this));
    }

    public static zzee zzg(Context context, String str, String str2, String str3, Bundle bundle) {
        Preconditions.checkNotNull(context);
        if (i == null) {
            synchronized (zzee.class) {
                if (i == null) {
                    i = new zzee(context, str, str2, str3, bundle);
                }
            }
        }
        return i;
    }

    public final void a(Exception exc, boolean z, boolean z2) {
        this.f |= z;
        if (!z && z2) {
            zzA(5, "Error with data collection. Data lost.", exc, null, null);
        }
    }

    public final void b(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        c(new id4(this, l, str, str2, bundle, z, z2));
    }

    public final void c(pd4 pd4Var) {
        this.b.execute(pd4Var);
    }

    public final void zzA(int i2, String str, Object obj, Object obj2, Object obj3) {
        c(new lc4(this, str, obj));
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void zzB(com.google.android.gms.measurement.internal.zzgt zzgtVar) {
        Preconditions.checkNotNull(zzgtVar);
        synchronized (this.d) {
            for (int i2 = 0; i2 < this.d.size(); i2++) {
                if (zzgtVar.equals(this.d.get(i2).first)) {
                    return;
                }
            }
            ud4 ud4Var = new ud4(zzgtVar);
            this.d.add(new Pair<>(zzgtVar, ud4Var));
            if (this.h != null) {
                try {
                    this.h.registerOnMeasurementEventListener(ud4Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                }
            }
            c(new oa4(this, ud4Var, 1));
        }
    }

    public final void zzC() {
        c(new wa4(this));
    }

    public final void zzD(Bundle bundle) {
        c(new ga4(this, bundle, 0));
    }

    public final void zzE(Bundle bundle) {
        c(new qa4(this, bundle, 0));
    }

    public final void zzF(Bundle bundle) {
        c(new ta4(this, bundle));
    }

    public final void zzG(Activity activity, String str, String str2) {
        c(new ma4(this, activity, str, str2));
    }

    public final void zzH(boolean z) {
        c(new ad4(this, z));
    }

    public final void zzI(Bundle bundle) {
        c(new la4(this, bundle, 1));
    }

    public final void zzJ(com.google.android.gms.measurement.internal.zzgs zzgsVar) {
        qd4 qd4Var = new qd4(zzgsVar);
        if (this.h != null) {
            try {
                this.h.setEventInterceptor(qd4Var);
                return;
            } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
            }
        }
        c(new fd4(this, qd4Var));
    }

    public final void zzK(Boolean bool) {
        c(new oa4(this, bool, 0));
    }

    public final void zzL(long j) {
        c(new za4(this, j));
    }

    public final void zzM(String str) {
        c(new la4(this, str, 0));
    }

    public final void zzN(String str, String str2, Object obj, boolean z) {
        c(new ld4(this, str, str2, obj, z));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<android.util.Pair<com.google.android.gms.measurement.internal.zzgt, ud4>>] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList, java.util.List<android.util.Pair<com.google.android.gms.measurement.internal.zzgt, ud4>>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList, java.util.List<android.util.Pair<com.google.android.gms.measurement.internal.zzgt, ud4>>] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList, java.util.List<android.util.Pair<com.google.android.gms.measurement.internal.zzgt, ud4>>] */
    public final void zzO(com.google.android.gms.measurement.internal.zzgt zzgtVar) {
        Pair pair;
        Preconditions.checkNotNull(zzgtVar);
        synchronized (this.d) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.d.size()) {
                    pair = null;
                    break;
                } else {
                    if (zzgtVar.equals(((Pair) this.d.get(i2)).first)) {
                        pair = (Pair) this.d.get(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (pair == null) {
                return;
            }
            this.d.remove(pair);
            ud4 ud4Var = (ud4) pair.second;
            if (this.h != null) {
                try {
                    this.h.unregisterOnMeasurementEventListener(ud4Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                }
            }
            c(new qa4(this, ud4Var, 1));
        }
    }

    public final int zza(String str) {
        zzbz zzbzVar = new zzbz();
        c(new sc4(this, str, zzbzVar));
        Integer num = (Integer) zzbz.zze(zzbzVar.zzb(WorkRequest.MIN_BACKOFF_MILLIS), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long zzb() {
        zzbz zzbzVar = new zzbz();
        c(new yb4(this, zzbzVar));
        Long l = (Long) zzbz.zze(zzbzVar.zzb(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.a.currentTimeMillis()).nextLong();
        int i2 = this.e + 1;
        this.e = i2;
        return jNextLong + ((long) i2);
    }

    public final Bundle zzc(Bundle bundle, boolean z) {
        zzbz zzbzVar = new zzbz();
        c(new mc4(this, bundle, zzbzVar));
        if (z) {
            return zzbzVar.zzb(5000L);
        }
        return null;
    }

    public final AppMeasurementSdk zzd() {
        return this.c;
    }

    public final Object zzh(int i2) {
        zzbz zzbzVar = new zzbz();
        c(new xc4(this, zzbzVar, i2));
        return zzbz.zze(zzbzVar.zzb(C.DEFAULT_SEEK_FORWARD_INCREMENT_MS), Object.class);
    }

    public final String zzj() {
        return this.g;
    }

    @WorkerThread
    public final String zzk() {
        zzbz zzbzVar = new zzbz();
        c(new ga4(this, zzbzVar, 1));
        return zzbzVar.zzc(120000L);
    }

    public final String zzl() {
        zzbz zzbzVar = new zzbz();
        c(new ub4(this, zzbzVar));
        return zzbzVar.zzc(50L);
    }

    public final String zzm() {
        zzbz zzbzVar = new zzbz();
        c(new ec4(this, zzbzVar));
        return zzbzVar.zzc(500L);
    }

    public final String zzn() {
        zzbz zzbzVar = new zzbz();
        c(new bc4(this, zzbzVar));
        return zzbzVar.zzc(500L);
    }

    public final String zzo() {
        zzbz zzbzVar = new zzbz();
        c(new rb4(this, zzbzVar));
        return zzbzVar.zzc(500L);
    }

    public final List<Bundle> zzp(String str, String str2) {
        zzbz zzbzVar = new zzbz();
        c(new ka4(this, str, str2, zzbzVar));
        List<Bundle> list = (List) zzbz.zze(zzbzVar.zzb(5000L), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    public final Map<String, Object> zzq(String str, String str2, boolean z) {
        zzbz zzbzVar = new zzbz();
        c(new ic4(this, str, str2, z, zzbzVar));
        Bundle bundleZzb = zzbzVar.zzb(5000L);
        if (bundleZzb == null || bundleZzb.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap(bundleZzb.size());
        for (String str3 : bundleZzb.keySet()) {
            Object obj = bundleZzb.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final void zzu(String str) {
        c(new fb4(this, str));
    }

    public final void zzv(String str, String str2, Bundle bundle) {
        c(new ja4(this, str, str2, bundle));
    }

    public final void zzw(String str) {
        c(new ib4(this, str));
    }

    public final void zzx(@NonNull String str, Bundle bundle) {
        b(null, str, bundle, false, true, null);
    }

    public final void zzy(String str, String str2, Bundle bundle) {
        b(str, str2, bundle, true, true, null);
    }

    public final void zzz(String str, String str2, Bundle bundle, long j) {
        b(str, str2, bundle, true, false, Long.valueOf(j));
    }
}
