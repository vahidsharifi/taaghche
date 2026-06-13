package defpackage;

import android.os.Bundle;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import defpackage.qn4;
import defpackage.sn4;
import defpackage.vn4;

/* JADX INFO: loaded from: classes2.dex */
public final class qn4 implements Runnable {
    public final long a;
    public final long b;
    public final /* synthetic */ sn4 c;

    public qn4(sn4 sn4Var, long j, long j2) {
        this.c = sn4Var;
        this.a = j;
        this.b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.b.a.zzaz().zzp(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzjs
            @Override // java.lang.Runnable
            public final void run() {
                qn4 qn4Var = this.zza;
                sn4 sn4Var = qn4Var.c;
                long j = qn4Var.a;
                long j2 = qn4Var.b;
                sn4Var.b.zzg();
                sn4Var.b.a.zzay().zzc().zza("Application going to the background");
                boolean z = true;
                sn4Var.b.a.zzm().p.zza(true);
                Bundle bundle = new Bundle();
                if (!sn4Var.b.a.zzf().zzu()) {
                    sn4Var.b.e.c.a();
                    if (sn4Var.b.a.zzf().zzs(null, zzdw.zzag)) {
                        vn4 vn4Var = sn4Var.b.e;
                        long j3 = vn4Var.b;
                        vn4Var.b = j2;
                        bundle.putLong("_et", j2 - j3);
                        zzku.zzJ(sn4Var.b.a.zzs().zzj(true), bundle, true);
                    } else {
                        z = false;
                    }
                    sn4Var.b.e.a(false, z, j2);
                }
                sn4Var.b.a.zzq().d(TtmlNode.TEXT_EMPHASIS_AUTO, "_ab", j, bundle);
            }
        });
    }
}
