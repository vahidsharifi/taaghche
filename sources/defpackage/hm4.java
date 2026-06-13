package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: loaded from: classes2.dex */
public final class hm4 implements Runnable {
    public final /* synthetic */ zzp a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ zzjj c;

    public hm4(zzjj zzjjVar, zzp zzpVar, Bundle bundle) {
        this.c = zzjjVar;
        this.a = zzpVar;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjj zzjjVar = this.c;
        zzdz zzdzVar = zzjjVar.d;
        if (zzdzVar == null) {
            s6.e(zzjjVar.a, "Failed to send default event parameters to service");
            return;
        }
        try {
            Preconditions.checkNotNull(this.a);
            zzdzVar.zzr(this.b, this.a);
        } catch (RemoteException e) {
            this.c.a.zzay().zzd().zzb("Failed to send default event parameters to service", e);
        }
    }
}
