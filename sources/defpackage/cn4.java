package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzji;
import com.google.android.gms.measurement.internal.zzjj;

/* JADX INFO: loaded from: classes2.dex */
public final class cn4 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public cn4(zzji zzjiVar, zzdz zzdzVar) {
        this.a = 0;
        this.c = zzjiVar;
        this.b = zzdzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                synchronized (((zzji) this.c)) {
                    ((zzji) this.c).a = false;
                    if (!((zzji) this.c).c.zzL()) {
                        ((zzji) this.c).c.a.zzay().zzj().zza("Connected to service");
                        zzjj zzjjVar = ((zzji) this.c).c;
                        zzdz zzdzVar = (zzdz) this.b;
                        zzjjVar.zzg();
                        Preconditions.checkNotNull(zzdzVar);
                        zzjjVar.d = zzdzVar;
                        zzjjVar.i();
                        zzjjVar.h();
                    }
                    break;
                }
                return;
            default:
                yf2 yf2VarB = ((p03) this.b).b();
                if (yf2VarB == null) {
                    throw new IllegalStateException("No pending post available");
                }
                ((lt0) this.c).c(yf2VarB);
                return;
        }
    }

    public cn4(lt0 lt0Var) {
        this.a = 1;
        this.c = lt0Var;
        this.b = new p03();
    }
}
