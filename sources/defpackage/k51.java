package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class k51<T> implements y73<T> {
    public final w31<T> a;
    public final y31<T, T> b;

    public static final class a implements Iterator<T>, xn1 {
        public T a;
        public int b = -2;
        public final /* synthetic */ k51<T> c;

        public a(k51<T> k51Var) {
            this.c = k51Var;
        }

        public final void a() {
            T tInvoke;
            if (this.b == -2) {
                tInvoke = this.c.a.invoke();
            } else {
                y31<T, T> y31Var = this.c.b;
                T t = this.a;
                kb.c(t);
                tInvoke = y31Var.invoke(t);
            }
            this.a = tInvoke;
            this.b = tInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b < 0) {
                a();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.b < 0) {
                a();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            T t = this.a;
            kb.d(t, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.b = -1;
            return t;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k51(w31<? extends T> w31Var, y31<? super T, ? extends T> y31Var) {
        kb.f(y31Var, "getNextValue");
        this.a = w31Var;
        this.b = y31Var;
    }

    @Override // defpackage.y73
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
