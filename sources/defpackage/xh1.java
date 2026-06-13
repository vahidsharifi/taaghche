package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xh1<T> {
    public final int a;
    public final T b;

    public xh1(int i, T t) {
        this.a = i;
        this.b = t;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xh1)) {
            return false;
        }
        xh1 xh1Var = (xh1) obj;
        return this.a == xh1Var.a && kb.a(this.b, xh1Var.b);
    }

    public final int hashCode() {
        int i = this.a * 31;
        T t = this.b;
        return i + (t == null ? 0 : t.hashCode());
    }

    public final String toString() {
        StringBuilder sbA = p12.a("IndexedValue(index=");
        sbA.append(this.a);
        sbA.append(", value=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
