package defpackage;

import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.analytics.zzh;
import com.google.android.gms.analytics.zzr;
import com.google.android.gms.analytics.zzs;
import com.google.android.gms.analytics.zzt;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzhv;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzp;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ep4 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ ep4(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List<com.google.android.gms.analytics.zzs>, java.util.concurrent.CopyOnWriteArrayList] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                zzh zzhVar = (zzh) this.b;
                zzhVar.a.a(zzhVar);
                Iterator it = ((zzr) this.c).b.iterator();
                while (it.hasNext()) {
                    ((zzs) it.next()).zza();
                }
                zzh zzhVar2 = (zzh) this.b;
                Preconditions.checkNotMainThread("deliver should be called from worker thread");
                Preconditions.checkArgument(zzhVar2.zzm(), "Measurement must be submitted");
                List<zzt> listZzf = zzhVar2.zzf();
                if (listZzf.isEmpty()) {
                    return;
                }
                HashSet hashSet = new HashSet();
                for (zzt zztVar : listZzf) {
                    Uri uriZzb = zztVar.zzb();
                    if (!hashSet.contains(uriZzb)) {
                        hashSet.add(uriZzb);
                        zztVar.zze(zzhVar2);
                    }
                }
                return;
            case 1:
                synchronized (((AtomicReference) this.b)) {
                    try {
                        ((AtomicReference) this.b).set(Boolean.valueOf(((zzhv) this.c).a.zzf().zzs(((zzhv) this.c).a.zzh().zzl(), zzdw.zzJ)));
                    } finally {
                        ((AtomicReference) this.b).notify();
                    }
                }
                return;
            case 2:
                zzjj zzjjVar = (zzjj) this.c;
                zzdz zzdzVar = zzjjVar.d;
                if (zzdzVar == null) {
                    s6.e(zzjjVar.a, "Failed to reset data on the service: not connected to service");
                    return;
                }
                try {
                    Preconditions.checkNotNull((zzp) this.b);
                    zzdzVar.zzm((zzp) this.b);
                    break;
                } catch (RemoteException e) {
                    ((zzjj) this.c).a.zzay().zzd().zzb("Failed to reset data on the service: remote exception", e);
                }
                ((zzjj) this.c).i();
                return;
            default:
                ((tu) this.c).h((ta0) this.b);
                return;
        }
    }

    public ep4(ta0 ta0Var, tu tuVar) {
        this.a = 3;
        this.b = ta0Var;
        this.c = tuVar;
    }
}
