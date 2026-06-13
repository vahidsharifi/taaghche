package com.google.android.gms.internal.measurement;

import defpackage.bg4;
import defpackage.nu;
import defpackage.qp4;
import defpackage.rp4;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzex extends zzjz<zzex, zzet> implements zzlh {
    private static final zzex zza;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = "";
    private zzkg<String> zzi = qp4.d;

    static {
        zzex zzexVar = new zzex();
        zza = zzexVar;
        zzjz.f(zzex.class, zzexVar);
    }

    public static zzex zzc() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", bg4.a, "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new zzex();
        }
        nu nuVar = null;
        if (i2 == 4) {
            return new zzet(nuVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int zza() {
        return this.zzi.size();
    }

    public final String zzd() {
        return this.zzg;
    }

    public final List<String> zze() {
        return this.zzi;
    }

    public final boolean zzf() {
        return this.zzh;
    }

    public final boolean zzg() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzh() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzi() {
        return (this.zze & 1) != 0;
    }

    public final int zzj() {
        int iZza = zzew.zza(this.zzf);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }
}
