package com.google.android.gms.internal.gtm;

import com.google.firebase.messaging.Constants;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzwt {
    private static final zzwt zza = new zzwt();
    private final ConcurrentMap<Class<?>, zzwx<?>> zzc = new ConcurrentHashMap();
    private final zzwy zzb = new zzwc();

    private zzwt() {
    }

    public static zzwt zza() {
        return zza;
    }

    public final <T> zzwx<T> zzb(Class<T> cls) {
        zzvi.zzf(cls, Constants.FirelogAnalytics.PARAM_MESSAGE_TYPE);
        zzwx<T> zzwxVarZza = (zzwx) this.zzc.get(cls);
        if (zzwxVarZza == null) {
            zzwxVarZza = this.zzb.zza(cls);
            zzvi.zzf(cls, Constants.FirelogAnalytics.PARAM_MESSAGE_TYPE);
            zzvi.zzf(zzwxVarZza, "schema");
            zzwx<T> zzwxVar = (zzwx) this.zzc.putIfAbsent(cls, zzwxVarZza);
            if (zzwxVar != null) {
                return zzwxVar;
            }
        }
        return zzwxVarZza;
    }
}
