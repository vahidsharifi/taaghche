package com.google.android.gms.internal.auth;

import defpackage.ai4;
import defpackage.ci4;
import defpackage.hd4;
import defpackage.ic;
import defpackage.mi4;
import defpackage.ni4;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhi extends zzeq<zzhi, zzhh> implements zzfr {
    private static final zzhi zzb;
    private zzeu<String> zzd = ci4.d;

    static {
        zzhi zzhiVar = new zzhi();
        zzb = zzhiVar;
        zzeq.c(zzhiVar);
    }

    public static zzhi zzl(byte[] bArr) throws zzew {
        zzhi zzhiVar = zzb;
        int length = bArr.length;
        zzeg zzegVarZza = zzeg.zza();
        zzeq zzeqVar = (zzeq) zzhiVar.d(4);
        try {
            ai4 ai4Var = ai4.c;
            ni4 ni4VarA = ai4Var.a(zzeqVar.getClass());
            ni4VarA.c(zzeqVar, bArr, 0, length, new hd4(zzegVarZza));
            ni4VarA.a(zzeqVar);
            if (zzeqVar.zza != 0) {
                throw new RuntimeException();
            }
            boolean zB = true;
            byte bByteValue = ((Byte) zzeqVar.d(1)).byteValue();
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zB = false;
                } else {
                    zB = ai4Var.a(zzeqVar.getClass()).b(zzeqVar);
                    zzeqVar.d(2);
                }
            }
            if (zB) {
                return (zzhi) zzeqVar;
            }
            zzew zzewVar = new zzew(new zzgo(zzeqVar).getMessage());
            zzewVar.zze(zzeqVar);
            throw zzewVar;
        } catch (zzew e) {
            e.zze(zzeqVar);
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof zzew) {
                throw ((zzew) e2.getCause());
            }
            zzew zzewVar2 = new zzew(e2);
            zzewVar2.zze(zzeqVar);
            throw zzewVar2;
        } catch (IndexOutOfBoundsException unused) {
            zzew zzewVarD = zzew.d();
            zzewVarD.zze(zzeqVar);
            throw zzewVarD;
        }
    }

    @Override // com.google.android.gms.internal.auth.zzeq
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new mi4(zzb, new Object[]{"zzd"});
        }
        if (i2 == 3) {
            return new zzhi();
        }
        ic icVar = null;
        if (i2 == 4) {
            return new zzhh(icVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final List<String> zzm() {
        return this.zzd;
    }
}
