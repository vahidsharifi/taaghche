package defpackage;

import com.google.android.gms.measurement.internal.zzhv;

/* JADX INFO: loaded from: classes2.dex */
public final class rj4 implements Runnable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ zzhv b;

    public rj4(zzhv zzhvVar, boolean z) {
        this.b = zzhvVar;
        this.a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zZzJ = this.b.a.zzJ();
        boolean zZzI = this.b.a.zzI();
        this.b.a.A = Boolean.valueOf(this.a);
        if (zZzI == this.a) {
            this.b.a.zzay().zzj().zzb("Default data collection state already set to", Boolean.valueOf(this.a));
        }
        if (this.b.a.zzJ() == zZzJ || this.b.a.zzJ() != this.b.a.zzI()) {
            this.b.a.zzay().zzl().zzc("Default data collection is different than actual status", Boolean.valueOf(this.a), Boolean.valueOf(zZzJ));
        }
        this.b.m();
    }
}
