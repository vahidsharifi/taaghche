package defpackage;

import android.app.job.JobParameters;
import android.os.RemoteException;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzdz;
import com.google.android.gms.measurement.internal.zzjj;
import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ym1 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public ym1(zzjj zzjjVar, zzp zzpVar) {
        this.a = 1;
        this.c = zzjjVar;
        this.b = zzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.b;
                JobParameters jobParameters = (JobParameters) this.c;
                int i = JobInfoSchedulerService.a;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                break;
            case 1:
                zzjj zzjjVar = (zzjj) this.c;
                zzdz zzdzVar = zzjjVar.d;
                if (zzdzVar == null) {
                    s6.e(zzjjVar.a, "Failed to send measurementEnabled to service");
                } else {
                    try {
                        Preconditions.checkNotNull((zzp) this.b);
                        zzdzVar.zzs((zzp) this.b);
                        ((zzjj) this.c).i();
                    } catch (RemoteException e) {
                        ((zzjj) this.c).a.zzay().zzd().zzb("Failed to send measurementEnabled to the service", e);
                    }
                }
                break;
            default:
                try {
                    ((lt4) this.b).b(((Callable) this.c).call());
                } catch (Exception e2) {
                    ((lt4) this.b).a(e2);
                    return;
                } catch (Throwable th) {
                    ((lt4) this.b).a(new RuntimeException(th));
                    return;
                }
                break;
        }
    }

    public /* synthetic */ ym1(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
