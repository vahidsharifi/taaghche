package defpackage;

import com.google.android.gms.measurement.internal.zzic;
import com.google.android.gms.measurement.internal.zzij;

/* JADX INFO: loaded from: classes2.dex */
public final class sl4 implements Runnable {
    public final /* synthetic */ zzic a;
    public final /* synthetic */ zzic b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ zzij e;

    public sl4(zzij zzijVar, zzic zzicVar, zzic zzicVar2, long j, boolean z) {
        this.e = zzijVar;
        this.a = zzicVar;
        this.b = zzicVar2;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.d(this.a, this.b, this.c, this.d, null);
    }
}
