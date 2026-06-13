package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import defpackage.fp0;
import defpackage.qp4;
import defpackage.rp4;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfs extends zzjz<zzfs, zzfr> implements zzlh {
    private static final zzfs zza;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = "";
    private String zzg = "";
    private zzkg<zzfs> zzk = qp4.d;

    static {
        zzfs zzfsVar = new zzfs();
        zza = zzfsVar;
        zzjz.f(zzfs.class, zzfsVar);
    }

    public static /* synthetic */ void l(zzfs zzfsVar, String str) {
        str.getClass();
        zzfsVar.zze |= 1;
        zzfsVar.zzf = str;
    }

    public static /* synthetic */ void m(zzfs zzfsVar, String str) {
        str.getClass();
        zzfsVar.zze |= 2;
        zzfsVar.zzg = str;
    }

    public static /* synthetic */ void n(zzfs zzfsVar) {
        zzfsVar.zze &= -3;
        zzfsVar.zzg = zza.zzg;
    }

    public static /* synthetic */ void o(zzfs zzfsVar, long j) {
        zzfsVar.zze |= 4;
        zzfsVar.zzh = j;
    }

    public static /* synthetic */ void p(zzfs zzfsVar) {
        zzfsVar.zze &= -5;
        zzfsVar.zzh = 0L;
    }

    public static /* synthetic */ void q(zzfs zzfsVar, double d) {
        zzfsVar.zze |= 16;
        zzfsVar.zzj = d;
    }

    public static /* synthetic */ void r(zzfs zzfsVar) {
        zzfsVar.zze &= -17;
        zzfsVar.zzj = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public static void s(zzfs zzfsVar, zzfs zzfsVar2) {
        zzfsVar2.getClass();
        zzkg<zzfs> zzkgVar = zzfsVar.zzk;
        if (!zzkgVar.zzc()) {
            zzfsVar.zzk = zzjz.d(zzkgVar);
        }
        zzfsVar.zzk.add(zzfsVar2);
    }

    public static void t(zzfs zzfsVar, Iterable iterable) {
        zzkg<zzfs> zzkgVar = zzfsVar.zzk;
        if (!zzkgVar.zzc()) {
            zzfsVar.zzk = zzjz.d(zzkgVar);
        }
        zzih.b(iterable, zzfsVar.zzk);
    }

    public static void u(zzfs zzfsVar) {
        zzfsVar.zzk = qp4.d;
    }

    public static zzfr zze() {
        return zza.g();
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzfs.class});
        }
        if (i2 == 3) {
            return new zzfs();
        }
        fp0 fp0Var = null;
        if (i2 == 4) {
            return new zzfr(fp0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final double zza() {
        return this.zzj;
    }

    public final float zzb() {
        return this.zzi;
    }

    public final int zzc() {
        return this.zzk.size();
    }

    public final long zzd() {
        return this.zzh;
    }

    public final String zzg() {
        return this.zzf;
    }

    public final String zzh() {
        return this.zzg;
    }

    public final List<zzfs> zzi() {
        return this.zzk;
    }

    public final boolean zzu() {
        return (this.zze & 16) != 0;
    }

    public final boolean zzv() {
        return (this.zze & 8) != 0;
    }

    public final boolean zzw() {
        return (this.zze & 4) != 0;
    }

    public final boolean zzx() {
        return (this.zze & 1) != 0;
    }

    public final boolean zzy() {
        return (this.zze & 2) != 0;
    }
}
