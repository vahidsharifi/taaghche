package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzhu;
import defpackage.b7;
import defpackage.cg4;
import defpackage.cl4;
import defpackage.dj4;
import defpackage.el4;
import defpackage.fj4;
import defpackage.h0;
import defpackage.hj4;
import defpackage.jt0;
import defpackage.m80;
import defpackage.mg4;
import defpackage.mh4;
import java.net.URL;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes.dex */
public final class zzfs implements hj4 {
    public static volatile zzfs H;
    public volatile Boolean A;

    @VisibleForTesting
    public Boolean B;

    @VisibleForTesting
    public Boolean C;
    public volatile boolean D;
    public int E;

    @VisibleForTesting
    public final long G;
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final zzaa f;
    public final zzaf g;
    public final cg4 h;
    public final zzei i;
    public final zzfp j;
    public final zzjy k;
    public final zzku l;
    public final zzed m;
    public final Clock n;
    public final zzij o;
    public final zzhv p;
    public final zzd q;
    public final zzhz r;
    public final String s;
    public zzec t;
    public zzjj u;
    public zzan v;
    public zzea w;
    public Boolean y;
    public long z;
    public boolean x = false;
    public final AtomicInteger F = new AtomicInteger(0);

    public zzfs(zzgu zzguVar) {
        Bundle bundle;
        int i = 0;
        Preconditions.checkNotNull(zzguVar);
        Context context = zzguVar.a;
        zzaa zzaaVar = new zzaa();
        this.f = zzaaVar;
        m80.a = zzaaVar;
        this.a = context;
        this.b = zzguVar.b;
        this.c = zzguVar.c;
        this.d = zzguVar.d;
        this.e = zzguVar.h;
        this.A = zzguVar.e;
        this.s = zzguVar.j;
        boolean z = true;
        this.D = true;
        com.google.android.gms.internal.measurement.zzcl zzclVar = zzguVar.g;
        if (zzclVar != null && (bundle = zzclVar.zzg) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.B = (Boolean) obj;
            }
            Object obj2 = zzclVar.zzg.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.C = (Boolean) obj2;
            }
        }
        zzhu.zzd(context);
        Clock defaultClock = DefaultClock.getInstance();
        this.n = defaultClock;
        Long l = zzguVar.i;
        this.G = l != null ? l.longValue() : defaultClock.currentTimeMillis();
        this.g = new zzaf(this);
        cg4 cg4Var = new cg4(this);
        cg4Var.zzv();
        this.h = cg4Var;
        zzei zzeiVar = new zzei(this);
        zzeiVar.zzv();
        this.i = zzeiVar;
        zzku zzkuVar = new zzku(this);
        zzkuVar.zzv();
        this.l = zzkuVar;
        zzed zzedVar = new zzed(this);
        zzedVar.zzv();
        this.m = zzedVar;
        this.q = new zzd(this);
        zzij zzijVar = new zzij(this);
        zzijVar.zzb();
        this.o = zzijVar;
        zzhv zzhvVar = new zzhv(this);
        zzhvVar.zzb();
        this.p = zzhvVar;
        zzjy zzjyVar = new zzjy(this);
        zzjyVar.zzb();
        this.k = zzjyVar;
        zzhz zzhzVar = new zzhz(this);
        zzhzVar.zzv();
        this.r = zzhzVar;
        zzfp zzfpVar = new zzfp(this);
        zzfpVar.zzv();
        this.j = zzfpVar;
        com.google.android.gms.internal.measurement.zzcl zzclVar2 = zzguVar.g;
        if (zzclVar2 != null && zzclVar2.zzb != 0) {
            z = false;
        }
        if (context.getApplicationContext() instanceof Application) {
            zzhv zzhvVarZzq = zzq();
            if (zzhvVarZzq.a.a.getApplicationContext() instanceof Application) {
                Application application = (Application) zzhvVarZzq.a.a.getApplicationContext();
                if (zzhvVarZzq.c == null) {
                    zzhvVarZzq.c = new cl4(zzhvVarZzq);
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(zzhvVarZzq.c);
                    application.registerActivityLifecycleCallbacks(zzhvVarZzq.c);
                    jt0.b(zzhvVarZzq.a, "Registered activity lifecycle callback");
                }
            }
        } else {
            b7.c(this, "Application context is not an Application");
        }
        zzfpVar.zzp(new mh4(this, zzguVar, i));
    }

    public static final void c() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    public static final void d(dj4 dj4Var) {
        if (dj4Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void e(mg4 mg4Var) {
        if (mg4Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (mg4Var.b) {
            return;
        }
        String strValueOf = String.valueOf(mg4Var.getClass());
        throw new IllegalStateException(h0.a(new StringBuilder(strValueOf.length() + 27), "Component not initialized: ", strValueOf));
    }

    public static final void f(fj4 fj4Var) {
        if (fj4Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (fj4Var.d()) {
            return;
        }
        String strValueOf = String.valueOf(fj4Var.getClass());
        throw new IllegalStateException(h0.a(new StringBuilder(strValueOf.length() + 27), "Component not initialized: ", strValueOf));
    }

    public static zzfs zzp(Context context, com.google.android.gms.internal.measurement.zzcl zzclVar, Long l) {
        Bundle bundle;
        if (zzclVar != null && (zzclVar.zze == null || zzclVar.zzf == null)) {
            zzclVar = new com.google.android.gms.internal.measurement.zzcl(zzclVar.zza, zzclVar.zzb, zzclVar.zzc, zzclVar.zzd, null, null, zzclVar.zzg, null);
        }
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (H == null) {
            synchronized (zzfs.class) {
                if (H == null) {
                    H = new zzfs(new zzgu(context, zzclVar, l));
                }
            }
        } else if (zzclVar != null && (bundle = zzclVar.zzg) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            Preconditions.checkNotNull(H);
            H.A = Boolean.valueOf(zzclVar.zzg.getBoolean("dataCollectionDefaultEnabled"));
        }
        Preconditions.checkNotNull(H);
        return H;
    }

    public final void a() {
        this.F.incrementAndGet();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b() {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfs.b():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ void zzC(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map r11) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfs.zzC(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    @WorkerThread
    public final void zzE() {
        Pair pair;
        zzaz().zzg();
        f(zzr());
        String strZzl = zzh().zzl();
        cg4 cg4VarZzm = zzm();
        cg4VarZzm.zzg();
        long jElapsedRealtime = cg4VarZzm.a.zzav().elapsedRealtime();
        String str = cg4VarZzm.g;
        if (str == null || jElapsedRealtime >= cg4VarZzm.i) {
            cg4VarZzm.i = cg4VarZzm.a.zzf().zzi(strZzl, zzdw.zza) + jElapsedRealtime;
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(cg4VarZzm.a.zzau());
                cg4VarZzm.g = "";
                String id = advertisingIdInfo.getId();
                if (id != null) {
                    cg4VarZzm.g = id;
                }
                cg4VarZzm.h = advertisingIdInfo.isLimitAdTrackingEnabled();
            } catch (Exception e) {
                cg4VarZzm.a.zzay().zzc().zzb("Unable to get advertising id", e);
                cg4VarZzm.g = "";
            }
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
            pair = new Pair(cg4VarZzm.g, Boolean.valueOf(cg4VarZzm.h));
        } else {
            pair = new Pair(str, Boolean.valueOf(cg4VarZzm.h));
        }
        if (!this.g.zzr() || ((Boolean) pair.second).booleanValue() || TextUtils.isEmpty((CharSequence) pair.first)) {
            zzay().zzc().zza("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        zzhz zzhzVarZzr = zzr();
        zzhzVarZzr.c();
        ConnectivityManager connectivityManager = (ConnectivityManager) zzhzVarZzr.a.a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            b7.c(this, "Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        zzku zzkuVarZzv = zzv();
        zzh().a.g.zzh();
        URL urlZzD = zzkuVarZzv.zzD(42097L, strZzl, (String) pair.first, zzm().r.zza() - 1);
        if (urlZzD != null) {
            zzhz zzhzVarZzr2 = zzr();
            zzfq zzfqVar = new zzfq(this);
            zzhzVarZzr2.zzg();
            zzhzVarZzr2.c();
            Preconditions.checkNotNull(urlZzD);
            Preconditions.checkNotNull(zzfqVar);
            zzhzVarZzr2.a.zzaz().zzo(new el4(zzhzVarZzr2, strZzl, urlZzD, zzfqVar));
        }
    }

    @WorkerThread
    public final void zzG(boolean z) {
        zzaz().zzg();
        this.D = z;
    }

    @WorkerThread
    public final boolean zzI() {
        return this.A != null && this.A.booleanValue();
    }

    @WorkerThread
    public final boolean zzJ() {
        return zza() == 0;
    }

    @WorkerThread
    public final boolean zzK() {
        zzaz().zzg();
        return this.D;
    }

    @Pure
    public final boolean zzL() {
        return TextUtils.isEmpty(this.b);
    }

    @Pure
    public final boolean zzN() {
        return this.e;
    }

    @WorkerThread
    public final int zza() {
        zzaz().zzg();
        if (this.g.zzv()) {
            return 1;
        }
        Boolean bool = this.C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        zzaz().zzg();
        if (!this.D) {
            return 8;
        }
        Boolean boolG = zzm().g();
        if (boolG != null) {
            return boolG.booleanValue() ? 0 : 3;
        }
        zzaf zzafVar = this.g;
        zzaa zzaaVar = zzafVar.a.f;
        Boolean boolD = zzafVar.d("firebase_analytics_collection_enabled");
        if (boolD != null) {
            return boolD.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.B;
        return bool2 != null ? bool2.booleanValue() ? 0 : 5 : (!this.g.zzs(null, zzdw.zzS) || this.A == null || this.A.booleanValue()) ? 0 : 7;
    }

    @Override // defpackage.hj4
    @Pure
    public final Context zzau() {
        return this.a;
    }

    @Override // defpackage.hj4
    @Pure
    public final Clock zzav() {
        return this.n;
    }

    @Override // defpackage.hj4
    @Pure
    public final zzaa zzaw() {
        return this.f;
    }

    @Override // defpackage.hj4
    @Pure
    public final zzei zzay() {
        f(this.i);
        return this.i;
    }

    @Override // defpackage.hj4
    @Pure
    public final zzfp zzaz() {
        f(this.j);
        return this.j;
    }

    @Pure
    public final zzd zzd() {
        zzd zzdVar = this.q;
        if (zzdVar != null) {
            return zzdVar;
        }
        throw new IllegalStateException("Component not created");
    }

    @Pure
    public final zzaf zzf() {
        return this.g;
    }

    @Pure
    public final zzan zzg() {
        f(this.v);
        return this.v;
    }

    @Pure
    public final zzea zzh() {
        e(this.w);
        return this.w;
    }

    @Pure
    public final zzec zzi() {
        e(this.t);
        return this.t;
    }

    @Pure
    public final zzed zzj() {
        d(this.m);
        return this.m;
    }

    public final zzei zzl() {
        zzei zzeiVar = this.i;
        if (zzeiVar == null || !zzeiVar.d()) {
            return null;
        }
        return this.i;
    }

    @Pure
    public final cg4 zzm() {
        d(this.h);
        return this.h;
    }

    @Pure
    public final zzhv zzq() {
        e(this.p);
        return this.p;
    }

    @Pure
    public final zzhz zzr() {
        f(this.r);
        return this.r;
    }

    @Pure
    public final zzij zzs() {
        e(this.o);
        return this.o;
    }

    @Pure
    public final zzjj zzt() {
        e(this.u);
        return this.u;
    }

    @Pure
    public final zzjy zzu() {
        e(this.k);
        return this.k;
    }

    @Pure
    public final zzku zzv() {
        d(this.l);
        return this.l;
    }

    @Pure
    public final String zzw() {
        return this.b;
    }

    @Pure
    public final String zzx() {
        return this.c;
    }

    @Pure
    public final String zzy() {
        return this.d;
    }

    @Pure
    public final String zzz() {
        return this.s;
    }
}
