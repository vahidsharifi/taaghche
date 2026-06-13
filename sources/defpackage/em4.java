package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class em4 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ zzp b;
    public final /* synthetic */ zzjj c;

    public em4(zzjj zzjjVar, AtomicReference atomicReference, zzp zzpVar) {
        this.c = zzjjVar;
        this.a = atomicReference;
        this.b = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.a) {
            try {
                try {
                } catch (RemoteException e) {
                    this.c.a.zzay().zzd().zzb("Failed to get app instance id", e);
                    atomicReference = this.a;
                }
                if (!this.c.a.zzm().f().zzk()) {
                    this.c.a.zzay().zzl().zza("Analytics storage consent denied; will not get app instance id");
                    this.c.a.zzq().i(null);
                    this.c.a.zzm().f.zzb(null);
                    this.a.set(null);
                    return;
                }
                zzjj zzjjVar = this.c;
                zzdz zzdzVar = zzjjVar.d;
                if (zzdzVar == null) {
                    zzjjVar.a.zzay().zzd().zza("Failed to get app instance id");
                    return;
                }
                Preconditions.checkNotNull(this.b);
                this.a.set(zzdzVar.zzd(this.b));
                String str = (String) this.a.get();
                if (str != null) {
                    this.c.a.zzq().i(str);
                    this.c.a.zzm().f.zzb(str);
                }
                this.c.i();
                atomicReference = this.a;
                atomicReference.notify();
            } finally {
                this.a.notify();
            }
        }
    }
}
