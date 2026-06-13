package com.google.android.gms.internal.measurement;

import defpackage.fp0;
import defpackage.rp4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfu extends zzjz<zzfu, zzft> implements zzlh {
    private static final zzfu zza;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private zzfi zzh;

    static {
        zzfu zzfuVar = new zzfu();
        zza = zzfuVar;
        zzjz.f(zzfu.class, zzfuVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new zzfu();
        }
        fp0 fp0Var = null;
        if (i2 == 4) {
            return new zzft(fp0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
