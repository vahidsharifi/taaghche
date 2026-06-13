package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xe extends sa {
    public final int a;
    public final int b;

    public xe(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xe)) {
            return false;
        }
        xe xeVar = (xe) obj;
        return this.a == xeVar.a && this.b == xeVar.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("AudioFileDownloadStartedColdEvent(bookId=");
        sbA.append(this.a);
        sbA.append(", bookFileId=");
        return ui1.a(sbA, this.b, ')');
    }
}
