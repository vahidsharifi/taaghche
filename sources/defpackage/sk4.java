package defpackage;

import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzhv;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class sk4 implements Runnable {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ zzhv b;

    public sk4(zzhv zzhvVar, AtomicReference atomicReference) {
        this.b = zzhvVar;
        this.a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a) {
            try {
                this.a.set(Double.valueOf(this.b.a.zzf().zza(this.b.a.zzh().zzl(), zzdw.zzN)));
            } finally {
                this.a.notify();
            }
        }
    }
}
