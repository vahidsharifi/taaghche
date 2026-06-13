package defpackage;

import com.google.android.gms.internal.clearcut.zzcg;
import com.google.android.gms.internal.clearcut.zzdo;

/* JADX INFO: loaded from: classes2.dex */
public final class oe4 implements cd4 {
    public final zzdo a;
    public final pe4 b;

    public oe4(zzdo zzdoVar, String str, Object[] objArr) {
        this.a = zzdoVar;
        this.b = new pe4(zzdoVar.getClass(), str, objArr);
    }

    @Override // defpackage.cd4
    public final int a() {
        return (this.b.d & 1) == 1 ? zzcg.zzg.zzkl : zzcg.zzg.zzkm;
    }

    @Override // defpackage.cd4
    public final boolean b() {
        return (this.b.d & 2) == 2;
    }

    @Override // defpackage.cd4
    public final zzdo c() {
        return this.a;
    }
}
