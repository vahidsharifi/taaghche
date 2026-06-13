package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class i80<T> implements y73<T> {
    public final AtomicReference<y73<T>> a;

    public i80(y73<? extends T> y73Var) {
        this.a = new AtomicReference<>(y73Var);
    }

    @Override // defpackage.y73
    public final Iterator<T> iterator() {
        y73<T> andSet = this.a.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
