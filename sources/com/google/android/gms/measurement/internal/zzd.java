package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import androidx.collection.ArrayMap;
import defpackage.i34;
import defpackage.ie4;
import defpackage.jt0;
import defpackage.p74;
import defpackage.s6;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzd extends ie4 {
    public final Map<String, Long> b;
    public final Map<String, Integer> c;
    public long d;

    public zzd(zzfs zzfsVar) {
        super(zzfsVar);
        this.c = new ArrayMap();
        this.b = new ArrayMap();
    }

    @WorkerThread
    public final void a(long j, zzic zzicVar) {
        if (zzicVar == null) {
            jt0.b(this.a, "Not logging ad exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.a.zzay().zzj().zzb("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("_xt", j);
        zzku.zzJ(zzicVar, bundle, true);
        this.a.zzq().c("am", "_xa", bundle);
    }

    @WorkerThread
    public final void b(String str, long j, zzic zzicVar) {
        if (zzicVar == null) {
            jt0.b(this.a, "Not logging ad unit exposure. No active activity");
            return;
        }
        if (j < 1000) {
            this.a.zzay().zzj().zzb("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("_ai", str);
        bundle.putLong("_xt", j);
        zzku.zzJ(zzicVar, bundle, true);
        this.a.zzq().c("am", "_xu", bundle);
    }

    @WorkerThread
    public final void c(long j) {
        Iterator<String> it = this.b.keySet().iterator();
        while (it.hasNext()) {
            this.b.put(it.next(), Long.valueOf(j));
        }
        if (this.b.isEmpty()) {
            return;
        }
        this.d = j;
    }

    public final void zzd(String str, long j) {
        if (str == null || str.length() == 0) {
            s6.e(this.a, "Ad unit id must be a non-empty string");
        } else {
            this.a.zzaz().zzp(new i34(this, str, j));
        }
    }

    public final void zze(String str, long j) {
        if (str == null || str.length() == 0) {
            s6.e(this.a, "Ad unit id must be a non-empty string");
        } else {
            this.a.zzaz().zzp(new p74(this, str, j));
        }
    }

    @WorkerThread
    public final void zzf(long j) {
        zzic zzicVarZzj = this.a.zzs().zzj(false);
        for (String str : this.b.keySet()) {
            b(str, j - this.b.get(str).longValue(), zzicVarZzj);
        }
        if (!this.b.isEmpty()) {
            a(j - this.d, zzicVarZzj);
        }
        c(j);
    }
}
