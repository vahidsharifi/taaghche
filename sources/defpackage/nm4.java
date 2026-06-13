package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: loaded from: classes2.dex */
public final class nm4 implements Runnable {
    public final /* synthetic */ zzp a;
    public final /* synthetic */ zzjj b;

    public nm4(zzjj zzjjVar, zzp zzpVar) {
        this.b = zzjjVar;
        this.a = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjj zzjjVar = this.b;
        zzdz zzdzVar = zzjjVar.d;
        if (zzdzVar == null) {
            s6.e(zzjjVar.a, "Failed to send consent settings to service");
            return;
        }
        try {
            Preconditions.checkNotNull(this.a);
            zzdzVar.zzp(this.a);
            this.b.i();
        } catch (RemoteException e) {
            this.b.a.zzay().zzd().zzb("Failed to send consent settings to the service", e);
        }
    }
}
