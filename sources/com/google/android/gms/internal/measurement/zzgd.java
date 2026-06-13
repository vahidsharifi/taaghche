package com.google.android.gms.internal.measurement;

import defpackage.fp0;
import defpackage.qp4;
import defpackage.ro4;
import defpackage.rp4;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgd extends zzjz<zzgd, zzgc> implements zzlh {
    private static final zzgd zza;
    private zzkf zze;
    private zzkf zzf;
    private zzkg<zzfm> zzg;
    private zzkg<zzgf> zzh;

    static {
        zzgd zzgdVar = new zzgd();
        zza = zzgdVar;
        zzjz.f(zzgd.class, zzgdVar);
    }

    public zzgd() {
        ro4 ro4Var = ro4.d;
        this.zze = ro4Var;
        this.zzf = ro4Var;
        qp4<Object> qp4Var = qp4.d;
        this.zzg = qp4Var;
        this.zzh = qp4Var;
    }

    public static /* synthetic */ void l(zzgd zzgdVar, Iterable iterable) {
        zzkf zzkfVar = zzgdVar.zze;
        if (!zzkfVar.zzc()) {
            zzgdVar.zze = zzjz.i(zzkfVar);
        }
        zzih.b(iterable, zzgdVar.zze);
    }

    public static void m(zzgd zzgdVar) {
        zzgdVar.zze = ro4.d;
    }

    public static /* synthetic */ void n(zzgd zzgdVar, Iterable iterable) {
        zzkf zzkfVar = zzgdVar.zzf;
        if (!zzkfVar.zzc()) {
            zzgdVar.zzf = zzjz.i(zzkfVar);
        }
        zzih.b(iterable, zzgdVar.zzf);
    }

    public static void o(zzgd zzgdVar) {
        zzgdVar.zzf = ro4.d;
    }

    public static void p(zzgd zzgdVar, Iterable iterable) {
        zzkg<zzfm> zzkgVar = zzgdVar.zzg;
        if (!zzkgVar.zzc()) {
            zzgdVar.zzg = zzjz.d(zzkgVar);
        }
        zzih.b(iterable, zzgdVar.zzg);
    }

    public static void q(zzgd zzgdVar, int i) {
        zzkg<zzfm> zzkgVar = zzgdVar.zzg;
        if (!zzkgVar.zzc()) {
            zzgdVar.zzg = zzjz.d(zzkgVar);
        }
        zzgdVar.zzg.remove(i);
    }

    public static void r(zzgd zzgdVar, Iterable iterable) {
        zzkg<zzgf> zzkgVar = zzgdVar.zzh;
        if (!zzkgVar.zzc()) {
            zzgdVar.zzh = zzjz.d(zzkgVar);
        }
        zzih.b(iterable, zzgdVar.zzh);
    }

    public static void s(zzgd zzgdVar, int i) {
        zzkg<zzgf> zzkgVar = zzgdVar.zzh;
        if (!zzkgVar.zzc()) {
            zzgdVar.zzh = zzjz.d(zzkgVar);
        }
        zzgdVar.zzh.remove(i);
    }

    public static zzgc zzf() {
        return zza.g();
    }

    public static zzgd zzh() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", zzfm.class, "zzh", zzgf.class});
        }
        if (i2 == 3) {
            return new zzgd();
        }
        fp0 fp0Var = null;
        if (i2 == 4) {
            return new zzgc(fp0Var);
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
        return this.zzf.size();
    }

    public final int zzc() {
        return this.zzh.size();
    }

    public final int zzd() {
        return this.zze.size();
    }

    public final zzfm zze(int i) {
        return this.zzg.get(i);
    }

    public final zzgf zzi(int i) {
        return this.zzh.get(i);
    }

    public final List<zzfm> zzj() {
        return this.zzg;
    }

    public final List<Long> zzk() {
        return this.zzf;
    }

    public final List<zzgf> zzm() {
        return this.zzh;
    }

    public final List<Long> zzn() {
        return this.zze;
    }
}
