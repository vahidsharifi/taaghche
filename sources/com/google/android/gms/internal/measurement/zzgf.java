package com.google.android.gms.internal.measurement;

import defpackage.fp0;
import defpackage.ro4;
import defpackage.rp4;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgf extends zzjz<zzgf, zzge> implements zzlh {
    private static final zzgf zza;
    private int zze;
    private int zzf;
    private zzkf zzg = ro4.d;

    static {
        zzgf zzgfVar = new zzgf();
        zza = zzgfVar;
        zzjz.f(zzgf.class, zzgfVar);
    }

    public static /* synthetic */ void l(zzgf zzgfVar, int i) {
        zzgfVar.zze |= 1;
        zzgfVar.zzf = i;
    }

    public static /* synthetic */ void m(zzgf zzgfVar, Iterable iterable) {
        zzkf zzkfVar = zzgfVar.zzg;
        if (!zzkfVar.zzc()) {
            zzgfVar.zzg = zzjz.i(zzkfVar);
        }
        zzih.b(iterable, zzgfVar.zzg);
    }

    public static zzge zzd() {
        return zza.g();
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new zzgf();
        }
        fp0 fp0Var = null;
        if (i2 == 4) {
            return new zzge(fp0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int zza() {
        return this.zzg.size();
    }

    public final int zzb() {
        return this.zzf;
    }

    public final long zzc(int i) {
        return this.zzg.zza(i);
    }

    public final List<Long> zzf() {
        return this.zzg;
    }

    public final boolean zzi() {
        return (this.zze & 1) != 0;
    }
}
