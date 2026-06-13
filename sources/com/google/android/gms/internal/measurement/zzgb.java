package com.google.android.gms.internal.measurement;

import defpackage.fp0;
import defpackage.li4;
import defpackage.qp4;
import defpackage.rp4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgb extends zzjz<zzgb, zzfz> implements zzlh {
    private static final zzgb zza;
    private int zze;
    private int zzf = 1;
    private zzkg<zzfq> zzg = qp4.d;

    static {
        zzgb zzgbVar = new zzgb();
        zza = zzgbVar;
        zzjz.f(zzgb.class, zzgbVar);
    }

    public static /* synthetic */ void l(zzgb zzgbVar, zzfq zzfqVar) {
        zzfqVar.getClass();
        zzkg<zzfq> zzkgVar = zzgbVar.zzg;
        if (!zzkgVar.zzc()) {
            zzgbVar.zzg = zzjz.d(zzkgVar);
        }
        zzgbVar.zzg.add(zzfqVar);
    }

    public static zzfz zza() {
        return zza.g();
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zze", "zzf", li4.a, "zzg", zzfq.class});
        }
        if (i2 == 3) {
            return new zzgb();
        }
        fp0 fp0Var = null;
        if (i2 == 4) {
            return new zzfz(fp0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
