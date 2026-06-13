package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzfs;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzp;

/* JADX INFO: loaded from: classes2.dex */
public final class gm4 implements Runnable {
    public final /* synthetic */ zzp a;
    public final /* synthetic */ zzcf b;
    public final /* synthetic */ zzjj c;

    public gm4(zzjj zzjjVar, zzp zzpVar, zzcf zzcfVar) {
        this.c = zzjjVar;
        this.a = zzpVar;
        this.b = zzcfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfs zzfsVar;
        String strZzd = null;
        try {
            try {
                if (this.c.a.zzm().f().zzk()) {
                    zzjj zzjjVar = this.c;
                    zzdz zzdzVar = zzjjVar.d;
                    if (zzdzVar == null) {
                        zzjjVar.a.zzay().zzd().zza("Failed to get app instance id");
                        zzfsVar = this.c.a;
                    } else {
                        Preconditions.checkNotNull(this.a);
                        strZzd = zzdzVar.zzd(this.a);
                        if (strZzd != null) {
                            this.c.a.zzq().i(strZzd);
                            this.c.a.zzm().f.zzb(strZzd);
                        }
                        this.c.i();
                        zzfsVar = this.c.a;
                    }
                } else {
                    this.c.a.zzay().zzl().zza("Analytics storage consent denied; will not get app instance id");
                    this.c.a.zzq().i(null);
                    this.c.a.zzm().f.zzb(null);
                    zzfsVar = this.c.a;
                }
            } catch (RemoteException e) {
                this.c.a.zzay().zzd().zzb("Failed to get app instance id", e);
                zzfsVar = this.c.a;
            }
            zzfsVar.zzv().zzU(this.b, strZzd);
        } catch (Throwable th) {
            this.c.a.zzv().zzU(this.b, null);
            throw th;
        }
    }
}
