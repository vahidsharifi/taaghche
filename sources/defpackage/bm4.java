package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzkq;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: loaded from: classes2.dex */
public final class bm4 implements Runnable {
    public final /* synthetic */ zzp a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ zzkq c;
    public final /* synthetic */ zzjj d;

    public bm4(zzjj zzjjVar, zzp zzpVar, boolean z, zzkq zzkqVar) {
        this.d = zzjjVar;
        this.a = zzpVar;
        this.b = z;
        this.c = zzkqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjj zzjjVar = this.d;
        zzdz zzdzVar = zzjjVar.d;
        if (zzdzVar == null) {
            s6.e(zzjjVar.a, "Discarding data. Failed to set user property");
            return;
        }
        Preconditions.checkNotNull(this.a);
        this.d.c(zzdzVar, this.b ? null : this.c, this.a);
        this.d.i();
    }
}
