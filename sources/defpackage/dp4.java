package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class dp4<TResult> implements tr4<TResult> {
    public final Executor a;
    public final Object b = new Object();
    public OnFailureListener c;

    public dp4(@NonNull Executor executor, @NonNull OnFailureListener onFailureListener) {
        this.a = executor;
        this.c = onFailureListener;
    }

    @Override // defpackage.tr4
    public final void a(@NonNull Task<TResult> task) {
        if (task.isSuccessful() || task.isCanceled()) {
            return;
        }
        synchronized (this.b) {
            if (this.c == null) {
                return;
            }
            this.a.execute(new mk4(this, task, 2));
        }
    }

    @Override // defpackage.tr4
    public final void zzc() {
        synchronized (this.b) {
            this.c = null;
        }
    }
}
