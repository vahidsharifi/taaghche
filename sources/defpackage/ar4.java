package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class ar4<TResult> implements tr4<TResult> {
    public final Executor a;
    public final Object b = new Object();
    public OnSuccessListener<? super TResult> c;

    public ar4(@NonNull Executor executor, @NonNull OnSuccessListener<? super TResult> onSuccessListener) {
        this.a = executor;
        this.c = onSuccessListener;
    }

    @Override // defpackage.tr4
    public final void a(@NonNull Task<TResult> task) {
        if (task.isSuccessful()) {
            synchronized (this.b) {
                if (this.c == null) {
                    return;
                }
                this.a.execute(new fq4(this, task));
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
