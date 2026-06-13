package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class ty0<T> implements y73<T> {
    public final y73<T> a;
    public final boolean b = false;
    public final y31<T, Boolean> c;

    public static final class a implements Iterator<T>, xn1 {
        public final Iterator<T> a;
        public int b = -1;
        public T c;
        public final /* synthetic */ ty0<T> d;

        public a(ty0<T> ty0Var) {
            this.d = ty0Var;
            this.a = ty0Var.a.iterator();
        }

        public final void a() {
            while (this.a.hasNext()) {
                T next = this.a.next();
                if (this.d.c.invoke(next).booleanValue() == this.d.b) {
                    this.c = next;
                    this.b = 1;
                    return;
                }
            }
            this.b = 0;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.b == -1) {
                a();
            }
            return this.b == 1;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.b == -1) {
                a();
            }
            if (this.b == 0) {
                throw new NoSuchElementException();
            }
            T t = this.c;
            this.c = null;
            this.b = -1;
            return t;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ty0(y73 y73Var, y31 y31Var) {
        this.a = y73Var;
        this.c = y31Var;
    }

    @Override // defpackage.y73
    public final Iterator<T> iterator() {
        return new a(this);
    }
}
