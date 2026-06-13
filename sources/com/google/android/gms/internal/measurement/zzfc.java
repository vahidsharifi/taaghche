package com.google.android.gms.internal.measurement;

import defpackage.qp4;
import defpackage.rp4;
import defpackage.ug1;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfc extends zzjz<zzfc, zzfb> implements zzlh {
    private static final zzfc zza;
    private int zze;
    private long zzf;
    private String zzg = "";
    private int zzh;
    private zzkg<zzfe> zzi;
    private zzkg<zzfa> zzj;
    private zzkg<zzeh> zzk;
    private String zzl;
    private boolean zzm;
    private zzkg<zzgo> zzn;

    static {
        zzfc zzfcVar = new zzfc();
        zza = zzfcVar;
        zzjz.f(zzfc.class, zzfcVar);
    }

    public zzfc() {
        qp4<Object> qp4Var = qp4.d;
        this.zzi = qp4Var;
        this.zzj = qp4Var;
        this.zzk = qp4Var;
        this.zzl = "";
        this.zzn = qp4Var;
    }

    public static /* synthetic */ void l(zzfc zzfcVar, int i, zzfa zzfaVar) {
        zzfaVar.getClass();
        zzkg<zzfa> zzkgVar = zzfcVar.zzj;
        if (!zzkgVar.zzc()) {
            zzfcVar.zzj = zzjz.d(zzkgVar);
        }
        zzfcVar.zzj.set(i, zzfaVar);
    }

    public static void m(zzfc zzfcVar) {
        zzfcVar.zzk = qp4.d;
    }

    public static zzfb zze() {
        return zza.g();
    }

    public static zzfc zzg() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0004\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", zzfe.class, "zzj", zzfa.class, "zzk", zzeh.class, "zzl", "zzm", "zzn", zzgo.class});
        }
        if (i2 == 3) {
            return new zzfc();
        }
        ug1 ug1Var = null;
        if (i2 == 4) {
            return new zzfb(ug1Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int zza() {
        return this.zzn.size();
    }

    public final int zzb() {
        return this.zzj.size();
    }

    public final long zzc() {
        return this.zzf;
    }

    public final zzfa zzd(int i) {
        return this.zzj.get(i);
    }

    public final String zzh() {
        return this.zzg;
    }

    public final List<zzeh> zzi() {
        return this.zzk;
    }

    public final List<zzgo> zzj() {
        return this.zzn;
    }

    public final List<zzfe> zzk() {
        return this.zzi;
    }

    public final boolean zzo() {
        return this.zzm;
    }

    public final boolean zzp() {
        return (this.zze & 2) != 0;
    }

    public final boolean zzq() {
        return (this.zze & 1) != 0;
    }
}
