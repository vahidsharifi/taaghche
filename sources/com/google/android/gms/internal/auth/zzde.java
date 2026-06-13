package com.google.android.gms.internal.auth;

import defpackage.ac4;
import defpackage.jc4;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzde<T> implements Serializable {
    public static <T> zzde<T> zzc() {
        return ac4.a;
    }

    public static <T> zzde<T> zzd(T t) {
        return new jc4(t);
    }

    public abstract T zza();

    public abstract boolean zzb();
}
