package defpackage;

import com.google.android.gms.internal.auth.zzeq;
import com.google.android.gms.internal.auth.zzgq;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class kj4 extends ij4<zzgq, zzgq> {
    @Override // defpackage.ij4
    public final /* bridge */ /* synthetic */ zzgq a(Object obj) {
        return ((zzeq) obj).zzc;
    }

    @Override // defpackage.ij4
    public final zzgq b(zzgq zzgqVar, zzgq zzgqVar2) {
        zzgq zzgqVar3 = zzgqVar2;
        if (zzgqVar3.equals(zzgq.zza())) {
            return zzgqVar;
        }
        zzgq zzgqVar4 = zzgqVar;
        int i = zzgqVar4.a + zzgqVar3.a;
        int[] iArrCopyOf = Arrays.copyOf(zzgqVar4.b, i);
        System.arraycopy(zzgqVar3.b, 0, iArrCopyOf, zzgqVar4.a, zzgqVar3.a);
        Object[] objArrCopyOf = Arrays.copyOf(zzgqVar4.c, i);
        System.arraycopy(zzgqVar3.c, 0, objArrCopyOf, zzgqVar4.a, zzgqVar3.a);
        return new zzgq(i, iArrCopyOf, objArrCopyOf, true);
    }

    @Override // defpackage.ij4
    public final /* bridge */ /* synthetic */ zzgq c() {
        return zzgq.a();
    }

    @Override // defpackage.ij4
    public final /* bridge */ /* synthetic */ void d(zzgq zzgqVar, int i, long j) {
        zzgqVar.b(i << 3, Long.valueOf(j));
    }

    @Override // defpackage.ij4
    public final void e(Object obj) {
        ((zzeq) obj).zzc.zzd();
    }

    @Override // defpackage.ij4
    public final /* bridge */ /* synthetic */ void f(Object obj, zzgq zzgqVar) {
        ((zzeq) obj).zzc = zzgqVar;
    }
}
