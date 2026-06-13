package com.google.android.gms.internal.measurement;

import defpackage.fp0;
import defpackage.qp4;
import defpackage.rp4;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfw extends zzjz<zzfw, zzfv> implements zzlh {
    private static final zzfw zza;
    private zzkg<zzfy> zze = qp4.d;

    static {
        zzfw zzfwVar = new zzfw();
        zza = zzfwVar;
        zzjz.f(zzfw.class, zzfwVar);
    }

    public static /* synthetic */ void l(zzfw zzfwVar, zzfy zzfyVar) {
        zzfyVar.getClass();
        zzkg<zzfy> zzkgVar = zzfwVar.zze;
        if (!zzkgVar.zzc()) {
            zzfwVar.zze = zzjz.d(zzkgVar);
        }
        zzfwVar.zze.add(zzfyVar);
    }

    public static zzfv zza() {
        return zza.g();
    }

    @Override // com.google.android.gms.internal.measurement.zzjz
    public final Object j(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new rp4(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", zzfy.class});
        }
        if (i2 == 3) {
            return new zzfw();
        }
        fp0 fp0Var = null;
        if (i2 == 4) {
            return new zzfv(fp0Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final zzfy zzc(int i) {
        return this.zze.get(0);
    }

    public final List<zzfy> zzd() {
        return this.zze;
    }
}
