package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzoh;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzhv;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.settings.SettingsJsonConstants;
import defpackage.b7;
import defpackage.cg4;
import defpackage.cl4;
import defpackage.ep4;
import defpackage.gk4;
import defpackage.hk4;
import defpackage.ik4;
import defpackage.jk4;
import defpackage.jt0;
import defpackage.mg4;
import defpackage.mk4;
import defpackage.nm4;
import defpackage.oi4;
import defpackage.ok4;
import defpackage.oo4;
import defpackage.q03;
import defpackage.qk4;
import defpackage.r54;
import defpackage.rk4;
import defpackage.sh4;
import defpackage.sk4;
import defpackage.uz3;
import defpackage.vk4;
import defpackage.vn4;
import defpackage.xk4;
import defpackage.xo4;
import defpackage.ym1;
import defpackage.zk4;
import defpackage.zn4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhv extends mg4 {

    @VisibleForTesting
    public cl4 c;
    public zzgs d;
    public final Set<zzgt> e;
    public boolean f;
    public final AtomicReference<String> g;
    public final Object h;

    @GuardedBy("consentLock")
    public zzag i;

    @GuardedBy("consentLock")
    public int j;
    public final AtomicLong k;
    public long l;
    public int m;
    public final zzr n;

    @VisibleForTesting
    public boolean o;
    public final q03 p;

    /* JADX WARN: Type inference failed for: r0v3, types: [q03] */
    public zzhv(zzfs zzfsVar) {
        super(zzfsVar);
        this.e = new CopyOnWriteArraySet();
        this.h = new Object();
        this.o = true;
        this.p = new oo4(this) { // from class: q03
            public final Object a;

            {
                this.a = this;
            }

            @Override // defpackage.oo4
            public final void a(String str, Bundle bundle) {
                if (TextUtils.isEmpty(str)) {
                    ((zzhv) this.a).zzC(TtmlNode.TEXT_EMPHASIS_AUTO, "_err", bundle);
                } else {
                    ((zzhv) this.a).zzE(TtmlNode.TEXT_EMPHASIS_AUTO, "_err", bundle, str);
                }
            }
        };
        this.g = new AtomicReference<>();
        this.i = new zzag(null, null);
        this.j = 100;
        this.l = -1L;
        this.m = 100;
        this.k = new AtomicLong(0L);
        this.n = new zzr(zzfsVar);
    }

    public static void n(zzhv zzhvVar, zzag zzagVar, int i, long j, boolean z, boolean z2) {
        zzhvVar.zzg();
        zzhvVar.zza();
        if (j <= zzhvVar.l && zzag.zzl(zzhvVar.m, i)) {
            zzhvVar.a.zzay().zzi().zzb("Dropped out-of-date consent setting, proposed settings", zzagVar);
            return;
        }
        cg4 cg4VarZzm = zzhvVar.a.zzm();
        zzfs zzfsVar = cg4VarZzm.a;
        cg4VarZzm.zzg();
        if (!cg4VarZzm.k(i)) {
            zzhvVar.a.zzay().zzi().zzb("Lower precedence consent source ignored, proposed source", Integer.valueOf(i));
            return;
        }
        SharedPreferences.Editor editorEdit = cg4VarZzm.e().edit();
        editorEdit.putString("consent_settings", zzagVar.zzi());
        editorEdit.putInt("consent_source", i);
        editorEdit.apply();
        zzhvVar.l = j;
        zzhvVar.m = i;
        zzjj zzjjVarZzt = zzhvVar.a.zzt();
        zzjjVarZzt.zzg();
        zzjjVarZzt.zza();
        if (z) {
            zzjjVarZzt.k();
            zzjjVarZzt.a.zzi().zzj();
        }
        if (zzjjVarZzt.e()) {
            zzjjVarZzt.j(new nm4(zzjjVarZzt, zzjjVarZzt.g(false)));
        }
        if (z2) {
            zzhvVar.a.zzt().zzu(new AtomicReference<>());
        }
    }

    @Override // defpackage.mg4
    public final boolean b() {
        return false;
    }

    @WorkerThread
    public final void c(String str, String str2, Bundle bundle) {
        zzg();
        d(str, str2, this.a.zzav().currentTimeMillis(), bundle);
    }

    @WorkerThread
    public final void d(String str, String str2, long j, Bundle bundle) {
        zzg();
        e(str, str2, j, bundle, true, this.d == null || zzku.A(str2), true, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0126  */
    /* JADX WARN: Type inference failed for: r1v36, types: [java.util.Set<com.google.android.gms.measurement.internal.zzgt>, java.util.concurrent.CopyOnWriteArraySet] */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(java.lang.String r20, java.lang.String r21, long r22, android.os.Bundle r24, boolean r25, boolean r26, boolean r27, java.lang.String r28) {
        /*
            Method dump skipped, instruction units count: 1343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzhv.e(java.lang.String, java.lang.String, long, android.os.Bundle, boolean, boolean, boolean, java.lang.String):void");
    }

    public final void f(long j, boolean z) {
        zzg();
        zza();
        this.a.zzay().zzc().zza("Resetting analytics data (FE)");
        zzjy zzjyVarZzu = this.a.zzu();
        zzjyVarZzu.zzg();
        vn4 vn4Var = zzjyVarZzu.e;
        vn4Var.c.a();
        vn4Var.a = 0L;
        vn4Var.b = 0L;
        boolean zZzJ = this.a.zzJ();
        cg4 cg4VarZzm = this.a.zzm();
        cg4VarZzm.e.zzb(j);
        if (!TextUtils.isEmpty(cg4VarZzm.a.zzm().s.zza())) {
            cg4VarZzm.s.zzb(null);
        }
        zzoh.zzc();
        zzaf zzafVarZzf = cg4VarZzm.a.zzf();
        zzdv<Boolean> zzdvVar = zzdw.zzaj;
        if (zzafVarZzf.zzs(null, zzdvVar)) {
            cg4VarZzm.n.zzb(0L);
        }
        if (!cg4VarZzm.a.zzf().zzv()) {
            cg4VarZzm.i(!zZzJ);
        }
        cg4VarZzm.t.zzb(null);
        cg4VarZzm.u.zzb(0L);
        cg4VarZzm.v.zzb(null);
        if (z) {
            zzjj zzjjVarZzt = this.a.zzt();
            zzjjVarZzt.zzg();
            zzjjVarZzt.zza();
            zzp zzpVarG = zzjjVarZzt.g(false);
            zzjjVarZzt.k();
            zzjjVarZzt.a.zzi().zzj();
            zzjjVarZzt.j(new ep4(zzjjVarZzt, zzpVarG, 2));
        }
        zzoh.zzc();
        if (this.a.zzf().zzs(null, zzdvVar)) {
            this.a.zzu().d.a();
        }
        this.o = !zZzJ;
    }

    public final void g(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str3 : bundle2.keySet()) {
            Object obj = bundle2.get(str3);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str3, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelable);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        this.a.zzaz().zzp(new gk4(this, str, str2, j, bundle2, z, z2, z3));
    }

    public final void h(String str, String str2, long j, Object obj) {
        this.a.zzaz().zzp(new hk4(this, str, str2, obj, j));
    }

    public final void i(String str) {
        this.g.set(str);
    }

    @WorkerThread
    public final void j(zzag zzagVar) {
        zzg();
        boolean z = (zzagVar.zzk() && zzagVar.zzj()) || this.a.zzt().e();
        if (z != this.a.zzK()) {
            this.a.zzG(z);
            cg4 cg4VarZzm = this.a.zzm();
            zzfs zzfsVar = cg4VarZzm.a;
            cg4VarZzm.zzg();
            Boolean boolValueOf = cg4VarZzm.e().contains("measurement_enabled_from_api") ? Boolean.valueOf(cg4VarZzm.e().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                l(Boolean.valueOf(z), false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(java.lang.String r9, java.lang.String r10, java.lang.Object r11, long r12) {
        /*
            r8 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r9)
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r10)
            r8.zzg()
            r8.zza()
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r10)
            r1 = 1
            if (r0 == 0) goto L62
            boolean r0 = r11 instanceof java.lang.String
            if (r0 == 0) goto L51
            r0 = r11
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L51
            java.util.Locale r10 = java.util.Locale.ENGLISH
            java.lang.String r10 = r0.toLowerCase(r10)
            java.lang.String r11 = "false"
            boolean r10 = r11.equals(r10)
            r2 = 1
            if (r1 == r10) goto L35
            r4 = 0
            goto L36
        L35:
            r4 = r2
        L36:
            java.lang.Long r10 = java.lang.Long.valueOf(r4)
            com.google.android.gms.measurement.internal.zzfs r0 = r8.a
            cg4 r0 = r0.zzm()
            com.google.android.gms.measurement.internal.zzew r0 = r0.l
            long r4 = r10.longValue()
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 != 0) goto L4c
            java.lang.String r11 = "true"
        L4c:
            r0.zzb(r11)
            r11 = r10
            goto L60
        L51:
            if (r11 != 0) goto L62
            com.google.android.gms.measurement.internal.zzfs r10 = r8.a
            cg4 r10 = r10.zzm()
            com.google.android.gms.measurement.internal.zzew r10 = r10.l
            java.lang.String r0 = "unset"
            r10.zzb(r0)
        L60:
            java.lang.String r10 = "_npa"
        L62:
            r3 = r10
            r6 = r11
            com.google.android.gms.measurement.internal.zzfs r10 = r8.a
            boolean r10 = r10.zzJ()
            if (r10 != 0) goto L74
            com.google.android.gms.measurement.internal.zzfs r9 = r8.a
            java.lang.String r10 = "User property not set since app measurement is disabled"
            defpackage.jt0.b(r9, r10)
            return
        L74:
            com.google.android.gms.measurement.internal.zzfs r10 = r8.a
            boolean r10 = r10.b()
            if (r10 != 0) goto L7d
            return
        L7d:
            com.google.android.gms.measurement.internal.zzkq r10 = new com.google.android.gms.measurement.internal.zzkq
            r2 = r10
            r4 = r12
            r7 = r9
            r2.<init>(r3, r4, r6, r7)
            com.google.android.gms.measurement.internal.zzfs r9 = r8.a
            com.google.android.gms.measurement.internal.zzjj r9 = r9.zzt()
            r9.zzg()
            r9.zza()
            r9.k()
            com.google.android.gms.measurement.internal.zzfs r11 = r9.a
            com.google.android.gms.measurement.internal.zzec r11 = r11.zzi()
            boolean r11 = r11.zzp(r10)
            com.google.android.gms.measurement.internal.zzp r12 = r9.g(r1)
            bm4 r13 = new bm4
            r13.<init>(r9, r12, r11, r10)
            r9.j(r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzhv.k(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    @WorkerThread
    public final void l(Boolean bool, boolean z) {
        zzg();
        zza();
        this.a.zzay().zzc().zzb("Setting app measurement enabled (FE)", bool);
        this.a.zzm().h(bool);
        if (z) {
            cg4 cg4VarZzm = this.a.zzm();
            zzfs zzfsVar = cg4VarZzm.a;
            cg4VarZzm.zzg();
            SharedPreferences.Editor editorEdit = cg4VarZzm.e().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.a.zzK() || !(bool == null || bool.booleanValue())) {
            m();
        }
    }

    @WorkerThread
    public final void m() {
        zzg();
        String strZza = this.a.zzm().l.zza();
        int i = 1;
        if (strZza != null) {
            if ("unset".equals(strZza)) {
                k(SettingsJsonConstants.APP_KEY, "_npa", null, this.a.zzav().currentTimeMillis());
            } else {
                k(SettingsJsonConstants.APP_KEY, "_npa", Long.valueOf(true != "true".equals(strZza) ? 0L : 1L), this.a.zzav().currentTimeMillis());
            }
        }
        if (!this.a.zzJ() || !this.o) {
            this.a.zzay().zzc().zza("Updating Scion state (FE)");
            zzjj zzjjVarZzt = this.a.zzt();
            zzjjVarZzt.zzg();
            zzjjVarZzt.zza();
            zzjjVarZzt.j(new ym1(zzjjVarZzt, zzjjVarZzt.g(true)));
            return;
        }
        this.a.zzay().zzc().zza("Recording app launch after enabling measurement for the first time (FE)");
        zzy();
        zzoh.zzc();
        if (this.a.zzf().zzs(null, zzdw.zzaj)) {
            this.a.zzu().d.a();
        }
        this.a.zzaz().zzp(new uz3(this, i));
    }

    public final void zzA() {
        if (!(this.a.zzau().getApplicationContext() instanceof Application) || this.c == null) {
            return;
        }
        ((Application) this.a.zzau().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.c);
    }

    public final /* synthetic */ void zzB(Bundle bundle) {
        if (bundle == null) {
            this.a.zzm().v.zzb(new Bundle());
            return;
        }
        Bundle bundleZza = this.a.zzm().v.zza();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.a.zzv().y(obj)) {
                    this.a.zzv().m(this.p, null, 27, null, null, 0);
                }
                this.a.zzay().zzl().zzc("Invalid default event parameter type. Name, value", str, obj);
            } else if (zzku.A(str)) {
                this.a.zzay().zzl().zzb("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleZza.remove(str);
            } else {
                zzku zzkuVarZzv = this.a.zzv();
                this.a.zzf();
                if (zzkuVarZzv.s("param", str, 100, obj)) {
                    this.a.zzv().n(bundleZza, str, obj);
                }
            }
        }
        this.a.zzv();
        int iZzc = this.a.zzf().zzc();
        if (bundleZza.size() > iZzc) {
            int i = 0;
            for (String str2 : new TreeSet(bundleZza.keySet())) {
                i++;
                if (i > iZzc) {
                    bundleZza.remove(str2);
                }
            }
            this.a.zzv().m(this.p, null, 26, null, null, 0);
            this.a.zzay().zzl().zza("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.a.zzm().v.zzb(bundleZza);
        this.a.zzt().zzH(bundleZza);
    }

    public final void zzC(String str, String str2, Bundle bundle) {
        zzD(str, str2, bundle, true, true, this.a.zzav().currentTimeMillis());
    }

    public final void zzD(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        String str3 = str == null ? SettingsJsonConstants.APP_KEY : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (zzku.E(str2, FirebaseAnalytics.Event.SCREEN_VIEW)) {
            this.a.zzs().zzx(bundle2, j);
        } else {
            g(str3, str2, j, bundle2, z2, !z2 || this.d == null || zzku.A(str2), z);
        }
    }

    public final void zzE(String str, String str2, Bundle bundle, String str3) {
        zzfs.c();
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Set<com.google.android.gms.measurement.internal.zzgt>, java.util.concurrent.CopyOnWriteArraySet] */
    public final void zzI(zzgt zzgtVar) {
        zza();
        Preconditions.checkNotNull(zzgtVar);
        if (this.e.add(zzgtVar)) {
            return;
        }
        b7.c(this.a, "OnEventListener already registered");
    }

    public final void zzJ(long j) {
        this.g.set(null);
        this.a.zzaz().zzp(new jk4(this, j));
    }

    public final void zzO(Bundle bundle) {
        zzP(bundle, this.a.zzav().currentTimeMillis());
    }

    public final void zzP(Bundle bundle, long j) {
        Preconditions.checkNotNull(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            b7.c(this.a, "Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        Preconditions.checkNotNull(bundle2);
        zzgo.zza(bundle2, "app_id", String.class, null);
        zzgo.zza(bundle2, "origin", String.class, null);
        zzgo.zza(bundle2, "name", String.class, null);
        zzgo.zza(bundle2, "value", Object.class, null);
        zzgo.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME, String.class, null);
        zzgo.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT, Long.class, 0L);
        zzgo.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_NAME, String.class, null);
        zzgo.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIMED_OUT_EVENT_PARAMS, Bundle.class, null);
        zzgo.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_NAME, String.class, null);
        zzgo.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TRIGGERED_EVENT_PARAMS, Bundle.class, null);
        zzgo.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE, Long.class, 0L);
        zzgo.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, String.class, null);
        zzgo.zza(bundle2, AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, Bundle.class, null);
        Preconditions.checkNotEmpty(bundle2.getString("name"));
        Preconditions.checkNotEmpty(bundle2.getString("origin"));
        Preconditions.checkNotNull(bundle2.get("value"));
        bundle2.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (this.a.zzv().P(string) != 0) {
            this.a.zzay().zzd().zzb("Invalid conditional user property name", this.a.zzj().i(string));
            return;
        }
        if (this.a.zzv().M(string, obj) != 0) {
            this.a.zzay().zzd().zzc("Invalid conditional user property value", this.a.zzj().i(string), obj);
            return;
        }
        Object objF = this.a.zzv().f(string, obj);
        if (objF == null) {
            this.a.zzay().zzd().zzc("Unable to normalize conditional user property value", this.a.zzj().i(string), obj);
            return;
        }
        zzgo.zzb(bundle2, objF);
        long j2 = bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_TIMEOUT);
        if (!TextUtils.isEmpty(bundle2.getString(AppMeasurementSdk.ConditionalUserProperty.TRIGGER_EVENT_NAME))) {
            this.a.zzf();
            if (j2 > 15552000000L || j2 < 1) {
                this.a.zzay().zzd().zzc("Invalid conditional user property timeout", this.a.zzj().i(string), Long.valueOf(j2));
                return;
            }
        }
        long j3 = bundle2.getLong(AppMeasurementSdk.ConditionalUserProperty.TIME_TO_LIVE);
        this.a.zzf();
        if (j3 > 15552000000L || j3 < 1) {
            this.a.zzay().zzd().zzc("Invalid conditional user property time to live", this.a.zzj().i(string), Long.valueOf(j3));
        } else {
            this.a.zzaz().zzp(new sh4(this, bundle2, 1));
        }
    }

    public final void zzQ(Bundle bundle, int i, long j) {
        zza();
        String strZzh = zzag.zzh(bundle);
        if (strZzh != null) {
            this.a.zzay().zzl().zzb("Ignoring invalid consent setting", strZzh);
            this.a.zzay().zzl().zza("Valid consent values are 'granted', 'denied'");
        }
        zzR(zzag.zza(bundle), i, j);
    }

    public final void zzR(zzag zzagVar, int i, long j) {
        boolean z;
        boolean z2;
        zzag zzagVar2;
        boolean z3;
        zza();
        if (i != -10 && zzagVar.zze() == null && zzagVar.zzf() == null) {
            this.a.zzay().zzl().zza("Discarding empty consent settings");
            return;
        }
        synchronized (this.h) {
            z = true;
            z2 = false;
            if (zzag.zzl(i, this.j)) {
                boolean zZzm = zzagVar.zzm(this.i);
                if (zzagVar.zzk() && !this.i.zzk()) {
                    z2 = true;
                }
                zzag zzagVarZzd = zzagVar.zzd(this.i);
                this.i = zzagVarZzd;
                this.j = i;
                zzagVar2 = zzagVarZzd;
                z3 = z2;
                z2 = zZzm;
            } else {
                zzagVar2 = zzagVar;
                z3 = false;
                z = false;
            }
        }
        if (!z) {
            this.a.zzay().zzi().zzb("Ignoring lower-priority consent settings, proposed settings", zzagVar2);
            return;
        }
        long andIncrement = this.k.getAndIncrement();
        if (z2) {
            this.g.set(null);
            this.a.zzaz().zzq(new vk4(this, zzagVar2, j, i, andIncrement, z3));
        } else if (i == 30 || i == -10) {
            this.a.zzaz().zzq(new xk4(this, zzagVar2, i, andIncrement, z3));
        } else {
            this.a.zzaz().zzp(new zk4(this, zzagVar2, i, andIncrement, z3));
        }
    }

    @WorkerThread
    public final void zzS(zzgs zzgsVar) {
        zzgs zzgsVar2;
        zzg();
        zza();
        if (zzgsVar != null && zzgsVar != (zzgsVar2 = this.d)) {
            Preconditions.checkState(zzgsVar2 == null, "EventInterceptor already set.");
        }
        this.d = zzgsVar;
    }

    public final void zzT(Boolean bool) {
        zza();
        this.a.zzaz().zzp(new r54(this, bool, 1));
    }

    public final void zzV(String str, String str2, Object obj, boolean z) {
        zzW(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", obj, true, this.a.zzav().currentTimeMillis());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzW(java.lang.String r16, java.lang.String r17, java.lang.Object r18, boolean r19, long r20) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzhv.zzW(java.lang.String, java.lang.String, java.lang.Object, boolean, long):void");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Set<com.google.android.gms.measurement.internal.zzgt>, java.util.concurrent.CopyOnWriteArraySet] */
    public final void zzY(zzgt zzgtVar) {
        zza();
        Preconditions.checkNotNull(zzgtVar);
        if (this.e.remove(zzgtVar)) {
            return;
        }
        b7.c(this.a, "OnEventListener had not been registered");
    }

    public final int zzh(String str) {
        Preconditions.checkNotEmpty(str);
        this.a.zzf();
        return 25;
    }

    public final Boolean zzi() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.a.zzaz().e(atomicReference, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, "boolean test flag value", new ep4(this, atomicReference, 1));
    }

    public final Double zzj() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.a.zzaz().e(atomicReference, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, "double test flag value", new sk4(this, atomicReference));
    }

    public final Integer zzl() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.a.zzaz().e(atomicReference, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, "int test flag value", new rk4(this, atomicReference));
    }

    public final Long zzm() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.a.zzaz().e(atomicReference, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, "long test flag value", new oi4(this, atomicReference, 1));
    }

    public final String zzo() {
        return this.g.get();
    }

    public final String zzp() {
        zzic zzicVarZzi = this.a.zzs().zzi();
        if (zzicVarZzi != null) {
            return zzicVarZzi.zzb;
        }
        return null;
    }

    public final String zzq() {
        zzic zzicVarZzi = this.a.zzs().zzi();
        if (zzicVarZzi != null) {
            return zzicVarZzi.zza;
        }
        return null;
    }

    public final String zzr() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.a.zzaz().e(atomicReference, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS, "String test flag value", new xo4(this, atomicReference, 2));
    }

    public final ArrayList<Bundle> zzs(String str, String str2) {
        if (this.a.zzaz().zzs()) {
            this.a.zzay().zzd().zza("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        }
        this.a.zzaw();
        if (zzaa.zza()) {
            this.a.zzay().zzd().zza("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.zzaz().e(atomicReference, 5000L, "get conditional user properties", new ok4(this, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return zzku.zzG(list);
        }
        this.a.zzay().zzd().zzb("Timed out waiting for get conditional user properties", null);
        return new ArrayList<>();
    }

    public final List<zzkq> zzt(boolean z) {
        zza();
        jt0.b(this.a, "Getting user properties (FE)");
        if (this.a.zzaz().zzs()) {
            this.a.zzay().zzd().zza("Cannot get all user properties from analytics worker thread");
            return Collections.emptyList();
        }
        this.a.zzaw();
        if (zzaa.zza()) {
            this.a.zzay().zzd().zza("Cannot get all user properties from main thread");
            return Collections.emptyList();
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.zzaz().e(atomicReference, 5000L, "get user properties", new ik4(this, atomicReference, z));
        List<zzkq> list = (List) atomicReference.get();
        if (list != null) {
            return list;
        }
        this.a.zzay().zzd().zzb("Timed out waiting for get user properties, includeInternal", Boolean.valueOf(z));
        return Collections.emptyList();
    }

    public final Map<String, Object> zzu(String str, String str2, boolean z) {
        if (this.a.zzaz().zzs()) {
            this.a.zzay().zzd().zza("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        this.a.zzaw();
        if (zzaa.zza()) {
            this.a.zzay().zzd().zza("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference = new AtomicReference();
        this.a.zzaz().e(atomicReference, 5000L, "get user properties", new qk4(this, atomicReference, str, str2, z));
        List<zzkq> list = (List) atomicReference.get();
        if (list == null) {
            this.a.zzay().zzd().zzb("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.emptyMap();
        }
        ArrayMap arrayMap = new ArrayMap(list.size());
        for (zzkq zzkqVar : list) {
            Object objZza = zzkqVar.zza();
            if (objZza != null) {
                arrayMap.put(zzkqVar.zzb, objZza);
            }
        }
        return arrayMap;
    }

    @WorkerThread
    public final void zzy() {
        zzg();
        zza();
        if (this.a.b()) {
            if (this.a.zzf().zzs(null, zzdw.zzZ)) {
                zzaf zzafVarZzf = this.a.zzf();
                zzafVarZzf.a.zzaw();
                Boolean boolD = zzafVarZzf.d("google_analytics_deferred_deep_link_enabled");
                if (boolD != null && boolD.booleanValue()) {
                    this.a.zzay().zzc().zza("Deferred Deep Link feature enabled.");
                    this.a.zzaz().zzp(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzgv
                        @Override // java.lang.Runnable
                        public final void run() {
                            zzhv zzhvVar = this.zza;
                            zzhvVar.zzg();
                            if (zzhvVar.a.zzm().q.zzb()) {
                                zzhvVar.a.zzay().zzc().zza("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jZza = zzhvVar.a.zzm().r.zza();
                            zzhvVar.a.zzm().r.zzb(1 + jZza);
                            zzhvVar.a.zzf();
                            if (jZza < 5) {
                                zzhvVar.a.zzE();
                            } else {
                                b7.c(zzhvVar.a, "Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                zzhvVar.a.zzm().q.zza(true);
                            }
                        }
                    });
                }
            }
            zzjj zzjjVarZzt = this.a.zzt();
            zzjjVarZzt.zzg();
            zzjjVarZzt.zza();
            zzp zzpVarG = zzjjVarZzt.g(true);
            zzjjVarZzt.a.zzi().zzk();
            zzjjVarZzt.j(new zn4(zzjjVarZzt, zzpVarG, 3));
            this.o = false;
            cg4 cg4VarZzm = this.a.zzm();
            cg4VarZzm.zzg();
            String string = cg4VarZzm.e().getString("previous_os_version", null);
            cg4VarZzm.a.zzg().c();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = cg4VarZzm.e().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.a.zzg().c();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            c(TtmlNode.TEXT_EMPHASIS_AUTO, "_ou", bundle);
        }
    }

    public final void zzz(String str, String str2, Bundle bundle) {
        long jCurrentTimeMillis = this.a.zzav().currentTimeMillis();
        Preconditions.checkNotEmpty(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_NAME, str2);
            bundle2.putBundle(AppMeasurementSdk.ConditionalUserProperty.EXPIRED_EVENT_PARAMS, bundle);
        }
        this.a.zzaz().zzp(new mk4(this, bundle2, 0));
    }
}
