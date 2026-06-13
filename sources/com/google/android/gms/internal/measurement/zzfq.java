package com.google.android.gms.internal.measurement;

import defpackage.fp0;
import defpackage.rp4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfq extends zzjz<zzfq, zzfp> implements zzlh {
    private static final zzfq zza;
    private int zze;
    private String zzf = "";
    private long zzg;

    static {
        zzfq zzfqVar = new zzfq();
        zza = zzfqVar;
        zzjz.f(zzfq.class, zzfqVar);
    }

    public static /* synthetic */ void l(zzfq zzfqVar, String str) {
        str.getClass();
        zzfqVar.zze |= 1;
        zzfqVar.zzf = str;
    }

    public static /* synthetic */ void m(zzfq zzfqVar, long j) {
        zzfqVar.zze |= 2;
        zzfqVar.zzg = j;
    }

    public static zzfp zza() {
        return zza.g();
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzfq();
        }
        fp0 fp0Var = null;
        if (i2 == 4) {
            return new zzfp(fp0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
