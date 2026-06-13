package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class pb4<TResult, TContinuationResult> implements tr4<TResult> {
    public final Executor a;
    public final Continuation<TResult, TContinuationResult> b;
    public final lt4<TContinuationResult> c;

    public pb4(@NonNull Executor executor, @NonNull Continuation<TResult, TContinuationResult> continuation, @NonNull lt4<TContinuationResult> lt4Var) {
        this.a = executor;
        this.b = continuation;
        this.c = lt4Var;
    }

    @Override // defpackage.tr4
    public final void a(@NonNull Task<TResult> task) {
        this.a.execute(new i94(this, task));
    }

    @Override // defpackage.tr4
    public final void zzc() {
        throw new UnsupportedOperationException();
    }
}
