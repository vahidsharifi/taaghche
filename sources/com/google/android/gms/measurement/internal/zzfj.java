package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import androidx.collection.LruCache;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzc;
import com.google.android.gms.internal.measurement.zzgm;
import com.google.android.gms.internal.measurement.zzkj;
import com.google.android.gms.internal.measurement.zzn;
import com.google.android.gms.internal.measurement.zzpl;
import com.google.android.gms.internal.measurement.zzt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.common.AbstractSpiCall;
import defpackage.b7;
import defpackage.fk4;
import defpackage.fx3;
import defpackage.go4;
import defpackage.ii4;
import defpackage.r44;
import defpackage.yg4;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfj extends go4 implements r44 {
    public final Map<String, Map<String, String>> d;
    public final Map<String, Map<String, Boolean>> e;
    public final Map<String, Map<String, Boolean>> f;
    public final Map<String, com.google.android.gms.internal.measurement.zzfc> g;
    public final Map<String, Map<String, Integer>> h;

    @VisibleForTesting
    public final LruCache<String, zzc> i;
    public final fx3 j;
    public final Map<String, String> k;

    public zzfj(zzkn zzknVar) {
        super(zzknVar);
        this.d = new ArrayMap();
        this.e = new ArrayMap();
        this.f = new ArrayMap();
        this.g = new ArrayMap();
        this.k = new ArrayMap();
        this.h = new ArrayMap();
        this.i = new yg4(this);
        this.j = new fx3(this);
    }

    public static final Map<String, String> o(com.google.android.gms.internal.measurement.zzfc zzfcVar) {
        ArrayMap arrayMap = new ArrayMap();
        if (zzfcVar != null) {
            for (com.google.android.gms.internal.measurement.zzfe zzfeVar : zzfcVar.zzk()) {
                arrayMap.put(zzfeVar.zzb(), zzfeVar.zzc());
            }
        }
        return arrayMap;
    }

    @Override // defpackage.go4
    public final void b() {
    }

    @WorkerThread
    public final int c(String str, String str2) throws Throwable {
        Integer num;
        zzg();
        m(str);
        Map<String, Integer> map = this.h.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    @WorkerThread
    public final com.google.android.gms.internal.measurement.zzfc d(String str) {
        a();
        zzg();
        Preconditions.checkNotEmpty(str);
        m(str);
        return this.g.get(str);
    }

    @WorkerThread
    public final boolean e(String str) {
        zzg();
        com.google.android.gms.internal.measurement.zzfc zzfcVarD = d(str);
        if (zzfcVarD == null) {
            return false;
        }
        return zzfcVarD.zzo();
    }

    public final boolean f(String str) {
        return "1".equals(zza(str, "measurement.upload.blacklist_internal"));
    }

    @WorkerThread
    public final boolean g(String str, String str2) throws Throwable {
        Boolean bool;
        zzg();
        m(str);
        if (FirebaseAnalytics.Event.ECOMMERCE_PURCHASE.equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.f.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @WorkerThread
    public final boolean h(String str, String str2) throws Throwable {
        Boolean bool;
        zzg();
        m(str);
        if (f(str) && zzku.A(str2)) {
            return true;
        }
        if (i(str) && zzku.B(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.e.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean i(String str) {
        return "1".equals(zza(str, "measurement.upload.blacklist_public"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0396, code lost:
    
        r0 = java.lang.Integer.valueOf(r3.zza());
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x039f, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x03a0, code lost:
    
        r9.put("filter_id", r0);
        r24 = r4;
        r9.put("property_name", r3.zze());
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x03b2, code lost:
    
        if (r3.zzk() == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x03b4, code lost:
    
        r0 = java.lang.Boolean.valueOf(r3.zzi());
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x03bd, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x03be, code lost:
    
        r9.put("session_scoped", r0);
        r9.put("data", r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x03d0, code lost:
    
        if (r6.t().insertWithOnConflict("property_filters", null, r9, 5) != (-1)) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x03d2, code lost:
    
        r6.a.zzay().zzd().zzb("Failed to insert property filter (got -1). appId", com.google.android.gms.measurement.internal.zzei.e(r28));
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x03e6, code lost:
    
        r0 = r23;
        r4 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x03ec, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x03ed, code lost:
    
        r6.a.zzay().zzd().zzc("Error storing property filter. appId", com.google.android.gms.measurement.internal.zzei.e(r28), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0400, code lost:
    
        r6.a();
        r6.zzg();
        com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r28);
        r0 = r6.t();
        r9 = r19;
        r0.delete("property_filters", r9, new java.lang.String[]{r28, java.lang.String.valueOf(r5)});
        r0.delete("event_filters", r9, new java.lang.String[]{r28, java.lang.String.valueOf(r5)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x042d, code lost:
    
        r9 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x042f, code lost:
    
        r19 = r9;
        r3 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0208, code lost:
    
        r7 = r0.zzh().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0214, code lost:
    
        if (r7.hasNext() == false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0220, code lost:
    
        if (r7.next().zzj() != false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0222, code lost:
    
        r6.a.zzay().zzk().zzc("Property filter with no ID. Audience definition ignored. appId, audienceId", com.google.android.gms.measurement.internal.zzei.e(r28), java.lang.Integer.valueOf(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x023b, code lost:
    
        r7 = r0.zzg().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0247, code lost:
    
        r4 = "app_id";
        r17 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0255, code lost:
    
        if (r7.hasNext() == false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0257, code lost:
    
        r9 = r7.next();
        r6.a();
        r6.zzg();
        com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r28);
        com.google.android.gms.common.internal.Preconditions.checkNotNull(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0271, code lost:
    
        if (android.text.TextUtils.isEmpty(r9.zzg()) == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0273, code lost:
    
        r0 = r6.a.zzay().zzk();
        r4 = com.google.android.gms.measurement.internal.zzei.e(r28);
        r7 = java.lang.Integer.valueOf(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x028b, code lost:
    
        if (r9.zzp() == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x028d, code lost:
    
        r9 = java.lang.Integer.valueOf(r9.zzb());
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0296, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0297, code lost:
    
        r0.zzd("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r4, r7, java.lang.String.valueOf(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x02a0, code lost:
    
        r3 = r9.zzbs();
        r23 = r7;
        r7 = new android.content.ContentValues();
        r7.put("app_id", r28);
        r7.put("audience_id", java.lang.Integer.valueOf(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x02b9, code lost:
    
        if (r9.zzp() == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x02bb, code lost:
    
        r4 = java.lang.Integer.valueOf(r9.zzb());
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x02c4, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02c5, code lost:
    
        r7.put("filter_id", r4);
        r7.put("event_name", r9.zzg());
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x02d5, code lost:
    
        if (r9.zzq() == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x02d7, code lost:
    
        r4 = java.lang.Boolean.valueOf(r9.zzn());
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x02e0, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x02e1, code lost:
    
        r7.put("session_scoped", r4);
        r7.put("data", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x02f3, code lost:
    
        if (r6.t().insertWithOnConflict("event_filters", null, r7, 5) != (-1)) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x02f5, code lost:
    
        r6.a.zzay().zzd().zzb("Failed to insert event filter (got -1). appId", com.google.android.gms.measurement.internal.zzei.e(r28));
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0308, code lost:
    
        r3 = r17;
        r7 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x030e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x030f, code lost:
    
        r6.a.zzay().zzd().zzc("Error storing event filter. appId", com.google.android.gms.measurement.internal.zzei.e(r28), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0324, code lost:
    
        r0 = r0.zzh().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0330, code lost:
    
        if (r0.hasNext() == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0332, code lost:
    
        r3 = r0.next();
        r6.a();
        r6.zzg();
        com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r28);
        com.google.android.gms.common.internal.Preconditions.checkNotNull(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x034c, code lost:
    
        if (android.text.TextUtils.isEmpty(r3.zze()) == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x034e, code lost:
    
        r0 = r6.a.zzay().zzk();
        r7 = com.google.android.gms.measurement.internal.zzei.e(r28);
        r9 = java.lang.Integer.valueOf(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0366, code lost:
    
        if (r3.zzj() == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0368, code lost:
    
        r3 = java.lang.Integer.valueOf(r3.zza());
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0371, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0372, code lost:
    
        r0.zzd("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r7, r9, java.lang.String.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x037b, code lost:
    
        r7 = r3.zzbs();
        r9 = new android.content.ContentValues();
        r9.put(r4, r28);
        r23 = r0;
        r9.put("audience_id", java.lang.Integer.valueOf(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0394, code lost:
    
        if (r3.zzj() == false) goto L101;
     */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean j(java.lang.String r28, byte[] r29, java.lang.String r30) {
        /*
            Method dump skipped, instruction units count: 1423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfj.j(java.lang.String, byte[], java.lang.String):boolean");
    }

    @WorkerThread
    public final com.google.android.gms.internal.measurement.zzfc k(String str, byte[] bArr) {
        if (bArr == null) {
            return com.google.android.gms.internal.measurement.zzfc.zzg();
        }
        try {
            com.google.android.gms.internal.measurement.zzfc zzfcVarZzaA = ((com.google.android.gms.internal.measurement.zzfb) zzkp.t(com.google.android.gms.internal.measurement.zzfc.zze(), bArr)).zzaA();
            this.a.zzay().zzj().zzc("Parsed config. version, gmp_app_id", zzfcVarZzaA.zzq() ? Long.valueOf(zzfcVarZzaA.zzc()) : null, zzfcVarZzaA.zzp() ? zzfcVarZzaA.zzh() : null);
            return zzfcVarZzaA;
        } catch (zzkj e) {
            this.a.zzay().zzk().zzc("Unable to merge remote config. appId", zzei.e(str), e);
            return com.google.android.gms.internal.measurement.zzfc.zzg();
        } catch (RuntimeException e2) {
            this.a.zzay().zzk().zzc("Unable to merge remote config. appId", zzei.e(str), e2);
            return com.google.android.gms.internal.measurement.zzfc.zzg();
        }
    }

    public final void l(String str, com.google.android.gms.internal.measurement.zzfb zzfbVar) {
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        ArrayMap arrayMap3 = new ArrayMap();
        if (zzfbVar != null) {
            for (int i = 0; i < zzfbVar.zza(); i++) {
                com.google.android.gms.internal.measurement.zzez zzezVarZzbv = zzfbVar.zzb(i).zzbv();
                if (TextUtils.isEmpty(zzezVarZzbv.zzc())) {
                    b7.c(this.a, "EventConfig contained null event name");
                } else {
                    String strZzc = zzezVarZzbv.zzc();
                    String strZzb = zzgp.zzb(zzezVarZzbv.zzc());
                    if (!TextUtils.isEmpty(strZzb)) {
                        zzezVarZzbv.zzb(strZzb);
                        zzfbVar.zzd(i, zzezVarZzbv);
                    }
                    arrayMap.put(strZzc, Boolean.valueOf(zzezVarZzbv.zzd()));
                    arrayMap2.put(zzezVarZzbv.zzc(), Boolean.valueOf(zzezVarZzbv.zze()));
                    if (zzezVarZzbv.zzf()) {
                        if (zzezVarZzbv.zza() < 2 || zzezVarZzbv.zza() > 65535) {
                            this.a.zzay().zzk().zzc("Invalid sampling rate. Event name, sample rate", zzezVarZzbv.zzc(), Integer.valueOf(zzezVarZzbv.zza()));
                        } else {
                            arrayMap3.put(zzezVarZzbv.zzc(), Integer.valueOf(zzezVarZzbv.zza()));
                        }
                    }
                }
            }
        }
        this.e.put(str, arrayMap);
        this.f.put(str, arrayMap2);
        this.h.put(str, arrayMap3);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    @androidx.annotation.WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(java.lang.String r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzfj.m(java.lang.String):void");
    }

    @WorkerThread
    public final void n(final String str, com.google.android.gms.internal.measurement.zzfc zzfcVar) {
        if (zzfcVar.zza() == 0) {
            this.i.remove(str);
            return;
        }
        this.a.zzay().zzj().zzb("EES programs found", Integer.valueOf(zzfcVar.zza()));
        com.google.android.gms.internal.measurement.zzgo zzgoVar = zzfcVar.zzj().get(0);
        try {
            zzc zzcVar = new zzc();
            zzcVar.zzd("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.zzfd
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new zzn("internal.remoteConfig", new fk4(this.zza, str));
                }
            });
            zzcVar.zzd("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.zzff
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final zzfj zzfjVar = this.zza;
                    final String str2 = str;
                    return new com.google.android.gms.internal.measurement.zzu("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.zzfe
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            zzfj zzfjVar2 = zzfjVar;
                            String str3 = str2;
                            ii4 ii4VarV = zzfjVar2.b.zzi().v(str3);
                            HashMap map = new HashMap();
                            map.put("platform", AbstractSpiCall.ANDROID_CLIENT_TYPE);
                            map.put("package_name", str3);
                            zzfjVar2.a.zzf().zzh();
                            map.put("gmp_version", 42097L);
                            if (ii4VarV != null) {
                                String strP = ii4VarV.P();
                                if (strP != null) {
                                    map.put("app_version", strP);
                                }
                                map.put("app_version_int", Long.valueOf(ii4VarV.B()));
                                map.put("dynamite_version", Long.valueOf(ii4VarV.E()));
                            }
                            return map;
                        }
                    });
                }
            });
            zzcVar.zzd("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.zzfc
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new zzt(this.zza.j);
                }
            });
            zzcVar.zzc(zzgoVar);
            this.i.put(str, zzcVar);
            this.a.zzay().zzj().zzc("EES program loaded for appId, activities", str, Integer.valueOf(zzgoVar.zza().zza()));
            Iterator<zzgm> it = zzgoVar.zza().zzd().iterator();
            while (it.hasNext()) {
                this.a.zzay().zzj().zzb("EES program activity", it.next().zzb());
            }
        } catch (com.google.android.gms.internal.measurement.zzd unused) {
            this.a.zzay().zzd().zzb("Failed to load EES program. appId", str);
        }
    }

    @Override // defpackage.r44
    @WorkerThread
    public final String zza(String str, String str2) throws Throwable {
        zzg();
        m(str);
        Map<String, String> map = this.d.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    public final boolean zzl(String str) {
        com.google.android.gms.internal.measurement.zzfc zzfcVar;
        zzpl.zzc();
        return (!this.a.zzf().zzs(null, zzdw.zzav) || TextUtils.isEmpty(str) || (zzfcVar = this.g.get(str)) == null || zzfcVar.zza() == 0) ? false : true;
    }
}
