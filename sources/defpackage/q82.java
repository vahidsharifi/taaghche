package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class q82 extends sa {
    public final int a;
    public final boolean b;

    public q82() {
        this.a = 0;
        this.b = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q82)) {
            return false;
        }
        q82 q82Var = (q82) obj;
        return this.a == q82Var.a && this.b == q82Var.b;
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
        StringBuilder sbA = p12.a("NewAudioBookAddedToLibraryColdEvent(bookId=");
        sbA.append(this.a);
        sbA.append(", isNewBook=");
        return p0.b(sbA, this.b, ')');
    }

    public q82(int i, boolean z) {
        this.a = i;
        this.b = z;
    }
}
