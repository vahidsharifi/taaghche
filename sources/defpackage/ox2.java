package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ox2<T> {
    public final nx2 a;
    public final T b;

    /* JADX WARN: Multi-variable type inference failed */
    public ox2(nx2 nx2Var, Object obj) {
        this.a = nx2Var;
        this.b = obj;
    }

    public static <T> ox2<T> a(qx2 qx2Var, nx2 nx2Var) {
        if (nx2Var.g()) {
            throw new IllegalArgumentException("rawResponse should not be successful response");
        }
        return new ox2<>(nx2Var, null);
    }

    public static <T> ox2<T> c(T t, nx2 nx2Var) {
        if (nx2Var.g()) {
            return new ox2<>(nx2Var, t);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    public final boolean b() {
        return this.a.g();
    }

    public final String toString() {
        return this.a.toString();
    }
}
