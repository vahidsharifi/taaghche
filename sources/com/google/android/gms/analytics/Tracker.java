package com.google.android.gms.analytics;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzbs;
import com.google.android.gms.internal.gtm.zzbv;
import com.google.android.gms.internal.gtm.zzez;
import com.google.android.gms.internal.gtm.zzfr;
import com.google.android.gms.internal.gtm.zzfs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.ft4;
import defpackage.ws4;
import io.adtrace.sdk.Constants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public class Tracker extends zzbs {
    public boolean a;
    public final Map<String, String> b;
    public final Map<String, String> c;
    public final zzez d;
    public final ft4 e;
    public ExceptionReporter f;
    public zzfr g;

    public Tracker(zzbv zzbvVar, String str) {
        super(zzbvVar);
        HashMap map = new HashMap();
        this.b = map;
        this.c = new HashMap();
        if (str != null) {
            map.put("&tid", str);
        }
        map.put("useSecure", "1");
        map.put("&a", Integer.toString(new Random().nextInt(Integer.MAX_VALUE) + 1));
        this.d = new zzez(60, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, "tracking", zzC());
        this.e = new ft4(this, zzbvVar);
    }

    public static void a(Map<String, String> map, Map<String, String> map2) {
        Preconditions.checkNotNull(map2);
        if (map == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String strG = g(entry);
            if (strG != null) {
                map2.put(strG, entry.getValue());
            }
        }
    }

    public static String g(Map.Entry<String, String> entry) {
        String key = entry.getKey();
        if (!key.startsWith("&") || key.length() < 2) {
            return null;
        }
        return entry.getKey().substring(1);
    }

    public final void b(zzfr zzfrVar) {
        zzO("Loading Tracker config values");
        this.g = zzfrVar;
        String str = zzfrVar.zza;
        if (str != null) {
            set("&tid", str);
            zzP("trackingId loaded", str);
        }
        double d = zzfrVar.zzb;
        if (d >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            String string = Double.toString(d);
            set("&sf", string);
            zzP("Sample frequency loaded", string);
        }
        int i = zzfrVar.zzc;
        if (i >= 0) {
            setSessionTimeout(i);
            zzP("Session timeout loaded", Integer.valueOf(i));
        }
        int i2 = zzfrVar.zzd;
        if (i2 != -1) {
            boolean z = 1 == i2;
            enableAutoActivityTracking(z);
            zzP("Auto activity tracking loaded", Boolean.valueOf(z));
        }
        int i3 = zzfrVar.zze;
        if (i3 != -1) {
            if (i3 != 0) {
                set("&aip", "1");
            }
            zzP("Anonymize ip loaded", Boolean.valueOf(1 == i3));
        }
        enableExceptionReporting(zzfrVar.zzf == 1);
    }

    public void enableAdvertisingIdCollection(boolean z) {
        this.a = z;
    }

    public void enableAutoActivityTracking(boolean z) {
        ft4 ft4Var = this.e;
        ft4Var.a = z;
        ft4Var.zzg();
    }

    public void enableExceptionReporting(boolean z) {
        synchronized (this) {
            ExceptionReporter exceptionReporter = this.f;
            if ((exceptionReporter != null) == z) {
                return;
            }
            if (z) {
                ExceptionReporter exceptionReporter2 = new ExceptionReporter(this, Thread.getDefaultUncaughtExceptionHandler(), zzo());
                this.f = exceptionReporter2;
                Thread.setDefaultUncaughtExceptionHandler(exceptionReporter2);
                zzO("Uncaught exceptions will be reported to Google Analytics");
            } else {
                Thread.setDefaultUncaughtExceptionHandler(exceptionReporter.a);
                zzO("Uncaught exceptions will not be reported to Google Analytics");
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    @NonNull
    public String get(@NonNull String str) {
        zzW();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.b.containsKey(str)) {
            return (String) this.b.get(str);
        }
        if (str.equals("&ul")) {
            return zzfs.zzd(Locale.getDefault());
        }
        if (str.equals("&cid")) {
            return zzv().zzb();
        }
        if (str.equals("&sr")) {
            return zzx().zzb();
        }
        if (str.equals("&aid")) {
            return zzu().zza().zzd();
        }
        if (str.equals("&an")) {
            return zzu().zza().zzf();
        }
        if (str.equals("&av")) {
            return zzu().zza().zzg();
        }
        if (str.equals("&aiid")) {
            return zzu().zza().zze();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r12v18, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r12v23, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    public void send(@NonNull Map<String, String> map) {
        long jCurrentTimeMillis = zzC().currentTimeMillis();
        if (zzp().getAppOptOut()) {
            zzF("AppOptOut is set to true. Not sending Google Analytics hit");
            return;
        }
        boolean zIsDryRunEnabled = zzp().isDryRunEnabled();
        HashMap map2 = new HashMap();
        a(this.b, map2);
        a(map, map2);
        String str = (String) this.b.get("useSecure");
        int i = 1;
        boolean z = str == null || str.equalsIgnoreCase("true") || str.equalsIgnoreCase("yes") || str.equalsIgnoreCase("1") || !(str.equalsIgnoreCase("false") || str.equalsIgnoreCase("no") || str.equalsIgnoreCase("0"));
        ?? r12 = this.c;
        Preconditions.checkNotNull(map2);
        for (Map.Entry entry : r12.entrySet()) {
            String strG = g(entry);
            if (strG != null && !map2.containsKey(strG)) {
                map2.put(strG, (String) entry.getValue());
            }
        }
        this.c.clear();
        String str2 = (String) map2.get("t");
        if (TextUtils.isEmpty(str2)) {
            zzz().zzc(map2, "Missing hit type parameter");
            return;
        }
        String str3 = (String) map2.get("tid");
        if (TextUtils.isEmpty(str3)) {
            zzz().zzc(map2, "Missing tracking id parameter");
            return;
        }
        boolean z2 = this.a;
        synchronized (this) {
            if ("screenview".equalsIgnoreCase(str2) || "pageview".equalsIgnoreCase(str2) || "appview".equalsIgnoreCase(str2) || TextUtils.isEmpty(str2)) {
                String str4 = (String) this.b.get("&a");
                Preconditions.checkNotNull(str4);
                int i2 = Integer.parseInt(str4) + 1;
                if (i2 < Integer.MAX_VALUE) {
                    i = i2;
                }
                this.b.put("&a", Integer.toString(i));
            }
        }
        zzq().zzi(new ws4(this, map2, z2, str2, jCurrentTimeMillis, zIsDryRunEnabled, z, str3));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    public void set(@NonNull String str, @NonNull String str2) {
        Preconditions.checkNotNull(str, "Key should be non-null");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.b.put(str, str2);
    }

    public void setAnonymizeIp(boolean z) {
        set("&aip", zzfs.zzc(z));
    }

    public void setAppId(@NonNull String str) {
        set("&aid", str);
    }

    public void setAppInstallerId(@NonNull String str) {
        set("&aiid", str);
    }

    public void setAppName(@NonNull String str) {
        set("&an", str);
    }

    public void setAppVersion(@NonNull String str) {
        set("&av", str);
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.HashMap, java.util.Map<java.lang.String, java.lang.String>] */
    public void setCampaignParamsOnNextHit(@NonNull Uri uri) {
        if (uri == null || uri.isOpaque()) {
            return;
        }
        String queryParameter = uri.getQueryParameter(Constants.REFERRER);
        if (TextUtils.isEmpty(queryParameter)) {
            return;
        }
        String strValueOf = String.valueOf(queryParameter);
        Uri uri2 = Uri.parse(strValueOf.length() != 0 ? "http://hostname/?".concat(strValueOf) : new String("http://hostname/?"));
        String queryParameter2 = uri2.getQueryParameter("utm_id");
        if (queryParameter2 != null) {
            this.c.put("&ci", queryParameter2);
        }
        String queryParameter3 = uri2.getQueryParameter("anid");
        if (queryParameter3 != null) {
            this.c.put("&anid", queryParameter3);
        }
        String queryParameter4 = uri2.getQueryParameter("utm_campaign");
        if (queryParameter4 != null) {
            this.c.put("&cn", queryParameter4);
        }
        String queryParameter5 = uri2.getQueryParameter("utm_content");
        if (queryParameter5 != null) {
            this.c.put("&cc", queryParameter5);
        }
        String queryParameter6 = uri2.getQueryParameter("utm_medium");
        if (queryParameter6 != null) {
            this.c.put("&cm", queryParameter6);
        }
        String queryParameter7 = uri2.getQueryParameter("utm_source");
        if (queryParameter7 != null) {
            this.c.put("&cs", queryParameter7);
        }
        String queryParameter8 = uri2.getQueryParameter("utm_term");
        if (queryParameter8 != null) {
            this.c.put("&ck", queryParameter8);
        }
        String queryParameter9 = uri2.getQueryParameter("dclid");
        if (queryParameter9 != null) {
            this.c.put("&dclid", queryParameter9);
        }
        String queryParameter10 = uri2.getQueryParameter("gclid");
        if (queryParameter10 != null) {
            this.c.put("&gclid", queryParameter10);
        }
        String queryParameter11 = uri2.getQueryParameter(FirebaseAnalytics.Param.ACLID);
        if (queryParameter11 != null) {
            this.c.put("&aclid", queryParameter11);
        }
    }

    public void setClientId(@NonNull String str) {
        set("&cid", str);
    }

    public void setEncoding(@NonNull String str) {
        set("&de", str);
    }

    public void setHostname(@NonNull String str) {
        set("&dh", str);
    }

    public void setLanguage(@NonNull String str) {
        set("&ul", str);
    }

    public void setLocation(@NonNull String str) {
        set("&dl", str);
    }

    public void setPage(@NonNull String str) {
        set("&dp", str);
    }

    public void setReferrer(@NonNull String str) {
        set("&dr", str);
    }

    public void setSampleRate(double d) {
        set("&sf", Double.toString(d));
    }

    public void setScreenColors(@NonNull String str) {
        set("&sd", str);
    }

    public void setScreenName(@NonNull String str) {
        set("&cd", str);
    }

    public void setScreenResolution(int i, int i2) {
        if (i < 0 && i2 < 0) {
            zzR("Invalid width or height. The values should be non-negative.");
            return;
        }
        StringBuilder sb = new StringBuilder(23);
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        set("&sr", sb.toString());
    }

    public void setSessionTimeout(long j) {
        ft4 ft4Var = this.e;
        ft4Var.c = j * 1000;
        ft4Var.zzg();
    }

    public void setTitle(@NonNull String str) {
        set("&dt", str);
    }

    public void setUseSecure(boolean z) {
        set("useSecure", zzfs.zzc(z));
    }

    public void setViewportSize(@NonNull String str) {
        set("&vp", str);
    }

    @Override // com.google.android.gms.internal.gtm.zzbs
    public final void zzd() {
        this.e.zzX();
        String strZza = zzB().zza();
        if (strZza != null) {
            set("&an", strZza);
        }
        String strZzb = zzB().zzb();
        if (strZzb != null) {
            set("&av", strZzb);
        }
    }
}
