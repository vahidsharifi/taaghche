package androidx.work;

import defpackage.jk2;
import defpackage.tu;
import defpackage.xt1;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class ListenableFutureKt$await$2$1 implements Runnable {
    public final /* synthetic */ tu<R> $cancellableContinuation;
    public final /* synthetic */ xt1<R> $this_await;

    /* JADX WARN: Multi-variable type inference failed */
    public ListenableFutureKt$await$2$1(tu<? super R> tuVar, xt1<R> xt1Var) {
        this.$cancellableContinuation = tuVar;
        this.$this_await = xt1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.$cancellableContinuation.resumeWith(this.$this_await.get());
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                cause = th;
            }
            if (th instanceof CancellationException) {
                this.$cancellableContinuation.N(cause);
            } else {
                this.$cancellableContinuation.resumeWith(jk2.k(cause));
            }
        }
    }
}
