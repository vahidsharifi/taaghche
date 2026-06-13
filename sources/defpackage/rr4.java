package defpackage;

import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnCanceledListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class rr4<TResult, TContinuationResult> implements OnSuccessListener<TContinuationResult>, OnFailureListener, OnCanceledListener, tr4 {
    public final Executor a;
    public final SuccessContinuation<TResult, TContinuationResult> b;
    public final lt4<TContinuationResult> c;

    public rr4(@NonNull Executor executor, @NonNull SuccessContinuation<TResult, TContinuationResult> successContinuation, @NonNull lt4<TContinuationResult> lt4Var) {
        this.a = executor;
        this.b = successContinuation;
        this.c = lt4Var;
    }

    @Override // defpackage.tr4
    public final void a(@NonNull Task<TResult> task) {
        this.a.execute(new zn4(this, task, 4));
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
