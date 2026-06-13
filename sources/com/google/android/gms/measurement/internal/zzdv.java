package com.google.android.gms.measurement.internal;

import androidx.annotation.GuardedBy;
import com.google.android.gms.common.util.VisibleForTesting;
import defpackage.nd4;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public final class zzdv<V> {
    public static final Object g = new Object();
    public final String a;
    public final nd4<V> b;
    public final V c;
    public final V d;
    public final Object e = new Object();

    @GuardedBy("cachingLock")
    public volatile V f = null;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zzdv(String str, Object obj, Object obj2, nd4 nd4Var) {
        this.a = str;
        this.c = obj;
        this.d = obj2;
        this.b = nd4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final V zza(V r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.e
            monitor-enter(r0)
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6c
            if (r4 == 0) goto L7
            return r4
        L7:
            com.google.android.gms.measurement.internal.zzaa r4 = defpackage.m80.a
            if (r4 == 0) goto L69
            java.lang.Object r4 = com.google.android.gms.measurement.internal.zzdv.g
            monitor-enter(r4)
            boolean r0 = com.google.android.gms.measurement.internal.zzaa.zza()     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L1f
            V r0 = r3.f     // Catch: java.lang.Throwable -> L66
            if (r0 != 0) goto L1b
            V r0 = r3.c     // Catch: java.lang.Throwable -> L66
            goto L1d
        L1b:
            V r0 = r3.f     // Catch: java.lang.Throwable -> L66
        L1d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L66
            return r0
        L1f:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L66
            java.util.List<com.google.android.gms.measurement.internal.zzdv<?>> r4 = com.google.android.gms.measurement.internal.zzdw.a     // Catch: java.lang.SecurityException -> L53
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.SecurityException -> L53
        L26:
            boolean r0 = r4.hasNext()     // Catch: java.lang.SecurityException -> L53
            if (r0 == 0) goto L54
            java.lang.Object r0 = r4.next()     // Catch: java.lang.SecurityException -> L53
            com.google.android.gms.measurement.internal.zzdv r0 = (com.google.android.gms.measurement.internal.zzdv) r0     // Catch: java.lang.SecurityException -> L53
            boolean r1 = com.google.android.gms.measurement.internal.zzaa.zza()     // Catch: java.lang.SecurityException -> L53
            if (r1 != 0) goto L4b
            r1 = 0
            nd4<V> r2 = r0.b     // Catch: java.lang.IllegalStateException -> L41 java.lang.SecurityException -> L53
            if (r2 == 0) goto L41
            java.lang.Object r1 = r2.zza()     // Catch: java.lang.IllegalStateException -> L41 java.lang.SecurityException -> L53
        L41:
            java.lang.Object r2 = com.google.android.gms.measurement.internal.zzdv.g     // Catch: java.lang.SecurityException -> L53
            monitor-enter(r2)     // Catch: java.lang.SecurityException -> L53
            r0.f = r1     // Catch: java.lang.Throwable -> L48
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L48
            goto L26
        L48:
            r4 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L48
            throw r4     // Catch: java.lang.SecurityException -> L53
        L4b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.SecurityException -> L53
            java.lang.String r0 = "Refreshing flag cache must be done on a worker thread."
            r4.<init>(r0)     // Catch: java.lang.SecurityException -> L53
            throw r4     // Catch: java.lang.SecurityException -> L53
        L53:
        L54:
            nd4<V> r4 = r3.b
            if (r4 != 0) goto L5b
            V r4 = r3.c
            return r4
        L5b:
            java.lang.Object r4 = r4.zza()     // Catch: java.lang.IllegalStateException -> L60 java.lang.SecurityException -> L63
            return r4
        L60:
            V r4 = r3.c
            return r4
        L63:
            V r4 = r3.c
            return r4
        L66:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L66
            throw r0
        L69:
            V r4 = r3.c
            return r4
        L6c:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6c
            goto L70
        L6f:
            throw r4
        L70:
            goto L6f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzdv.zza(java.lang.Object):java.lang.Object");
    }

    public final String zzb() {
        return this.a;
    }
}
