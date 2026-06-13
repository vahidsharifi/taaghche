package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zk<T> extends AtomicInteger implements cn2<T> {
    @Override // defpackage.mb3
    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
