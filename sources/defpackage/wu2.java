package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wu2 {
    public final String a;
    public final int b;
    public boolean c;

    public wu2(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wu2)) {
            return false;
        }
        wu2 wu2Var = (wu2) obj;
        return kb.a(this.a, wu2Var.a) && this.b == wu2Var.b && this.c == wu2Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.b) * 31;
        boolean z = this.c;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("RemindingDateItemModel(name=");
        sbA.append(this.a);
        sbA.append(", value=");
        sbA.append(this.b);
        sbA.append(", selected=");
        return p0.b(sbA, this.c, ')');
    }
}
