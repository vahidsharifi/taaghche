package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.zzag;
import com.google.android.gms.measurement.internal.zzdw;
import com.google.android.gms.measurement.internal.zzgk;
import com.google.android.gms.measurement.internal.zzhv;
import com.google.android.gms.measurement.internal.zzkn;
import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class oi4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oi4(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((zzgk) this.c).a.a();
                zzkn zzknVar = ((zzgk) this.c).a;
                zzp zzpVar = (zzp) this.b;
                zzknVar.zzaz().zzg();
                zzknVar.b();
                Preconditions.checkNotEmpty(zzpVar.zza);
                zzag zzagVarZzb = zzag.zzb(zzpVar.zzv);
                zzag zzagVarF = zzknVar.F(zzpVar.zza);
                zzknVar.zzay().zzj().zzc("Setting consent, package, consent", zzpVar.zza, zzagVarZzb);
                zzknVar.m(zzpVar.zza, zzagVarZzb);
                if (zzagVarZzb.zzm(zzagVarF)) {
                    zzknVar.k(zzpVar);
                    return;
                }
                return;
            case 1:
                synchronized (((AtomicReference) this.b)) {
                    try {
                        ((AtomicReference) this.b).set(Long.valueOf(((zzhv) this.c).a.zzf().zzi(((zzhv) this.c).a.zzh().zzl(), zzdw.zzL)));
                    } finally {
                        ((AtomicReference) this.b).notify();
                    }
                }
                return;
            default:
                ((AppMeasurementDynamiteService) this.c).a.zzq().zzS((cq4) this.b);
                return;
        }
    }
}
