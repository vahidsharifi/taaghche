package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class i42<T> implements lb3<T> {
    public final AtomicReference<a<T>> a;
    public final AtomicReference<a<T>> b;

    public static final class a<E> extends AtomicReference<a<E>> {
        public E a;

        public a() {
        }

        public a(E e) {
            this.a = e;
        }
    }

    public i42() {
        AtomicReference<a<T>> atomicReference = new AtomicReference<>();
        this.a = atomicReference;
        this.b = new AtomicReference<>();
        a<T> aVar = new a<>();
        a(aVar);
        atomicReference.getAndSet(aVar);
    }

    public final void a(a<T> aVar) {
        this.b.lazySet(aVar);
    }

    @Override // defpackage.mb3
    public final void clear() {
        while (d() != null && !isEmpty()) {
        }
    }

    @Override // defpackage.lb3, defpackage.mb3
    public final T d() {
        a<T> aVar;
        a<T> aVar2 = this.b.get();
        a<T> aVar3 = (a) aVar2.get();
        if (aVar3 != null) {
            T t = aVar3.a;
            aVar3.a = null;
            a(aVar3);
            return t;
        }
        if (aVar2 == this.a.get()) {
            return null;
        }
        do {
            aVar = (a) aVar2.get();
        } while (aVar == null);
        T t2 = aVar.a;
        aVar.a = null;
        a(aVar);
        return t2;
    }

    @Override // defpackage.mb3
    public final boolean isEmpty() {
        return this.b.get() == this.a.get();
    }

    @Override // defpackage.mb3
    public final boolean offer(T t) {
        if (t == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        a<T> aVar = new a<>(t);
        this.a.getAndSet(aVar).lazySet(aVar);
        return true;
    }
}
