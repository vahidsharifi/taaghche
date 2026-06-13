package defpackage;

import com.google.android.gms.internal.places.zzbc;
import com.google.android.gms.internal.places.zzdr;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class rd4 extends md4<zzdr, zzdr> {
    @Override // defpackage.md4
    public final /* synthetic */ void a(zzdr zzdrVar, int i, long j) {
        zzdrVar.a(i << 3, Long.valueOf(j));
    }

    @Override // defpackage.md4
    public final /* synthetic */ void b(zzdr zzdrVar, lf4 lf4Var) {
        zzdrVar.zzc(lf4Var);
    }

    @Override // defpackage.md4
    public final void c(Object obj) {
        ((zzbc) obj).zzih.zzab();
    }

    @Override // defpackage.md4
    public final void d(zzdr zzdrVar, lf4 lf4Var) {
        zzdr zzdrVar2 = zzdrVar;
        zzdrVar2.getClass();
        w54 w54Var = (w54) lf4Var;
        w54Var.getClass();
        if (zzbc.zze.zziw != zzbc.zze.zzix) {
            for (int i = 0; i < zzdrVar2.a; i++) {
                w54Var.e(zzdrVar2.b[i] >>> 3, zzdrVar2.c[i]);
            }
            return;
        }
        int i2 = zzdrVar2.a;
        while (true) {
            i2--;
            if (i2 < 0) {
                return;
            } else {
                w54Var.e(zzdrVar2.b[i2] >>> 3, zzdrVar2.c[i2]);
            }
        }
    }

    @Override // defpackage.md4
    public final zzdr e() {
        return new zzdr();
    }

    @Override // defpackage.md4
    public final void f(Object obj, zzdr zzdrVar) {
        ((zzbc) obj).zzih = zzdrVar;
    }

    @Override // defpackage.md4
    public final zzdr g(zzdr zzdrVar, zzdr zzdrVar2) {
        zzdr zzdrVar3 = zzdrVar;
        zzdr zzdrVar4 = zzdrVar2;
        if (zzdrVar4.equals(zzdr.zzdh())) {
            return zzdrVar3;
        }
        int i = zzdrVar3.a + zzdrVar4.a;
        int[] iArrCopyOf = Arrays.copyOf(zzdrVar3.b, i);
        System.arraycopy(zzdrVar4.b, 0, iArrCopyOf, zzdrVar3.a, zzdrVar4.a);
        Object[] objArrCopyOf = Arrays.copyOf(zzdrVar3.c, i);
        System.arraycopy(zzdrVar4.c, 0, objArrCopyOf, zzdrVar3.a, zzdrVar4.a);
        return new zzdr(i, iArrCopyOf, objArrCopyOf, true);
    }

    @Override // defpackage.md4
    public final /* synthetic */ int h(zzdr zzdrVar) {
        return zzdrVar.zzbh();
    }

    @Override // defpackage.md4
    public final /* synthetic */ zzdr i(Object obj) {
        return ((zzbc) obj).zzih;
    }

    @Override // defpackage.md4
    public final /* synthetic */ int j(zzdr zzdrVar) {
        return zzdrVar.zzdj();
    }
}
