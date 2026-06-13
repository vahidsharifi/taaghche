package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class fo3<T, R> implements y73<R> {
    public final y73<T> a;
    public final y31<T, R> b;

    public static final class a implements Iterator<R>, xn1 {
        public final Iterator<T> a;
        public final /* synthetic */ fo3<T, R> b;

        public a(fo3<T, R> fo3Var) {
            this.b = fo3Var;
            this.a = fo3Var.a.iterator();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.a.hasNext();
        }

        @Override // java.util.Iterator
        public final R next() {
            return (R) this.b.b.invoke(this.a.next());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public fo3(y73<? extends T> y73Var, y31<? super T, ? extends R> y31Var) {
        kb.f(y31Var, "transformer");
        this.a = y73Var;
        this.b = y31Var;
    }

    @Override // defpackage.y73
    public final Iterator<R> iterator() {
        return new a(this);
    }
}
