package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IInterface;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface zzdz extends IInterface {
    @Nullable
    String zzd(zzp zzpVar);

    @Nullable
    List<zzkq> zze(zzp zzpVar, boolean z);

    List<zzab> zzf(@Nullable String str, @Nullable String str2, zzp zzpVar);

    List<zzab> zzg(String str, @Nullable String str2, @Nullable String str3);

    List<zzkq> zzh(@Nullable String str, @Nullable String str2, boolean z, zzp zzpVar);

    List<zzkq> zzi(String str, @Nullable String str2, @Nullable String str3, boolean z);

    void zzj(zzp zzpVar);

    void zzk(zzat zzatVar, zzp zzpVar);

    void zzl(zzat zzatVar, String str, @Nullable String str2);

    void zzm(zzp zzpVar);

    void zzn(zzab zzabVar, zzp zzpVar);

    void zzo(zzab zzabVar);

    void zzp(zzp zzpVar);

    void zzq(long j, @Nullable String str, @Nullable String str2, String str3);

    void zzr(Bundle bundle, zzp zzpVar);

    void zzs(zzp zzpVar);

    void zzt(zzkq zzkqVar, zzp zzpVar);

    @Nullable
    byte[] zzu(zzat zzatVar, String str);
}
