package defpackage;

import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzhv;

/* JADX INFO: loaded from: classes2.dex */
public final class vk4 implements Runnable {
    public final /* synthetic */ zzag a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ zzhv f;

    public vk4(zzhv zzhvVar, zzag zzagVar, long j, int i, long j2, boolean z) {
        this.f = zzhvVar;
        this.a = zzagVar;
        this.b = j;
        this.c = i;
        this.d = j2;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.j(this.a);
        this.f.f(this.b, false);
        zzhv.n(this.f, this.a, this.c, this.d, true, this.e);
    }
}
