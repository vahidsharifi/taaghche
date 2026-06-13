package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class fi3<T> implements bq1<T>, Serializable {
    public w31<? extends T> a;
    public volatile Object b;
    public final Object c;

    public fi3(w31 w31Var) {
        kb.f(w31Var, "initializer");
        this.a = w31Var;
        this.b = kx0.i;
        this.c = this;
    }

    private final Object writeReplace() {
        return new li1(getValue());
    }

    @Override // defpackage.bq1
    public final T getValue() {
        T tInvoke;
        T t = (T) this.b;
        kx0 kx0Var = kx0.i;
        if (t != kx0Var) {
            return t;
        }
        synchronized (this.c) {
            tInvoke = (T) this.b;
            if (tInvoke == kx0Var) {
                w31<? extends T> w31Var = this.a;
                kb.c(w31Var);
                tInvoke = w31Var.invoke();
                this.b = tInvoke;
                this.a = null;
            }
        }
        return tInvoke;
    }

    public final String toString() {
        return this.b != kx0.i ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
