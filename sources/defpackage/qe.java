package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qe extends sa {
    public final int a;
    public final boolean b;

    public qe(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qe)) {
            return false;
        }
        qe qeVar = (qe) obj;
        return this.a == qeVar.a && this.b == qeVar.b;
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
        StringBuilder sbA = p12.a("AudioBookFilesDownloadStateChangedColdEvent(bookId=");
        sbA.append(this.a);
        sbA.append(", allDownloaded=");
        return p0.b(sbA, this.b, ')');
    }
}
