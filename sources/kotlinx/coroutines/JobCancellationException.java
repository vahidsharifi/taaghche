package kotlinx.coroutines;

import defpackage.kb;
import defpackage.um1;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class JobCancellationException extends CancellationException {
    public final transient um1 a;

    public JobCancellationException(String str, Throwable th, um1 um1Var) {
        super(str);
        this.a = um1Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof JobCancellationException) {
                JobCancellationException jobCancellationException = (JobCancellationException) obj;
                if (!kb.a(jobCancellationException.getMessage(), getMessage()) || !kb.a(jobCancellationException.a, this.a) || !kb.a(jobCancellationException.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        kb.c(message);
        int iHashCode = (this.a.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        return iHashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return super.toString() + "; job=" + this.a;
    }
}
