package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class t82 extends sa {
    public final int a;
    public final int b;
    public final boolean c;

    public t82(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t82)) {
            return false;
        }
        t82 t82Var = (t82) obj;
        return this.a == t82Var.a && this.b == t82Var.b && this.c == t82Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        boolean z = this.c;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return i + r1;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("NewDownloadItemAddedTolLibraryColdEvent(bookId=");
        sbA.append(this.a);
        sbA.append(", fileType=");
        sbA.append(this.b);
        sbA.append(", isNewBook=");
        return p0.b(sbA, this.c, ')');
    }
}
