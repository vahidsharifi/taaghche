package com.google.android.gms.measurement.internal;

import android.util.Pair;
import androidx.annotation.WorkerThread;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import defpackage.cg4;
import defpackage.go4;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class zzjk extends go4 {
    public String d;
    public boolean e;
    public long f;
    public final zzet zza;
    public final zzet zzb;
    public final zzet zzc;
    public final zzet zzd;
    public final zzet zze;

    public zzjk(zzkn zzknVar) {
        super(zzknVar);
        cg4 cg4VarZzm = this.a.zzm();
        cg4VarZzm.getClass();
        this.zza = new zzet(cg4VarZzm, "last_delete_stale", 0L);
        cg4 cg4VarZzm2 = this.a.zzm();
        cg4VarZzm2.getClass();
        this.zzb = new zzet(cg4VarZzm2, "backoff", 0L);
        cg4 cg4VarZzm3 = this.a.zzm();
        cg4VarZzm3.getClass();
        this.zzc = new zzet(cg4VarZzm3, "last_upload", 0L);
        cg4 cg4VarZzm4 = this.a.zzm();
        cg4VarZzm4.getClass();
        this.zzd = new zzet(cg4VarZzm4, "last_upload_attempt", 0L);
        cg4 cg4VarZzm5 = this.a.zzm();
        cg4VarZzm5.getClass();
        this.zze = new zzet(cg4VarZzm5, "midnight_offset", 0L);
    }

    @Override // defpackage.go4
    public final void b() {
    }

    @WorkerThread
    @Deprecated
    public final Pair<String, Boolean> c(String str) {
        zzg();
        long jElapsedRealtime = this.a.zzav().elapsedRealtime();
        String str2 = this.d;
        if (str2 != null && jElapsedRealtime < this.f) {
            return new Pair<>(str2, Boolean.valueOf(this.e));
        }
        this.f = this.a.zzf().zzi(str, zzdw.zza) + jElapsedRealtime;
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.a.zzau());
            this.d = "";
            String id = advertisingIdInfo.getId();
            if (id != null) {
                this.d = id;
            }
            this.e = advertisingIdInfo.isLimitAdTrackingEnabled();
        } catch (Exception e) {
            this.a.zzay().zzc().zzb("Unable to get advertising id", e);
            this.d = "";
        }
        AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
        return new Pair<>(this.d, Boolean.valueOf(this.e));
    }

    @WorkerThread
    public final Pair<String, Boolean> d(String str, zzag zzagVar) {
        return zzagVar.zzj() ? c(str) : new Pair<>("", Boolean.FALSE);
    }

    @WorkerThread
    @Deprecated
    public final String e(String str) {
        zzg();
        String str2 = (String) c(str).first;
        MessageDigest messageDigestG = zzku.g();
        if (messageDigestG == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestG.digest(str2.getBytes())));
    }
}
