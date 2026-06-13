package defpackage;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.gms.measurement.internal.zzjy;

/* JADX INFO: loaded from: classes2.dex */
public final class on4 implements Runnable {
    public final /* synthetic */ long a;
    public final /* synthetic */ zzjy b;

    public on4(zzjy zzjyVar, long j) {
        this.b = zzjyVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjy zzjyVar = this.b;
        long j = this.a;
        zzjyVar.zzg();
        zzjyVar.c();
        zzjyVar.a.zzay().zzj().zzb("Activity paused, time", Long.valueOf(j));
        sn4 sn4Var = zzjyVar.f;
        qn4 qn4Var = new qn4(sn4Var, sn4Var.b.a.zzav().currentTimeMillis(), j);
        sn4Var.a = qn4Var;
        sn4Var.b.c.postDelayed(qn4Var, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        if (zzjyVar.a.zzf().zzu()) {
            zzjyVar.e.c.a();
        }
    }
}
