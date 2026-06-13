package defpackage;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public final class fq4 implements Runnable {
    public final /* synthetic */ Task a;
    public final /* synthetic */ ar4 b;

    public fq4(ar4 ar4Var, Task task) {
        this.b = ar4Var;
        this.a = task;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            OnSuccessListener<? super TResult> onSuccessListener = this.b.c;
            if (onSuccessListener != 0) {
                onSuccessListener.onSuccess((Object) this.a.getResult());
            }
        }
    }
}
