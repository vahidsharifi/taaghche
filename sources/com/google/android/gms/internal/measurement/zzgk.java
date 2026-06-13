package com.google.android.gms.internal.measurement;

import defpackage.m80;
import defpackage.qp4;
import defpackage.rp4;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgk extends zzjz<zzgk, zzgj> implements zzlh {
    private static final zzgk zza;
    private zzkg<zzgm> zze = qp4.d;

    static {
        zzgk zzgkVar = new zzgk();
        zza = zzgkVar;
        zzjz.f(zzgk.class, zzgkVar);
    }

    public static zzgk zzc() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", zzgm.class});
        }
        if (i2 == 3) {
            return new zzgk();
        }
        m80 m80Var = null;
        if (i2 == 4) {
            return new zzgj(m80Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int zza() {
        return this.zze.size();
    }

    public final List<zzgm> zzd() {
        return this.zze;
    }
}
