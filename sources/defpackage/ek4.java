package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class ek4<TResult> implements tr4<TResult> {
    public final Executor a;
    public final Object b = new Object();
    public OnCanceledListener c;

    public ek4(@NonNull Executor executor, @NonNull OnCanceledListener onCanceledListener) {
        this.a = executor;
        this.c = onCanceledListener;
    }

    @Override // defpackage.tr4
    public final void a(@NonNull Task<TResult> task) {
        if (task.isCanceled()) {
            synchronized (this.b) {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new ji4(this));
            }
        }
    }

    @Override // defpackage.tr4
    public final void zzc() {
        synchronized (this.b) {
            this.c = null;
        }
    }
}
