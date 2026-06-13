package defpackage;

import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public final class i94 implements Runnable {
    public final /* synthetic */ Task a;
    public final /* synthetic */ pb4 b;

    public i94(pb4 pb4Var, Task task) {
        this.b = pb4Var;
        this.a = task;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.isCanceled()) {
            this.b.c.c();
            return;
        }
        try {
            this.b.c.b((TContinuationResult) this.b.b.then((Task<TResult>) this.a));
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                this.b.c.a((Exception) e.getCause());
            } else {
                this.b.c.a(e);
            }
        } catch (Exception e2) {
            this.b.c.a(e2);
        }
    }
}
