package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class c61 extends sa {
    public final boolean a;
    public final String b;
    public final b60 c;

    public c61(boolean z, String str, b60 b60Var) {
        this.a = z;
        this.b = str;
        this.c = b60Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c61)) {
            return false;
        }
        c61 c61Var = (c61) obj;
        return this.a == c61Var.a && kb.a(this.b, c61Var.b) && kb.a(this.c, c61Var.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        b60 b60Var = this.c;
        return iHashCode + (b60Var != null ? b60Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("GetReviewColdEvent(successful=");
        sbA.append(this.a);
        sbA.append(", message=");
        sbA.append(this.b);
        sbA.append(", commentWrapper=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }
}
