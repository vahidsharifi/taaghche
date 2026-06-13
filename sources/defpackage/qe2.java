package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class qe2<A, B> implements Serializable {
    public final A a;
    public final B b;

    public qe2(A a, B b) {
        this.a = a;
        this.b = b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qe2)) {
            return false;
        }
        qe2 qe2Var = (qe2) obj;
        return kb.a(this.a, qe2Var.a) && kb.a(this.b, qe2Var.b);
    }

    public final int hashCode() {
        A a = this.a;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.b;
        return iHashCode + (b != null ? b.hashCode() : 0);
    }

    public final String toString() {
        return '(' + this.a + ", " + this.b + ')';
    }
}
