package com.google.android.gms.internal.firebase_messaging;

/* JADX INFO: loaded from: classes2.dex */
public final class zzl {
    public static int zza(int i, int i2) {
        long j = ((long) i) << 1;
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }
}
