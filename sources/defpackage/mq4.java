package defpackage;

import com.google.android.gms.internal.measurement.zzjz;
import com.google.android.gms.internal.measurement.zzmj;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class mq4 extends lq4<zzmj, zzmj> {
    @Override // defpackage.lq4
    public final /* bridge */ /* synthetic */ int a(zzmj zzmjVar) {
        return zzmjVar.zza();
    }

    @Override // defpackage.lq4
    public final /* bridge */ /* synthetic */ int b(zzmj zzmjVar) {
        return zzmjVar.zzb();
    }

    @Override // defpackage.lq4
    public final /* bridge */ /* synthetic */ zzmj c(Object obj) {
        return ((zzjz) obj).zzc;
    }

    @Override // defpackage.lq4
    public final zzmj d(zzmj zzmjVar, zzmj zzmjVar2) {
        zzmj zzmjVar3 = zzmjVar2;
        if (zzmjVar3.equals(zzmj.zzc())) {
            return zzmjVar;
        }
        zzmj zzmjVar4 = zzmjVar;
        int i = zzmjVar4.a + zzmjVar3.a;
        int[] iArrCopyOf = Arrays.copyOf(zzmjVar4.b, i);
        System.arraycopy(zzmjVar3.b, 0, iArrCopyOf, zzmjVar4.a, zzmjVar3.a);
        Object[] objArrCopyOf = Arrays.copyOf(zzmjVar4.c, i);
        System.arraycopy(zzmjVar3.c, 0, objArrCopyOf, zzmjVar4.a, zzmjVar3.a);
        return new zzmj(i, iArrCopyOf, objArrCopyOf, true);
    }

    @Override // defpackage.lq4
    public final /* bridge */ /* synthetic */ zzmj e() {
        return zzmj.a();
    }

    @Override // defpackage.lq4
    public final /* bridge */ /* synthetic */ void f(zzmj zzmjVar, int i, long j) {
        zzmjVar.b(i << 3, Long.valueOf(j));
    }

    @Override // defpackage.lq4
    public final void g(Object obj) {
        ((zzjz) obj).zzc.zzf();
    }

    @Override // defpackage.lq4
    public final /* bridge */ /* synthetic */ void h(Object obj, zzmj zzmjVar) {
        ((zzjz) obj).zzc = zzmjVar;
    }

    @Override // defpackage.lq4
    public final /* bridge */ /* synthetic */ void i(zzmj zzmjVar, gn4 gn4Var) {
        zzmjVar.zzi(gn4Var);
    }
}
