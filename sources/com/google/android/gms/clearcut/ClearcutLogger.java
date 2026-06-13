package com.google.android.gms.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResults;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.clearcut.zzaa;
import com.google.android.gms.internal.clearcut.zzge;
import com.google.android.gms.internal.clearcut.zzha;
import com.google.android.gms.internal.clearcut.zzj;
import com.google.android.gms.internal.clearcut.zzp;
import com.google.android.gms.internal.clearcut.zzr;
import defpackage.l34;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public final class ClearcutLogger {

    @Deprecated
    public static final Api<Api.ApiOptions.NoOptions> API;
    public static final Api.AbstractClientBuilder<zzj, Api.ApiOptions.NoOptions> l;
    public final Context a;
    public final String b;
    public final int c;
    public String d;
    public int e;
    public String f;
    public final boolean g;
    public zzge.zzv.zzb h;
    public final com.google.android.gms.clearcut.zzb i;
    public final Clock j;
    public final zza k;

    public class LogEventBuilder {
        public int a;
        public String b;
        public String c;
        public zzge.zzv.zzb d;
        public boolean e = true;
        public final zzha f;
        public boolean g;

        public LogEventBuilder(byte[] bArr) {
            this.a = ClearcutLogger.this.e;
            this.b = ClearcutLogger.this.d;
            this.c = ClearcutLogger.this.f;
            this.d = ClearcutLogger.this.h;
            zzha zzhaVar = new zzha();
            this.f = zzhaVar;
            this.g = false;
            this.c = ClearcutLogger.this.f;
            zzhaVar.zzbkc = zzaa.zze(ClearcutLogger.this.a);
            zzhaVar.zzbjf = ClearcutLogger.this.j.currentTimeMillis();
            zzhaVar.zzbjg = ClearcutLogger.this.j.elapsedRealtime();
            zzhaVar.zzbju = TimeZone.getDefault().getOffset(zzhaVar.zzbjf) / 1000;
            if (bArr != null) {
                zzhaVar.zzbjp = bArr;
            }
        }

        @KeepForSdk
        public void log() {
            if (this.g) {
                throw new IllegalStateException("do not reuse LogEventBuilder");
            }
            this.g = true;
            ClearcutLogger clearcutLogger = ClearcutLogger.this;
            zzr zzrVar = new zzr(clearcutLogger.b, clearcutLogger.c, this.a, this.b, this.c, null, clearcutLogger.g, this.d);
            zzha zzhaVar = this.f;
            Api.AbstractClientBuilder<zzj, Api.ApiOptions.NoOptions> abstractClientBuilder = ClearcutLogger.l;
            zze zzeVar = new zze(zzrVar, zzhaVar, null, null, null, null, null, null, null, this.e);
            if (ClearcutLogger.this.k.zza(zzeVar)) {
                ClearcutLogger.this.i.zzb(zzeVar);
            } else {
                PendingResults.immediatePendingResult(Status.RESULT_SUCCESS, (GoogleApiClient) null);
            }
        }

        @KeepForSdk
        public LogEventBuilder setEventCode(int i) {
            this.f.zzbji = i;
            return this;
        }
    }

    public interface zza {
        boolean zza(zze zzeVar);
    }

    public interface zzb {
        byte[] zza();
    }

    public static class zzc {
    }

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        l34 l34Var = new l34();
        l = l34Var;
        API = new Api<>("ClearcutLogger.API", l34Var, clientKey);
    }

    @KeepForSdk
    public ClearcutLogger(Context context, String str, String str2) {
        this(context, str, str2, false, com.google.android.gms.internal.clearcut.zze.zzb(context), DefaultClock.getInstance(), new zzp(context));
    }

    @VisibleForTesting
    public ClearcutLogger(Context context, String str, String str2, boolean z, com.google.android.gms.clearcut.zzb zzbVar, Clock clock, zza zzaVar) {
        int i;
        this.e = -1;
        this.h = zzge.zzv.zzb.DEFAULT;
        this.a = context;
        this.b = context.getPackageName();
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            Log.wtf("ClearcutLogger", "This can't happen.", e);
            i = 0;
        }
        this.c = i;
        this.e = -1;
        this.d = str;
        this.f = str2;
        this.g = z;
        this.i = zzbVar;
        this.j = clock;
        new zzc();
        this.h = zzge.zzv.zzb.DEFAULT;
        this.k = zzaVar;
        if (z) {
            Preconditions.checkArgument(str2 == null, "can't be anonymous with an upload account");
        }
    }

    @KeepForSdk
    public static ClearcutLogger anonymousLogger(Context context, String str) {
        return new ClearcutLogger(context, str, null, true, com.google.android.gms.internal.clearcut.zze.zzb(context), DefaultClock.getInstance(), new zzp(context));
    }

    @KeepForSdk
    public final LogEventBuilder newEvent(byte[] bArr) {
        return new LogEventBuilder(bArr);
    }
}
