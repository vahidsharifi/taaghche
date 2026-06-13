package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class in4 {
    public final Object a;
    public final int b;

    public in4(Object obj, int i) {
        this.a = obj;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof in4)) {
            return false;
        }
        in4 in4Var = (in4) obj;
        return this.a == in4Var.a && this.b == in4Var.b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.a) * 65535) + this.b;
    }
}
