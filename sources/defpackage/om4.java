package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzat;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: loaded from: classes2.dex */
public final class om4 implements Runnable {
    public final /* synthetic */ zzp a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ zzat c;
    public final /* synthetic */ zzjj d;

    public om4(zzjj zzjjVar, zzp zzpVar, boolean z, zzat zzatVar) {
        this.d = zzjjVar;
        this.a = zzpVar;
        this.b = z;
        this.c = zzatVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjj zzjjVar = this.d;
        zzdz zzdzVar = zzjjVar.d;
        if (zzdzVar == null) {
            s6.e(zzjjVar.a, "Discarding data. Failed to send event to service");
            return;
        }
        Preconditions.checkNotNull(this.a);
        this.d.c(zzdzVar, this.b ? null : this.c, this.a);
        this.d.i();
    }
}
