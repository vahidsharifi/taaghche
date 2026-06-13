package kotlinx.coroutines.flow.internal;

import defpackage.vz0;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class AbortFlowException extends CancellationException {
    public final transient vz0<?> a;

    public AbortFlowException(vz0<?> vz0Var) {
        super("Flow was aborted, no more elements needed");
        this.a = vz0Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
