package kotlinx.coroutines;

import defpackage.qa0;

/* JADX INFO: loaded from: classes3.dex */
final class DiagnosticCoroutineContextException extends RuntimeException {
    public final qa0 a;

    public DiagnosticCoroutineContextException(qa0 qa0Var) {
        this.a = qa0Var;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getLocalizedMessage() {
        return this.a.toString();
    }
}
