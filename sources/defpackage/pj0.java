package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class pj0 extends sa {
    public int a;
    public boolean b = true;

    public pj0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pj0)) {
            return false;
        }
        pj0 pj0Var = (pj0) obj;
        return this.a == pj0Var.a && this.b == pj0Var.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int i = this.a * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return i + r1;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("DeskBookChangeFromLibraryColdEvent(bookId=");
        sbA.append(this.a);
        sbA.append(", isAdded=");
        return p0.b(sbA, this.b, ')');
    }
}
