package com.google.android.gms.internal.gtm;

import java.lang.Thread;

/* JADX INFO: loaded from: classes2.dex */
final class zzbu implements Thread.UncaughtExceptionHandler {
    public final /* synthetic */ zzbv zza;

    public zzbu(zzbv zzbvVar) {
        this.zza = zzbvVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        zzfb zzfbVarZzn = this.zza.zzn();
        if (zzfbVarZzn != null) {
            zzfbVarZzn.zzK("Job execution failed", th);
        }
    }
}
