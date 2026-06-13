package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class xq3<T> implements bq1<T>, Serializable {
    public w31<? extends T> a;
    public Object b = kx0.i;

    public xq3(w31<? extends T> w31Var) {
        this.a = w31Var;
    }

    private final Object writeReplace() {
        return new li1(getValue());
    }

    @Override // defpackage.bq1
    public final T getValue() {
        if (this.b == kx0.i) {
            w31<? extends T> w31Var = this.a;
            kb.c(w31Var);
            this.b = w31Var.invoke();
            this.a = null;
        }
        return (T) this.b;
    }

    public final String toString() {
        return this.b != kx0.i ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
