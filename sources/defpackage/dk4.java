package defpackage;

import com.google.android.gms.internal.measurement.zzcf;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskExecutors;

/* JADX INFO: loaded from: classes2.dex */
public final class dk4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dk4(Object obj, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((AppMeasurementDynamiteService) this.c).a.zzt().zzt((zzcf) this.b);
                break;
            default:
                try {
                    Task task = (Task) ((ng4) this.c).b.then((Task<TResult>) ((Task) this.b));
                    if (task != null) {
                        ps4 ps4Var = TaskExecutors.a;
                        task.addOnSuccessListener(ps4Var, (ng4) this.c);
                        task.addOnFailureListener(ps4Var, (ng4) this.c);
                        task.addOnCanceledListener(ps4Var, (ng4) this.c);
                    } else {
                        ((ng4) this.c).onFailure(new NullPointerException("Continuation returned null"));
                    }
                    break;
                } catch (RuntimeExecutionException e) {
                    if (e.getCause() instanceof Exception) {
                        ((ng4) this.c).c.a((Exception) e.getCause());
                        return;
                    } else {
                        ((ng4) this.c).c.a(e);
                        return;
                    }
                } catch (Exception e2) {
                    ((ng4) this.c).c.a(e2);
                    return;
                }
                break;
        }
    }
}
