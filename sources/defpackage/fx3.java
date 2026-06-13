package defpackage;

import com.google.android.gms.internal.measurement.zzr;
import com.google.android.gms.measurement.internal.zzeg;
import com.google.android.gms.measurement.internal.zzfj;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.ei3;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fx3 implements ei3.a, Continuation, zzr {
    public final Object a;

    public /* synthetic */ fx3(Object obj) {
        this.a = obj;
    }

    @Override // ei3.a
    public final Object execute() {
        gx3 gx3Var = (gx3) this.a;
        Iterator<mo3> it = gx3Var.b.t().iterator();
        while (it.hasNext()) {
            gx3Var.c.a(it.next(), 1);
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.a;
        if (!task.isSuccessful()) {
            if (task.getException() != null) {
                Exception exception = task.getException();
                if (exception != null) {
                    taskCompletionSource.setException(exception);
                }
            } else {
                taskCompletionSource.trySetResult(null);
            }
        }
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.gms.internal.measurement.zzr
    public final void zza(int i, String str, List list, boolean z, boolean z2) {
        int i2 = i - 1;
        zzeg zzegVarZzi = i2 != 0 ? i2 != 1 ? i2 != 3 ? i2 != 4 ? ((zzfj) this.a).a.zzay().zzi() : z ? ((zzfj) this.a).a.zzay().zzm() : !z2 ? ((zzfj) this.a).a.zzay().zzl() : ((zzfj) this.a).a.zzay().zzk() : ((zzfj) this.a).a.zzay().zzj() : z ? ((zzfj) this.a).a.zzay().zzh() : !z2 ? ((zzfj) this.a).a.zzay().zze() : ((zzfj) this.a).a.zzay().zzd() : ((zzfj) this.a).a.zzay().zzc();
        int size = list.size();
        if (size == 1) {
            zzegVarZzi.zzb(str, list.get(0));
            return;
        }
        if (size == 2) {
            zzegVarZzi.zzc(str, list.get(0), list.get(1));
        } else if (size != 3) {
            zzegVarZzi.zza(str);
        } else {
            zzegVarZzi.zzd(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
