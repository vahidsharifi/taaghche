package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class tl1 {
    private final jm book;
    private final long creationTime;
    private final String finishDate;
    private final long finishTime;
    private final boolean isPinned;
    private final boolean isRead;
    private final long lastActivityTime;
    private final long lastReadingTime;
    private final int status;

    public tl1(jm jmVar, int i, boolean z, long j, long j2, long j3, String str, boolean z2, long j4) {
        kb.f(jmVar, "book");
        kb.f(str, "finishDate");
        this.book = jmVar;
        this.status = i;
        this.isRead = z;
        this.creationTime = j;
        this.lastActivityTime = j2;
        this.finishTime = j3;
        this.finishDate = str;
        this.isPinned = z2;
        this.lastReadingTime = j4;
    }

    public final jm component1() {
        return this.book;
    }

    public final int component2() {
        return this.status;
    }

    public final boolean component3() {
        return this.isRead;
    }

    public final long component4() {
        return this.creationTime;
    }

    public final long component5() {
        return this.lastActivityTime;
    }

    public final long component6() {
        return this.finishTime;
    }

    public final String component7() {
        return this.finishDate;
    }

    public final boolean component8() {
        return this.isPinned;
    }

    public final long component9() {
        return this.lastReadingTime;
    }

    public final tl1 copy(jm jmVar, int i, boolean z, long j, long j2, long j3, String str, boolean z2, long j4) {
        kb.f(jmVar, "book");
        kb.f(str, "finishDate");
        return new tl1(jmVar, i, z, j, j2, j3, str, z2, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tl1)) {
            return false;
        }
        tl1 tl1Var = (tl1) obj;
        return kb.a(this.book, tl1Var.book) && this.status == tl1Var.status && this.isRead == tl1Var.isRead && this.creationTime == tl1Var.creationTime && this.lastActivityTime == tl1Var.lastActivityTime && this.finishTime == tl1Var.finishTime && kb.a(this.finishDate, tl1Var.finishDate) && this.isPinned == tl1Var.isPinned && this.lastReadingTime == tl1Var.lastReadingTime;
    }

    public final jm getBook() {
        return this.book;
    }

    public final long getCreationTime() {
        return this.creationTime;
    }

    public final String getFinishDate() {
        return this.finishDate;
    }

    public final long getFinishTime() {
        return this.finishTime;
    }

    public final long getLastActivityTime() {
        return this.lastActivityTime;
    }

    public final long getLastReadingTime() {
        return this.lastReadingTime;
    }

    public final int getStatus() {
        return this.status;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = ((this.book.hashCode() * 31) + this.status) * 31;
        boolean z = this.isRead;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        long j = this.creationTime;
        int i = (((iHashCode + r1) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.lastActivityTime;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.finishTime;
        int iA = i0.a(this.finishDate, (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31, 31);
        boolean z2 = this.isPinned;
        int i3 = (iA + (z2 ? 1 : z2)) * 31;
        long j4 = this.lastReadingTime;
        return i3 + ((int) (j4 ^ (j4 >>> 32)));
    }

    public final boolean isPinned() {
        return this.isPinned;
    }

    public final boolean isRead() {
        return this.isRead;
    }

    public String toString() {
        StringBuilder sbA = p12.a("Item(book=");
        sbA.append(this.book);
        sbA.append(", status=");
        sbA.append(this.status);
        sbA.append(", isRead=");
        sbA.append(this.isRead);
        sbA.append(", creationTime=");
        sbA.append(this.creationTime);
        sbA.append(", lastActivityTime=");
        sbA.append(this.lastActivityTime);
        sbA.append(", finishTime=");
        sbA.append(this.finishTime);
        sbA.append(", finishDate=");
        sbA.append(this.finishDate);
        sbA.append(", isPinned=");
        sbA.append(this.isPinned);
        sbA.append(", lastReadingTime=");
        sbA.append(this.lastReadingTime);
        sbA.append(')');
        return sbA.toString();
    }
}
