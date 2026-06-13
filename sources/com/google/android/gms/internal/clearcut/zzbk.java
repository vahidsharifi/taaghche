package com.google.android.gms.internal.clearcut;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbk {
    public static long zza(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static int zzm(int i) {
        return (-(i & 1)) ^ (i >>> 1);
    }

    public abstract int zzaf();

    public abstract int zzl(int i);
}
