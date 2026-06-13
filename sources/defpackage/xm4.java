package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class xm4<TResult> implements tr4<TResult> {
    public final Executor a;
    public final Object b = new Object();
    public OnCompleteListener<TResult> c;

    public xm4(@NonNull Executor executor, @NonNull OnCompleteListener<TResult> onCompleteListener) {
        this.a = executor;
        this.c = onCompleteListener;
    }

    @Override // defpackage.tr4
    public final void a(@NonNull Task<TResult> task) {
        synchronized (this.b) {
            if (this.c == null) {
                return;
            }
            this.a.execute(new ll4(this, task));
        }
    }

    @Override // defpackage.tr4
    public final void zzc() {
        synchronized (this.b) {
            this.c = null;
        }
    }
}
