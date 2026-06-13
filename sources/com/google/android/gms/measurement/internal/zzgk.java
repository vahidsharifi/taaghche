package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.BinderThread;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.GoogleSignatureVerifier;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.UidVerifier;
import com.google.android.gms.common.util.VisibleForTesting;
import defpackage.aj4;
import defpackage.bi4;
import defpackage.io4;
import defpackage.k54;
import defpackage.mo4;
import defpackage.oi4;
import defpackage.pi4;
import defpackage.qh4;
import defpackage.ri4;
import defpackage.sh4;
import defpackage.ti4;
import defpackage.uh4;
import defpackage.vi4;
import defpackage.xh4;
import defpackage.xi4;
import defpackage.xo4;
import defpackage.yi4;
import defpackage.zh4;
import defpackage.zn4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgk extends zzdy {
    public final zzkn a;
    public Boolean b;
    public String c;

    public zzgk(zzkn zzknVar, String str) {
        Preconditions.checkNotNull(zzknVar);
        this.a = zzknVar;
        this.c = null;
    }

    @BinderThread
    public final void r0(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            this.a.zzay().zzd().zza("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z) {
            try {
                if (this.b == null) {
                    this.b = Boolean.valueOf("com.google.android.gms".equals(this.c) || UidVerifier.isGooglePlayServicesUid(this.a.zzau(), Binder.getCallingUid()) || GoogleSignatureVerifier.getInstance(this.a.zzau()).isUidGoogleSigned(Binder.getCallingUid()));
                }
                if (this.b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e) {
                this.a.zzay().zzd().zzb("Measurement Service called with invalid calling package. appId", zzei.e(str));
                throw e;
            }
        }
        if (this.c == null && GooglePlayServicesUtilLight.uidHasPackageName(this.a.zzau(), Binder.getCallingUid(), str)) {
            this.c = str;
        }
        if (str.equals(this.c)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    public final void s0(zzat zzatVar, zzp zzpVar) {
        this.a.a();
        this.a.d(zzatVar, zzpVar);
    }

    @VisibleForTesting
    public final void t0(Runnable runnable) {
        Preconditions.checkNotNull(runnable);
        if (this.a.zzaz().zzs()) {
            runnable.run();
        } else {
            this.a.zzaz().zzp(runnable);
        }
    }

    @BinderThread
    public final void u0(zzp zzpVar) {
        Preconditions.checkNotNull(zzpVar);
        Preconditions.checkNotEmpty(zzpVar.zza);
        r0(zzpVar.zza, false);
        this.a.zzv().p(zzpVar.zzb, zzpVar.zzq, zzpVar.zzu);
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final String zzd(zzp zzpVar) {
        u0(zzpVar);
        zzkn zzknVar = this.a;
        try {
            return (String) zzknVar.zzaz().zzh(new io4(zzknVar, zzpVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            zzknVar.zzay().zzd().zzc("Failed to get app instance id. appId", zzei.e(zzpVar.zza), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final List<zzkq> zze(zzp zzpVar, boolean z) {
        u0(zzpVar);
        String str = zzpVar.zza;
        Preconditions.checkNotNull(str);
        try {
            List<mo4> list = (List) this.a.zzaz().zzh(new xi4(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (mo4 mo4Var : list) {
                if (z || !zzku.A(mo4Var.c)) {
                    arrayList.add(new zzkq(mo4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.a.zzay().zzd().zzc("Failed to get user properties. appId", zzei.e(zzpVar.zza), e);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final List<zzab> zzf(String str, String str2, zzp zzpVar) {
        u0(zzpVar);
        String str3 = zzpVar.zza;
        Preconditions.checkNotNull(str3);
        try {
            return (List) this.a.zzaz().zzh(new zh4(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.a.zzay().zzd().zzb("Failed to get conditional user properties", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final List<zzab> zzg(String str, String str2, String str3) {
        r0(str, true);
        try {
            return (List) this.a.zzaz().zzh(new bi4(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e) {
            this.a.zzay().zzd().zzb("Failed to get conditional user properties as", e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final List<zzkq> zzh(String str, String str2, boolean z, zzp zzpVar) {
        u0(zzpVar);
        String str3 = zzpVar.zza;
        Preconditions.checkNotNull(str3);
        try {
            List<mo4> list = (List) this.a.zzaz().zzh(new uh4(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (mo4 mo4Var : list) {
                if (z || !zzku.A(mo4Var.c)) {
                    arrayList.add(new zzkq(mo4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.a.zzay().zzd().zzc("Failed to query user properties. appId", zzei.e(zzpVar.zza), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final List<zzkq> zzi(String str, String str2, String str3, boolean z) {
        r0(str, true);
        try {
            List<mo4> list = (List) this.a.zzaz().zzh(new xh4(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (mo4 mo4Var : list) {
                if (z || !zzku.A(mo4Var.c)) {
                    arrayList.add(new zzkq(mo4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException | ExecutionException e) {
            this.a.zzay().zzd().zzc("Failed to get user properties as. appId", zzei.e(str), e);
            return Collections.emptyList();
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final void zzj(zzp zzpVar) {
        u0(zzpVar);
        t0(new yi4(this, zzpVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final void zzk(zzat zzatVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzatVar);
        u0(zzpVar);
        t0(new pi4(this, zzatVar, zzpVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final void zzl(zzat zzatVar, String str, String str2) {
        Preconditions.checkNotNull(zzatVar);
        Preconditions.checkNotEmpty(str);
        r0(str, true);
        t0(new ri4(this, zzatVar, str));
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final void zzm(zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        r0(zzpVar.zza, false);
        t0(new zn4(this, zzpVar, 2));
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final void zzn(zzab zzabVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzabVar);
        Preconditions.checkNotNull(zzabVar.zzc);
        u0(zzpVar);
        zzab zzabVar2 = new zzab(zzabVar);
        zzabVar2.zza = zzpVar.zza;
        t0(new qh4(this, zzabVar2, zzpVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final void zzo(zzab zzabVar) {
        Preconditions.checkNotNull(zzabVar);
        Preconditions.checkNotNull(zzabVar.zzc);
        Preconditions.checkNotEmpty(zzabVar.zza);
        r0(zzabVar.zza, true);
        t0(new sh4(this, new zzab(zzabVar), 0));
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final void zzp(zzp zzpVar) {
        Preconditions.checkNotEmpty(zzpVar.zza);
        Preconditions.checkNotNull(zzpVar.zzv);
        oi4 oi4Var = new oi4(this, zzpVar, 0);
        Preconditions.checkNotNull(oi4Var);
        if (this.a.zzaz().zzs()) {
            oi4Var.run();
        } else {
            this.a.zzaz().zzq(oi4Var);
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final void zzq(long j, String str, String str2, String str3) {
        t0(new aj4(this, str2, str3, str, j));
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final void zzr(final Bundle bundle, zzp zzpVar) {
        u0(zzpVar);
        final String str = zzpVar.zza;
        Preconditions.checkNotNull(str);
        t0(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzft
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzx(str, bundle);
            }
        });
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final void zzs(zzp zzpVar) {
        u0(zzpVar);
        t0(new xo4(this, zzpVar, 1));
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final void zzt(zzkq zzkqVar, zzp zzpVar) {
        Preconditions.checkNotNull(zzkqVar);
        u0(zzpVar);
        t0(new vi4(this, zzkqVar, zzpVar));
    }

    @Override // com.google.android.gms.measurement.internal.zzdz
    @BinderThread
    public final byte[] zzu(zzat zzatVar, String str) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzatVar);
        r0(str, true);
        this.a.zzay().zzc().zzb("Log and bundle. event", this.a.zzj().g(zzatVar.zza));
        long jNanoTime = this.a.zzav().nanoTime() / 1000000;
        try {
            byte[] bArr = (byte[]) this.a.zzaz().zzi(new ti4(this, zzatVar, str)).get();
            if (bArr == null) {
                this.a.zzay().zzd().zzb("Log and bundle returned null. appId", zzei.e(str));
                bArr = new byte[0];
            }
            this.a.zzay().zzc().zzd("Log and bundle processed. event, size, time_ms", this.a.zzj().g(zzatVar.zza), Integer.valueOf(bArr.length), Long.valueOf((this.a.zzav().nanoTime() / 1000000) - jNanoTime));
            return bArr;
        } catch (InterruptedException | ExecutionException e) {
            this.a.zzay().zzd().zzd("Failed to log and bundle. appId, event, error", zzei.e(str), this.a.zzj().g(zzatVar.zza), e);
            return null;
        }
    }

    public final /* synthetic */ void zzx(String str, Bundle bundle) {
        k54 k54VarZzi = this.a.zzi();
        k54VarZzi.zzg();
        k54VarZzi.a();
        byte[] bArrZzbs = k54VarZzi.b.zzu().s(new zzao(k54VarZzi.a, "", str, "dep", 0L, bundle)).zzbs();
        k54VarZzi.a.zzay().zzj().zzc("Saving default event parameters, appId, data size", k54VarZzi.a.zzj().g(str), Integer.valueOf(bArrZzbs.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrZzbs);
        try {
            if (k54VarZzi.t().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                k54VarZzi.a.zzay().zzd().zzb("Failed to insert default event parameters (got -1). appId", zzei.e(str));
            }
        } catch (SQLiteException e) {
            k54VarZzi.a.zzay().zzd().zzc("Error storing default event parameters. appId", zzei.e(str), e);
        }
    }
}
