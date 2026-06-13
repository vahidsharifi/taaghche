package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzkn;

/* JADX INFO: loaded from: classes2.dex */
public final class wf4 extends BroadcastReceiver {
    public final zzkn a;
    public boolean b;
    public boolean c;

    public wf4(zzkn zzknVar) {
        Preconditions.checkNotNull(zzknVar);
        this.a = zzknVar;
    }

    @WorkerThread
    public final void a() {
        this.a.b();
        this.a.zzaz().zzg();
        this.a.zzaz().zzg();
        if (this.b) {
            this.a.zzay().zzj().zza("Unregistering connectivity change receiver");
            this.b = false;
            this.c = false;
            try {
                this.a.zzau().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.a.zzay().zzd().zzb("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public final void onReceive(Context context, Intent intent) {
        this.a.b();
        String action = intent.getAction();
        this.a.zzay().zzj().zzb("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            this.a.zzay().zzk().zzb("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zZzc = this.a.zzl().zzc();
        if (this.c != zZzc) {
            this.c = zZzc;
            this.a.zzaz().zzp(new uf4(this, zZzc));
        }
    }
}
