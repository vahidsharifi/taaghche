package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xg3 {
    public final Object a;
    public final vg3 b;
    public volatile boolean c = true;

    public xg3(Object obj, vg3 vg3Var) {
        this.a = obj;
        this.b = vg3Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xg3)) {
            return false;
        }
        xg3 xg3Var = (xg3) obj;
        return this.a == xg3Var.a && this.b.equals(xg3Var.b);
    }

    public final int hashCode() {
        return this.b.f.hashCode() + this.a.hashCode();
    }
}
