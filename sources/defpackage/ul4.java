package defpackage;

import com.google.android.gms.measurement.internal.zzij;

/* JADX INFO: loaded from: classes2.dex */
public final class ul4 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ zzij b;

    public ul4(zzij zzijVar, long j) {
        this.b = zzijVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.zzd().zzf(this.a);
        this.b.e = null;
    }
}
