package defpackage;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzoh;
import com.google.android.gms.measurement.internal.zzaf;
import com.google.android.gms.measurement.internal.zzdv;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzjy;
import com.google.android.gms.measurement.internal.zzku;

/* JADX INFO: loaded from: classes2.dex */
public final class vn4 {

    @VisibleForTesting
    public long a;

    @VisibleForTesting
    public long b;
    public final un4 c;
    public final /* synthetic */ zzjy d;

    public vn4(zzjy zzjyVar) {
        this.d = zzjyVar;
        this.c = new un4(this, zzjyVar.a);
        long jElapsedRealtime = zzjyVar.a.zzav().elapsedRealtime();
        this.a = jElapsedRealtime;
        this.b = jElapsedRealtime;
    }

    @WorkerThread
    public final boolean a(boolean z, boolean z2, long j) {
        this.d.zzg();
        this.d.zza();
        zzoh.zzc();
        if (!this.d.a.zzf().zzs(null, zzdw.zzaj) || this.d.a.zzJ()) {
            this.d.a.zzm().n.zzb(this.d.a.zzav().currentTimeMillis());
        }
        long j2 = j - this.a;
        if (!z && j2 < 1000) {
            this.d.a.zzay().zzj().zzb("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
            return false;
        }
        if (!z2) {
            j2 = j - this.b;
            this.b = j;
        }
        this.d.a.zzay().zzj().zzb("Recording user engagement, ms", Long.valueOf(j2));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        zzku.zzJ(this.d.a.zzs().zzj(!this.d.a.zzf().zzu()), bundle, true);
        zzaf zzafVarZzf = this.d.a.zzf();
        zzdv<Boolean> zzdvVar = zzdw.zzT;
        if (!zzafVarZzf.zzs(null, zzdvVar) && z2) {
            bundle.putLong("_fr", 1L);
        }
        if (!this.d.a.zzf().zzs(null, zzdvVar) || !z2) {
            this.d.a.zzq().c(TtmlNode.TEXT_EMPHASIS_AUTO, "_e", bundle);
        }
        this.a = j;
        this.c.a();
        this.c.c(3600000L);
        return true;
    }
}
