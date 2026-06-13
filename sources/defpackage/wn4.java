package defpackage;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzny;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzjy;

/* JADX INFO: loaded from: classes2.dex */
public final class wn4 {
    public final /* synthetic */ zzjy a;

    public wn4(zzjy zzjyVar) {
        this.a = zzjyVar;
    }

    @WorkerThread
    public final void a() {
        this.a.zzg();
        if (this.a.a.zzm().j(this.a.a.zzav().currentTimeMillis())) {
            this.a.a.zzm().k.zza(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                jt0.b(this.a.a, "Detected application was in foreground");
                c(this.a.a.zzav().currentTimeMillis(), false);
            }
        }
    }

    @WorkerThread
    public final void b(long j, boolean z) {
        this.a.zzg();
        this.a.c();
        if (this.a.a.zzm().j(j)) {
            this.a.a.zzm().k.zza(true);
        }
        this.a.a.zzm().n.zzb(j);
        if (this.a.a.zzm().k.zzb()) {
            c(j, z);
        }
    }

    @VisibleForTesting
    @WorkerThread
    public final void c(long j, boolean z) {
        this.a.zzg();
        if (this.a.a.zzJ()) {
            this.a.a.zzm().n.zzb(j);
            this.a.a.zzay().zzj().zzb("Session started, time", Long.valueOf(this.a.a.zzav().elapsedRealtime()));
            Long lValueOf = Long.valueOf(j / 1000);
            this.a.a.zzq().k(TtmlNode.TEXT_EMPHASIS_AUTO, "_sid", lValueOf, j);
            this.a.a.zzm().k.zza(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", lValueOf.longValue());
            if (this.a.a.zzf().zzs(null, zzdw.zzae) && z) {
                bundle.putLong("_aib", 1L);
            }
            this.a.a.zzq().d(TtmlNode.TEXT_EMPHASIS_AUTO, "_s", j, bundle);
            zzny.zzc();
            if (this.a.a.zzf().zzs(null, zzdw.zzai)) {
                String strZza = this.a.a.zzm().s.zza();
                if (TextUtils.isEmpty(strZza)) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", strZza);
                this.a.a.zzq().d(TtmlNode.TEXT_EMPHASIS_AUTO, "_ssr", j, bundle2);
            }
        }
    }
}
