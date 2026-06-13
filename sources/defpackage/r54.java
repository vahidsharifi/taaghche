package defpackage;

import android.app.job.JobParameters;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzaa;
import com.google.android.gms.measurement.internal.zzfa;
import com.google.android.gms.measurement.internal.zzhv;
import com.google.android.gms.measurement.internal.zzjk;
import com.google.android.gms.measurement.internal.zzkb;
import com.google.android.gms.measurement.internal.zzkn;
import com.yandex.metrica.ConfigurationJobService;

/* JADX INFO: loaded from: classes2.dex */
public final class r54 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r54(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((hj4) this.b).zzaw();
                if (!zzaa.zza()) {
                    boolean z = ((v54) this.c).c != 0;
                    ((v54) this.c).c = 0L;
                    if (z) {
                        ((v54) this.c).b();
                    }
                } else {
                    ((hj4) this.b).zzaz().zzp(this);
                }
                break;
            case 1:
                ((zzhv) this.c).l((Boolean) this.b, true);
                break;
            case 2:
                zzkn zzknVar = (zzkn) this.c;
                zzknVar.zzaz().zzg();
                zzknVar.k = new zzfa(zzknVar);
                k54 k54Var = new k54(zzknVar);
                k54Var.zzZ();
                zzknVar.c = k54Var;
                zzknVar.zzg().c = (r44) Preconditions.checkNotNull(zzknVar.a);
                zzjk zzjkVar = new zzjk(zzknVar);
                zzjkVar.zzZ();
                zzknVar.i = zzjkVar;
                bu4 bu4Var = new bu4(zzknVar);
                bu4Var.zzZ();
                zzknVar.f = bu4Var;
                nl4 nl4Var = new nl4(zzknVar);
                nl4Var.zzZ();
                zzknVar.h = nl4Var;
                zzkb zzkbVar = new zzkb(zzknVar);
                zzkbVar.zzZ();
                zzknVar.e = zzkbVar;
                zzknVar.d = new wf4(zzknVar);
                if (zzknVar.q != zzknVar.r) {
                    zzknVar.zzay().zzd().zzc("Not all upload components initialized", Integer.valueOf(zzknVar.q), Integer.valueOf(zzknVar.r));
                }
                zzknVar.m = true;
                zzkn zzknVar2 = (zzkn) this.c;
                zzknVar2.zzaz().zzg();
                k54 k54Var2 = zzknVar2.c;
                zzkn.D(k54Var2);
                k54Var2.I();
                if (zzknVar2.i.zzc.zza() == 0) {
                    zzknVar2.i.zzc.zzb(zzknVar2.zzav().currentTimeMillis());
                }
                zzknVar2.y();
                break;
            default:
                ConfigurationJobService.a((ConfigurationJobService) this.c, (JobParameters) this.b);
                break;
        }
    }
}
