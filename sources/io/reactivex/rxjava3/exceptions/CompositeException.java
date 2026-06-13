package io.reactivex.rxjava3.exceptions;

import defpackage.l2;
import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class CompositeException extends RuntimeException {

    public static final class ExceptionOverview extends RuntimeException {
        @Override // java.lang.Throwable
        public final synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        System.getProperty("line.separator");
        throw null;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return null;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace() {
        printStackTrace(System.err);
        throw null;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintStream printStream) {
        toString();
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            l2.c(stackTraceElement);
        }
        throw null;
    }

    @Override // java.lang.Throwable
    public final void printStackTrace(PrintWriter printWriter) {
        toString();
        for (StackTraceElement stackTraceElement : getStackTrace()) {
            l2.c(stackTraceElement);
        }
        throw null;
    }
}
