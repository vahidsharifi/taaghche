package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class a03 extends AtomicReference<Runnable> implements sl0 {
    public a03(Runnable runnable) {
        super(runnable);
    }

    public final boolean a() {
        return get() == null;
    }

    @Override // defpackage.sl0
    public final void dispose() {
        Runnable andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        andSet.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        StringBuilder sbA = p12.a("RunnableDisposable(disposed=");
        sbA.append(a());
        sbA.append(", ");
        sbA.append(get());
        sbA.append(")");
        return sbA.toString();
    }
}
