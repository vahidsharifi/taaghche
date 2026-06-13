package com.google.android.gms.internal.measurement;

import defpackage.gn4;
import defpackage.sp4;
import defpackage.sq4;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzjg extends zzin {
    public static final Logger b = Logger.getLogger(zzjg.class.getName());
    public static final boolean c = sq4.e;
    public gn4 a;

    public zzjg() {
    }

    public /* synthetic */ zzjg(zzjf zzjfVar) {
    }

    @Deprecated
    public static int a(int i, zzlg zzlgVar, sp4 sp4Var) {
        int iZzA = zzA(i << 3);
        int i2 = iZzA + iZzA;
        zzih zzihVar = (zzih) zzlgVar;
        int iA = zzihVar.a();
        if (iA == -1) {
            iA = sp4Var.zza(zzihVar);
            zzihVar.c(iA);
        }
        return i2 + iA;
    }

    public static int b(zzlg zzlgVar, sp4 sp4Var) {
        zzih zzihVar = (zzih) zzlgVar;
        int iA = zzihVar.a();
        if (iA == -1) {
            iA = sp4Var.zza(zzihVar);
            zzihVar.c(iA);
        }
        return zzA(iA) + iA;
    }

    public static int zzA(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzB(long j) {
        int i;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i = 6;
        } else {
            i = 2;
        }
        if (((-2097152) & j) != 0) {
            i += 2;
            j >>>= 14;
        }
        return (j & (-16384)) != 0 ? i + 1 : i;
    }

    public static zzjg zzC(byte[] bArr) {
        return new a(bArr, bArr.length);
    }

    public static int zzt(zziy zziyVar) {
        int iZzd = zziyVar.zzd();
        return zzA(iZzd) + iZzd;
    }

    public static int zzv(int i) {
        if (i >= 0) {
            return zzA(i);
        }
        return 10;
    }

    public static int zzw(zzkm zzkmVar) {
        int iZza = zzkmVar.zza();
        return zzA(iZza) + iZza;
    }

    public static int zzy(String str) {
        int length;
        try {
            length = b.c(str);
        } catch (zzmw unused) {
            length = str.getBytes(zzkh.a).length;
        }
        return zzA(length) + length;
    }

    public static int zzz(int i) {
        return zzA(i << 3);
    }

    public final void zzD() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract int zza();

    public abstract void zzb(byte b2);

    public abstract void zzd(int i, boolean z);

    public abstract void zze(int i, zziy zziyVar);

    public abstract void zzf(int i, int i2);

    public abstract void zzg(int i);

    public abstract void zzh(int i, long j);

    public abstract void zzi(long j);

    public abstract void zzj(int i, int i2);

    public abstract void zzk(int i);

    public abstract void zzl(byte[] bArr, int i, int i2);

    public abstract void zzm(int i, String str);

    public abstract void zzo(int i, int i2);

    public abstract void zzp(int i, int i2);

    public abstract void zzq(int i);

    public abstract void zzr(int i, long j);

    public abstract void zzs(long j);
}
