package defpackage;

import com.google.android.gms.measurement.internal.zzab;
import com.google.android.gms.measurement.internal.zzgk;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: loaded from: classes2.dex */
public final class qh4 implements Runnable {
    public final /* synthetic */ zzab a;
    public final /* synthetic */ zzp b;
    public final /* synthetic */ zzgk c;

    public qh4(zzgk zzgkVar, zzab zzabVar, zzp zzpVar) {
        this.c = zzgkVar;
        this.a = zzabVar;
        this.b = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a.a();
        if (this.a.zzc.zza() == null) {
            this.c.a.i(this.a, this.b);
        } else {
            this.c.a.l(this.a, this.b);
        }
    }
}
