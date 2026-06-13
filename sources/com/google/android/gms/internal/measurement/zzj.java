package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzj {
    public final Map<String, Callable<? extends zzai>> a = new HashMap();

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.String, java.util.concurrent.Callable<? extends com.google.android.gms.internal.measurement.zzai>>] */
    public final void zza(String str, Callable<? extends zzai> callable) {
        this.a.put(str, callable);
    }
}
