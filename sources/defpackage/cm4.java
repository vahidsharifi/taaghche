package defpackage;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class cm4 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ zzp b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ zzjj d;

    public cm4(zzjj zzjjVar, AtomicReference atomicReference, zzp zzpVar, boolean z) {
        this.d = zzjjVar;
        this.a = atomicReference;
        this.b = zzpVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        zzjj zzjjVar;
        zzdz zzdzVar;
        synchronized (this.a) {
            try {
                try {
                    zzjjVar = this.d;
                    zzdzVar = zzjjVar.d;
                } catch (RemoteException e) {
                    this.d.a.zzay().zzd().zzb("Failed to get all user properties; remote exception", e);
                    atomicReference = this.a;
                }
                if (zzdzVar == null) {
                    zzjjVar.a.zzay().zzd().zza("Failed to get all user properties; not connected to service");
                    return;
                }
                Preconditions.checkNotNull(this.b);
                this.a.set(zzdzVar.zze(this.b, this.c));
                this.d.i();
                atomicReference = this.a;
                atomicReference.notify();
            } finally {
                this.a.notify();
            }
        }
    }
}
