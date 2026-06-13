package com.google.android.gms.internal.measurement;

import defpackage.dl4;
import defpackage.ol4;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzhz<T> implements Serializable {
    public static <T> zzhz<T> zzc() {
        return dl4.a;
    }

    public static <T> zzhz<T> zzd(T t) {
        return new ol4(t);
    }

    public abstract T zza();

    public abstract boolean zzb();
}
