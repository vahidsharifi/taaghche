package defpackage;

import com.google.android.gms.measurement.internal.zzgk;
import com.google.android.gms.measurement.internal.zzkq;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: loaded from: classes2.dex */
public final class vi4 implements Runnable {
    public final /* synthetic */ zzkq a;
    public final /* synthetic */ zzp b;
    public final /* synthetic */ zzgk c;

    public vi4(zzgk zzgkVar, zzkq zzkqVar, zzp zzpVar) {
        this.c = zzgkVar;
        this.a = zzkqVar;
        this.b = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a.a();
        if (this.a.zza() == null) {
            this.c.a.j(this.a, this.b);
        } else {
            this.c.a.n(this.a, this.b);
        }
    }
}
