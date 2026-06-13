package com.google.android.gms.internal.measurement;

import defpackage.m80;
import defpackage.qp4;
import defpackage.rp4;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgm extends zzjz<zzgm, zzgl> implements zzlh {
    private static final zzgm zza;
    private int zze;
    private String zzf = "";
    private zzkg<zzgt> zzg = qp4.d;

    static {
        zzgm zzgmVar = new zzgm();
        zza = zzgmVar;
        zzjz.f(zzgm.class, zzgmVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", zzgt.class});
        }
        if (i2 == 3) {
            return new zzgm();
        }
        m80 m80Var = null;
        if (i2 == 4) {
            return new zzgl(m80Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String zzb() {
        return this.zzf;
    }

    public final List<zzgt> zzc() {
        return this.zzg;
    }
}
