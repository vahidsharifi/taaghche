package com.google.android.gms.measurement.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzic {
    public boolean a;

    @Nullable
    public final String zza;

    @Nullable
    public final String zzb;
    public final long zzc;
    public final boolean zze;
    public final long zzf;

    public zzic(@Nullable String str, @Nullable String str2, long j) {
        this(str, str2, j, false, 0L);
    }

    public zzic(@Nullable String str, @Nullable String str2, long j, boolean z, long j2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j;
        this.a = false;
        this.zze = z;
        this.zzf = j2;
    }
}
