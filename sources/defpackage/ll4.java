package defpackage;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public final class ll4 implements Runnable {
    public final /* synthetic */ Task a;
    public final /* synthetic */ xm4 b;

    public ll4(xm4 xm4Var, Task task) {
        this.b = xm4Var;
        this.a = task;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            OnCompleteListener<TResult> onCompleteListener = this.b.c;
            if (onCompleteListener != 0) {
                onCompleteListener.onComplete((Task<TResult>) this.a);
            }
        }
    }
}
