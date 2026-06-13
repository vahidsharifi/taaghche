package com.google.android.gms.analytics;

import android.annotation.TargetApi;
import android.os.Build;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.VisibleForTesting;
import defpackage.ep4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
public final class zzh {
    public final zzk a;
    public final Clock b;
    public boolean c;
    public long d;
    public long e;
    public boolean f;
    public final Map<Class<? extends zzj>, zzj> g;
    public final List<zzt> h;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public zzh(zzh zzhVar) {
        this.a = zzhVar.a;
        this.b = zzhVar.b;
        this.d = zzhVar.d;
        this.e = zzhVar.e;
        this.h = new ArrayList(zzhVar.h);
        this.g = new HashMap(zzhVar.g.size());
        for (Map.Entry<Class<? extends zzj>, zzj> entry : zzhVar.g.entrySet()) {
            zzj zzjVarA = a(entry.getKey());
            entry.getValue().zzc(zzjVarA);
            this.g.put(entry.getKey(), zzjVarA);
        }
    }

    @TargetApi(19)
    public static <T extends zzj> T a(Class<T> cls) {
        try {
            return cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception e) {
            if (e instanceof InstantiationException) {
                throw new IllegalArgumentException("dataType doesn't have default constructor", e);
            }
            if (e instanceof IllegalAccessException) {
                throw new IllegalArgumentException("dataType default constructor is not accessible", e);
            }
            if (Build.VERSION.SDK_INT < 19 || !(e instanceof ReflectiveOperationException)) {
                throw new RuntimeException(e);
            }
            throw new IllegalArgumentException("Linkage exception", e);
        }
    }

    @VisibleForTesting
    public final long zza() {
        return this.d;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends com.google.android.gms.analytics.zzj>, com.google.android.gms.analytics.zzj>] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends com.google.android.gms.analytics.zzj>, com.google.android.gms.analytics.zzj>] */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @VisibleForTesting
    public final <T extends zzj> T zzb(Class<T> cls) {
        T t = (T) this.g.get(cls);
        if (t != null) {
            return t;
        }
        T t2 = (T) a(cls);
        this.g.put((Class<? extends zzj>) cls, t2);
        return t2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends com.google.android.gms.analytics.zzj>, com.google.android.gms.analytics.zzj>] */
    @Nullable
    @VisibleForTesting
    public final <T extends zzj> T zzc(Class<T> cls) {
        return (T) this.g.get(cls);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.HashMap, java.util.Map<java.lang.Class<? extends com.google.android.gms.analytics.zzj>, com.google.android.gms.analytics.zzj>] */
    @VisibleForTesting
    public final Collection<zzj> zze() {
        return this.g.values();
    }

    public final List<zzt> zzf() {
        return this.h;
    }

    @VisibleForTesting
    public final void zzg(zzj zzjVar) {
        Preconditions.checkNotNull(zzjVar);
        Class<?> cls = zzjVar.getClass();
        if (cls.getSuperclass() != zzj.class) {
            throw new IllegalArgumentException();
        }
        zzjVar.zzc(zzb(cls));
    }

    @VisibleForTesting
    public final void zzj(long j) {
        this.e = j;
    }

    @VisibleForTesting
    public final void zzk() {
        zzr zzrVar = this.a.a;
        zzrVar.getClass();
        if (this.f) {
            throw new IllegalStateException("Measurement prototype can't be submitted");
        }
        if (zzm()) {
            throw new IllegalStateException("Measurement can only be submitted once");
        }
        zzh zzhVar = new zzh(this);
        zzhVar.b.elapsedRealtime();
        long j = zzhVar.e;
        if (j != 0) {
            zzhVar.d = j;
        } else {
            zzhVar.d = zzhVar.b.currentTimeMillis();
        }
        zzhVar.c = true;
        zzrVar.c.execute(new ep4(zzrVar, zzhVar, 0));
    }

    @VisibleForTesting
    public final boolean zzm() {
        return this.c;
    }

    @VisibleForTesting
    public zzh(zzk zzkVar, Clock clock) {
        Preconditions.checkNotNull(zzkVar);
        Preconditions.checkNotNull(clock);
        this.a = zzkVar;
        this.b = clock;
        this.g = new HashMap();
        this.h = new ArrayList();
    }
}
