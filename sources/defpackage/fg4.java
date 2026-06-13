package defpackage;

import com.google.android.gms.internal.clearcut.zzcg;
import com.google.android.gms.internal.clearcut.zzey;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class fg4 extends dg4<zzey, zzey> {
    @Override // defpackage.dg4
    public final /* synthetic */ void a(zzey zzeyVar, int i, long j) {
        zzeyVar.a(i << 3, Long.valueOf(j));
    }

    @Override // defpackage.dg4
    public final /* synthetic */ void b(zzey zzeyVar, nh4 nh4Var) {
        zzeyVar.zzb(nh4Var);
    }

    @Override // defpackage.dg4
    public final void c(Object obj) {
        ((zzcg) obj).zzjp.zzv();
    }

    @Override // defpackage.dg4
    public final void d(zzey zzeyVar, nh4 nh4Var) {
        zzey zzeyVar2 = zzeyVar;
        zzeyVar2.getClass();
        k84 k84Var = (k84) nh4Var;
        k84Var.getClass();
        if (zzcg.zzg.zzko != zzcg.zzg.zzkp) {
            for (int i = 0; i < zzeyVar2.a; i++) {
                k84Var.e(zzeyVar2.b[i] >>> 3, zzeyVar2.c[i]);
            }
            return;
        }
        int i2 = zzeyVar2.a;
        while (true) {
            i2--;
            if (i2 < 0) {
                return;
            } else {
                k84Var.e(zzeyVar2.b[i2] >>> 3, zzeyVar2.c[i2]);
            }
        }
    }

    @Override // defpackage.dg4
    public final zzey e() {
        return new zzey();
    }

    @Override // defpackage.dg4
    public final void f(Object obj, zzey zzeyVar) {
        ((zzcg) obj).zzjp = zzeyVar;
    }

    @Override // defpackage.dg4
    public final zzey g(zzey zzeyVar, zzey zzeyVar2) {
        zzey zzeyVar3 = zzeyVar;
        zzey zzeyVar4 = zzeyVar2;
        if (zzeyVar4.equals(zzey.zzea())) {
            return zzeyVar3;
        }
        int i = zzeyVar3.a + zzeyVar4.a;
        int[] iArrCopyOf = Arrays.copyOf(zzeyVar3.b, i);
        System.arraycopy(zzeyVar4.b, 0, iArrCopyOf, zzeyVar3.a, zzeyVar4.a);
        Object[] objArrCopyOf = Arrays.copyOf(zzeyVar3.c, i);
        System.arraycopy(zzeyVar4.c, 0, objArrCopyOf, zzeyVar3.a, zzeyVar4.a);
        return new zzey(i, iArrCopyOf, objArrCopyOf, true);
    }

    @Override // defpackage.dg4
    public final /* synthetic */ int h(zzey zzeyVar) {
        return zzeyVar.zzas();
    }

    @Override // defpackage.dg4
    public final /* synthetic */ zzey i(Object obj) {
        return ((zzcg) obj).zzjp;
    }

    @Override // defpackage.dg4
    public final /* synthetic */ int j(zzey zzeyVar) {
        return zzeyVar.zzec();
    }
}
