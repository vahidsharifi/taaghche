package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class z73<T> extends a83<T> implements Iterator<T>, x90<jq3>, xn1 {
    public int a;
    public T b;
    public Iterator<? extends T> c;
    public x90<? super jq3> d;

    /* JADX WARN: Incorrect return type in method signature: (TT;Lx90<-Ljq3;>;)Ljava/lang/Object; */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.a83
    public final void a(Object obj, x90 x90Var) {
        this.b = obj;
        this.a = 3;
        this.d = x90Var;
        kb.f(x90Var, "frame");
    }

    @Override // defpackage.a83
    public final Object c(Iterator<? extends T> it, x90<? super jq3> x90Var) {
        if (!it.hasNext()) {
            return jq3.a;
        }
        this.c = it;
        this.a = 2;
        this.d = x90Var;
        ya0 ya0Var = ya0.COROUTINE_SUSPENDED;
        kb.f(x90Var, "frame");
        return ya0Var;
    }

    public final Throwable e() {
        int i = this.a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        StringBuilder sbA = p12.a("Unexpected state of the iterator: ");
        sbA.append(this.a);
        return new IllegalStateException(sbA.toString());
    }

    @Override // defpackage.x90
    public final qa0 getContext() {
        return yp0.a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() throws Throwable {
        while (true) {
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw e();
                }
                Iterator<? extends T> it = this.c;
                kb.c(it);
                if (it.hasNext()) {
                    this.a = 2;
                    return true;
                }
                this.c = null;
            }
            this.a = 5;
            x90<? super jq3> x90Var = this.d;
            kb.c(x90Var);
            this.d = null;
            x90Var.resumeWith(jq3.a);
        }
    }

    @Override // java.util.Iterator
    public final T next() throws Throwable {
        int i = this.a;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i == 2) {
            this.a = 1;
            Iterator<? extends T> it = this.c;
            kb.c(it);
            return it.next();
        }
        if (i != 3) {
            throw e();
        }
        this.a = 0;
        T t = this.b;
        this.b = null;
        return t;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.x90
    public final void resumeWith(Object obj) throws Throwable {
        jk2.r(obj);
        this.a = 4;
    }
}
