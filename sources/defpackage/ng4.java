package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class ng4<TResult, TContinuationResult> implements OnSuccessListener<TContinuationResult>, OnFailureListener, OnCanceledListener, tr4 {
    public final Executor a;
    public final Continuation<TResult, Task<TContinuationResult>> b;
    public final lt4<TContinuationResult> c;

    public ng4(@NonNull Executor executor, @NonNull Continuation<TResult, Task<TContinuationResult>> continuation, @NonNull lt4<TContinuationResult> lt4Var) {
        this.a = executor;
        this.b = continuation;
        this.c = lt4Var;
    }

    @Override // defpackage.tr4
    public final void a(@NonNull Task<TResult> task) {
        this.a.execute(new dk4(this, task, 1));
    }

    @Override // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
        this.c.c();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(@NonNull Exception exc) {
        this.c.a(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.c.b(tcontinuationresult);
    }

    @Override // defpackage.tr4
    public final void zzc() {
        throw new UnsupportedOperationException();
    }
}
