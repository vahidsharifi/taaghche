package nene.downloadmanager.exceptions;

import defpackage.f72;

/* JADX INFO: loaded from: classes3.dex */
public class NeneRuntimeException extends RuntimeException {
    static {
        f72.b("NeneRuntimeException");
    }

    public NeneRuntimeException(String str) {
        super(str);
    }

    public NeneRuntimeException(String str, Throwable th) {
        super(str, th);
    }
}
