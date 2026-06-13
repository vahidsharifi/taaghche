package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzro {
    private final Map<String, zzak> zza;
    private final zzak zzb;

    public /* synthetic */ zzro(Map map, zzak zzakVar, zzrn zzrnVar) {
        this.zza = map;
        this.zzb = zzakVar;
    }

    public static zzrq zzb() {
        return new zzrq(null);
    }

    public final String toString() {
        String strValueOf = String.valueOf(Collections.unmodifiableMap(this.zza));
        String strValueOf2 = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 32 + strValueOf2.length());
        sb.append("Properties: ");
        sb.append(strValueOf);
        sb.append(" pushAfterEvaluate: ");
        sb.append(strValueOf2);
        return sb.toString();
    }

    public final zzak zza() {
        return this.zzb;
    }

    public final Map<String, zzak> zzc() {
        return Collections.unmodifiableMap(this.zza);
    }

    public final void zzd(String str, zzak zzakVar) {
        this.zza.put(str, zzakVar);
    }
}
