package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ps2 {
    private final int bookId;
    private final boolean isInterested;

    public ps2(int i, boolean z) {
        this.bookId = i;
        this.isInterested = z;
    }

    public static /* synthetic */ ps2 copy$default(ps2 ps2Var, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = ps2Var.bookId;
        }
        if ((i2 & 2) != 0) {
            z = ps2Var.isInterested;
        }
        return ps2Var.copy(i, z);
    }

    public final int component1() {
        return this.bookId;
    }

    public final boolean component2() {
        return this.isInterested;
    }

    public final ps2 copy(int i, boolean z) {
        return new ps2(i, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ps2)) {
            return false;
        }
        ps2 ps2Var = (ps2) obj;
        return this.bookId == ps2Var.bookId && this.isInterested == ps2Var.isInterested;
    }

    public final int getBookId() {
        return this.bookId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int i = this.bookId * 31;
        boolean z = this.isInterested;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return i + r1;
    }

    public final boolean isInterested() {
        return this.isInterested;
    }

    public String toString() {
        StringBuilder sbA = p12.a("RecommenderFeedbackBody(bookId=");
        sbA.append(this.bookId);
        sbA.append(", isInterested=");
        return p0.b(sbA, this.isInterested, ')');
    }
}
