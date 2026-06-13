package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzaw {
    public final List<zzbl> a = new ArrayList();

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<com.google.android.gms.internal.measurement.zzbl>] */
    public final zzap a(String str) {
        if (!this.a.contains(zzh.zze(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        String strValueOf = String.valueOf(str);
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "Command not implemented: ".concat(strValueOf) : new String("Command not implemented: "));
    }

    public abstract zzap zza(String str, zzg zzgVar, List<zzap> list);
}
