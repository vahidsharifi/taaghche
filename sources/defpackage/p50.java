package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p50 {
    public final int a;
    public final int b;
    public final int c;
    public boolean d;

    public p50(int i, int i2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p50)) {
            return false;
        }
        p50 p50Var = (p50) obj;
        return this.a == p50Var.a && this.b == p50Var.b && this.c == p50Var.c && this.d == p50Var.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public final int hashCode() {
        int i = ((((this.a * 31) + this.b) * 31) + this.c) * 31;
        boolean z = this.d;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return i + r1;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("ColorsModel(id=");
        sbA.append(this.a);
        sbA.append(", color=");
        sbA.append(this.b);
        sbA.append(", checkIconColor=");
        sbA.append(this.c);
        sbA.append(", isSelected=");
        return p0.b(sbA, this.d, ')');
    }
}
