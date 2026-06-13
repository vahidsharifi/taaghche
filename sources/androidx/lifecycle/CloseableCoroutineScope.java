package androidx.lifecycle;

import defpackage.kb;
import defpackage.l;
import defpackage.qa0;
import defpackage.xa0;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class CloseableCoroutineScope implements Closeable, xa0 {
    private final qa0 coroutineContext;

    public CloseableCoroutineScope(qa0 qa0Var) {
        kb.f(qa0Var, "context");
        this.coroutineContext = qa0Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        l.c(getCoroutineContext(), null);
    }

    @Override // defpackage.xa0
    public qa0 getCoroutineContext() {
        return this.coroutineContext;
    }
}
