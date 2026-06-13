package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.lt4;

/* JADX INFO: loaded from: classes2.dex */
public class TaskCompletionSource<TResult> {
    public final lt4<TResult> a = new lt4<>();

    public TaskCompletionSource() {
    }

    public TaskCompletionSource(@NonNull CancellationToken cancellationToken) {
        cancellationToken.onCanceledRequested(new OnTokenCanceledListener(this) { // from class: qr4
            public final Object a;

            {
                this.a = this;
            }

            @Override // com.google.android.gms.tasks.OnTokenCanceledListener
            public final void onCanceled() {
                ((TaskCompletionSource) this.a).a.c();
            }
        });
    }

    @NonNull
    public Task<TResult> getTask() {
        return this.a;
    }

    public void setException(@NonNull Exception exc) {
        this.a.a(exc);
    }

    public void setResult(@Nullable TResult tresult) {
        this.a.b(tresult);
    }

    public boolean trySetException(@NonNull Exception exc) {
        lt4<TResult> lt4Var = this.a;
        lt4Var.getClass();
        Preconditions.checkNotNull(exc, "Exception must not be null");
        synchronized (lt4Var.a) {
            if (lt4Var.c) {
                return false;
            }
            lt4Var.c = true;
            lt4Var.f = exc;
            lt4Var.b.b(lt4Var);
            return true;
        }
    }

    public boolean trySetResult(@Nullable TResult tresult) {
        return this.a.d(tresult);
    }
}
