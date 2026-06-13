package defpackage;

import java.io.Closeable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class hf3<T> implements Closeable {
    public final Iterator<? extends T> a;

    public hf3(Iterable<? extends T> iterable) {
        this.a = new hq1(iterable);
    }

    public static <T> hf3<T> b(Iterable<? extends T> iterable) {
        iterable.getClass();
        return new hf3<>(iterable);
    }

    public final void a(s80<? super T> s80Var) {
        while (this.a.hasNext()) {
            ((j80) s80Var).a(this.a.next());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
