package defpackage;

import com.google.android.gms.measurement.internal.zzjy;

/* JADX INFO: loaded from: classes2.dex */
public final class mn4 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ zzjy b;

    public mn4(zzjy zzjyVar, long j) {
        this.b = zzjyVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjy zzjyVar = this.b;
        long j = this.a;
        zzjyVar.zzg();
        zzjyVar.c();
        zzjyVar.a.zzay().zzj().zzb("Activity resumed, time", Long.valueOf(j));
        if (zzjyVar.a.zzf().zzu() || zzjyVar.a.zzm().p.zzb()) {
            vn4 vn4Var = zzjyVar.e;
            vn4Var.d.zzg();
            vn4Var.c.a();
            vn4Var.a = j;
            vn4Var.b = j;
        }
        sn4 sn4Var = zzjyVar.f;
        sn4Var.b.zzg();
        qn4 qn4Var = sn4Var.a;
        if (qn4Var != null) {
            sn4Var.b.c.removeCallbacks(qn4Var);
        }
        sn4Var.b.a.zzm().p.zza(false);
        wn4 wn4Var = zzjyVar.d;
        wn4Var.a.zzg();
        if (wn4Var.a.a.zzJ()) {
            wn4Var.b(wn4Var.a.a.zzav().currentTimeMillis(), false);
        }
    }
}
