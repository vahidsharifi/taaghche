package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final class h13<T> implements bq1<T>, Serializable {
    public static final AtomicReferenceFieldUpdater<h13<?>, Object> c = AtomicReferenceFieldUpdater.newUpdater(h13.class, Object.class, "b");
    public volatile w31<? extends T> a;
    public volatile Object b = kx0.i;

    public h13(w31<? extends T> w31Var) {
        this.a = w31Var;
    }

    private final Object writeReplace() {
        return new li1(getValue());
    }

    @Override // defpackage.bq1
    public final T getValue() {
        boolean z;
        T t = (T) this.b;
        kx0 kx0Var = kx0.i;
        if (t != kx0Var) {
            return t;
        }
        w31<? extends T> w31Var = this.a;
        if (w31Var != null) {
            T tInvoke = w31Var.invoke();
            AtomicReferenceFieldUpdater<h13<?>, Object> atomicReferenceFieldUpdater = c;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, kx0Var, tInvoke)) {
                    z = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != kx0Var) {
                    z = false;
                    break;
                }
            }
            if (z) {
                this.a = null;
                return tInvoke;
            }
        }
        return (T) this.b;
    }

    public final String toString() {
        return this.b != kx0.i ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
