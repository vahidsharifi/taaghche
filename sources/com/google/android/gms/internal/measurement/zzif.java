package com.google.android.gms.internal.measurement;

import defpackage.pl4;
import defpackage.rl4;
import defpackage.tl4;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzif {
    public static <T> zzib<T> zza(zzib<T> zzibVar) {
        return ((zzibVar instanceof rl4) || (zzibVar instanceof pl4)) ? zzibVar : zzibVar instanceof Serializable ? new pl4(zzibVar) : new rl4(zzibVar);
    }

    public static <T> zzib<T> zzb(T t) {
        return new tl4(t);
    }
}
