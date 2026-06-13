package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class hq1<T> implements Iterator<T> {
    public final Iterable<? extends T> a;
    public Iterator<? extends T> b;

    public hq1(Iterable<? extends T> iterable) {
        this.a = iterable;
    }

    public final void a() {
        if (this.b != null) {
            return;
        }
        this.b = this.a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.b.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        a();
        return this.b.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        a();
        this.b.remove();
    }
}
