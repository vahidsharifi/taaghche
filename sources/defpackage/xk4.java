package defpackage;

import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzhv;

/* JADX INFO: loaded from: classes2.dex */
public final class xk4 implements Runnable {
    public final /* synthetic */ zzag a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ zzhv e;

    public xk4(zzhv zzhvVar, zzag zzagVar, int i, long j, boolean z) {
        this.e = zzhvVar;
        this.a = zzagVar;
        this.b = i;
        this.c = j;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.j(this.a);
        zzhv.n(this.e, this.a, this.b, this.c, false, this.d);
    }
}
