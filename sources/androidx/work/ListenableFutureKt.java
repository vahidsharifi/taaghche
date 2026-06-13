package androidx.work;

import androidx.annotation.RestrictTo;
import defpackage.je0;
import defpackage.uu;
import defpackage.x90;
import defpackage.xt1;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class ListenableFutureKt {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final <R> Object await(xt1<R> xt1Var, x90<? super R> x90Var) throws Throwable {
        if (!xt1Var.isDone()) {
            uu uuVar = new uu(je0.t(x90Var), 1);
            uuVar.u();
            xt1Var.addListener(new ListenableFutureKt$await$2$1(uuVar, xt1Var), DirectExecutor.INSTANCE);
            uuVar.i(new ListenableFutureKt$await$2$2(xt1Var));
            return uuVar.t();
        }
        try {
            return xt1Var.get();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            throw cause;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    private static final <R> Object await$$forInline(xt1<R> xt1Var, x90<? super R> x90Var) throws Throwable {
        if (!xt1Var.isDone()) {
            uu uuVar = new uu(je0.t(x90Var), 1);
            uuVar.u();
            xt1Var.addListener(new ListenableFutureKt$await$2$1(uuVar, xt1Var), DirectExecutor.INSTANCE);
            uuVar.i(new ListenableFutureKt$await$2$2(xt1Var));
            return uuVar.t();
        }
        try {
            return xt1Var.get();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            throw cause;
        }
    }
}
