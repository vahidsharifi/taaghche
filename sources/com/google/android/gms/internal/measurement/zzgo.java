package com.google.android.gms.internal.measurement;

import defpackage.m80;
import defpackage.qp4;
import defpackage.rp4;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgo extends zzjz<zzgo, zzgn> implements zzlh {
    private static final zzgo zza;
    private int zze;
    private zzkg<zzgt> zzf = qp4.d;
    private zzgk zzg;

    static {
        zzgo zzgoVar = new zzgo();
        zza = zzgoVar;
        zzjz.f(zzgo.class, zzgoVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", zzgt.class, "zzg"});
        }
        if (i2 == 3) {
            return new zzgo();
        }
        m80 m80Var = null;
        if (i2 == 4) {
            return new zzgn(m80Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final zzgk zza() {
        zzgk zzgkVar = this.zzg;
        return zzgkVar == null ? zzgk.zzc() : zzgkVar;
    }

    public final List<zzgt> zzc() {
        return this.zzf;
    }
}
