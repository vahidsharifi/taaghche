package com.google.android.gms.internal.auth;

import defpackage.oc4;
import defpackage.qc4;
import defpackage.uc4;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdk {
    public static <T> zzdg<T> zza(zzdg<T> zzdgVar) {
        return ((zzdgVar instanceof qc4) || (zzdgVar instanceof oc4)) ? zzdgVar : zzdgVar instanceof Serializable ? new oc4(zzdgVar) : new qc4(zzdgVar);
    }

    public static <T> zzdg<T> zzb(T t) {
        return new uc4(t);
    }
}
