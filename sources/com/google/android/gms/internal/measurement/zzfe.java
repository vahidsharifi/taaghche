package com.google.android.gms.internal.measurement;

import defpackage.rp4;
import defpackage.ug1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfe extends zzjz<zzfe, zzfd> implements zzlh {
    private static final zzfe zza;
    private int zze;
    private String zzf = "";
    private String zzg = "";

    static {
        zzfe zzfeVar = new zzfe();
        zza = zzfeVar;
        zzjz.f(zzfe.class, zzfeVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzfe();
        }
        ug1 ug1Var = null;
        if (i2 == 4) {
            return new zzfd(ug1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final String zzb() {
        return this.zzf;
    }

    public final String zzc() {
        return this.zzg;
    }
}
