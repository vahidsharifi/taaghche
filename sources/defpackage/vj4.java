package defpackage;

import com.google.android.gms.measurement.internal.zzhv;

/* JADX INFO: loaded from: classes2.dex */
public final class vj4 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ zzhv b;

    public vj4(zzhv zzhvVar, long j) {
        this.b = zzhvVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.zzm().j.zzb(this.a);
        this.b.a.zzay().zzc().zzb("Session timeout duration set", Long.valueOf(this.a));
    }
}
