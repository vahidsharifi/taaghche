package defpackage;

import android.os.RemoteException;
import com.google.android.gms.cloudmessaging.zzp;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzgk;
import com.google.android.gms.measurement.internal.zzhv;
import com.google.android.gms.measurement.internal.zzic;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzkn;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xo4 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ xo4(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ig4 ig4Var = (ig4) this.b;
                int i = ((ur4) this.c).a;
                synchronized (ig4Var) {
                    ur4<?> ur4Var = ig4Var.e.get(i);
                    if (ur4Var != null) {
                        ig4Var.e.remove(i);
                        ur4Var.b(new zzp(3, "Timed out waiting for response"));
                        ig4Var.c();
                    }
                    break;
                }
                return;
            case 1:
                ((zzgk) this.c).a.a();
                zzkn zzknVar = ((zzgk) this.c).a;
                com.google.android.gms.measurement.internal.zzp zzpVar = (com.google.android.gms.measurement.internal.zzp) this.b;
                zzknVar.zzaz().zzg();
                zzknVar.b();
                Preconditions.checkNotEmpty(zzpVar.zza);
                zzknVar.E(zzpVar);
                return;
            case 2:
                synchronized (((AtomicReference) this.b)) {
                    try {
                        ((AtomicReference) this.b).set(((zzhv) this.c).a.zzf().zzo(((zzhv) this.c).a.zzh().zzl(), zzdw.zzK));
                    } finally {
                        ((AtomicReference) this.b).notify();
                    }
                }
                return;
            default:
                Object obj = this.c;
                zzjj zzjjVar = (zzjj) obj;
                zzdz zzdzVar = zzjjVar.d;
                if (zzdzVar == null) {
                    s6.e(zzjjVar.a, "Failed to send current screen to service");
                    return;
                }
                try {
                    zzic zzicVar = (zzic) this.b;
                    if (zzicVar == null) {
                        zzdzVar.zzq(0L, null, null, ((zzjj) obj).a.zzau().getPackageName());
                    } else {
                        zzdzVar.zzq(zzicVar.zzc, zzicVar.zza, zzicVar.zzb, ((zzjj) obj).a.zzau().getPackageName());
                    }
                    ((zzjj) this.c).i();
                    return;
                } catch (RemoteException e) {
                    ((zzjj) this.c).a.zzay().zzd().zzb("Failed to send current screen to the service", e);
                    return;
                }
        }
    }

    public xo4(ig4 ig4Var, ur4 ur4Var) {
        this.a = 0;
        this.b = ig4Var;
        this.c = ur4Var;
    }
}
