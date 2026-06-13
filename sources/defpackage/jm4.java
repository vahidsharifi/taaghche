package defpackage;

import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzkb;

/* JADX INFO: loaded from: classes2.dex */
public final class jm4 extends v54 {
    public final /* synthetic */ int e;
    public final /* synthetic */ dj4 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jm4(dj4 dj4Var, hj4 hj4Var, int i) {
        super(hj4Var);
        this.e = i;
        this.f = dj4Var;
    }

    @Override // defpackage.v54
    public final void b() {
        switch (this.e) {
            case 0:
                zzjj zzjjVar = (zzjj) this.f;
                zzjjVar.zzg();
                if (zzjjVar.zzL()) {
                    zzjjVar.a.zzay().zzj().zza("Inactivity, disconnecting from the service");
                    zzjjVar.zzs();
                    break;
                }
                break;
            default:
                ((zzkb) this.f).zza();
                jt0.b(((zzkb) this.f).a, "Starting upload from DelayedRunnable");
                ((zzkb) this.f).b.o();
                break;
        }
    }
}
