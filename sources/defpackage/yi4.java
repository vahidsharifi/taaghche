package defpackage;

import com.google.android.gms.measurement.internal.zzgk;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: loaded from: classes2.dex */
public final class yi4 implements Runnable {
    public final /* synthetic */ zzp a;
    public final /* synthetic */ zzgk b;

    public yi4(zzgk zzgkVar, zzp zzpVar) {
        this.b = zzgkVar;
        this.a = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.a();
        this.b.a.h(this.a);
    }
}
