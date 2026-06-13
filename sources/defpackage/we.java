package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class we extends sa {
    public final int a;
    public final int b;

    public we(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof we)) {
            return false;
        }
        we weVar = (we) obj;
        return this.a == weVar.a && this.b == weVar.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("AudioFileDownloadFinishedColdEvent(bookId=");
        sbA.append(this.a);
        sbA.append(", fileId=");
        return ui1.a(sbA, this.b, ')');
    }
}
