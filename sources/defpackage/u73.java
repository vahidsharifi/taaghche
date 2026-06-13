package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class u73 extends sa {
    public boolean a;
    public String b;
    public b60 c;

    public u73(boolean z, String str, b60 b60Var) {
        kb.f(str, "message");
        this.a = z;
        this.b = str;
        this.c = b60Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u73)) {
            return false;
        }
        u73 u73Var = (u73) obj;
        return this.a == u73Var.a && kb.a(this.b, u73Var.b) && kb.a(this.c, u73Var.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iA = i0.a(this.b, r0 * 31, 31);
        b60 b60Var = this.c;
        return iA + (b60Var == null ? 0 : b60Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbA = p12.a("SendReviewColdEvent(successful=");
        sbA.append(this.a);
        sbA.append(", message=");
        sbA.append(this.b);
        sbA.append(", commentWrapper=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }
}
