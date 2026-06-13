package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wj0 extends sa {
    public final boolean a;
    public final int b;

    public wj0(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wj0)) {
            return false;
        }
        wj0 wj0Var = (wj0) obj;
        return this.a == wj0Var.a && this.b == wj0Var.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public final int hashCode() {
        boolean z = this.a;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("DeskBookServerResponseColdEvent(successful=");
        sbA.append(this.a);
        sbA.append(", itemSize=");
        return ui1.a(sbA, this.b, ')');
    }
}
