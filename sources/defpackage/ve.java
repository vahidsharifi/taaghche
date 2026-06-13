package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ve extends sa {
    public final int a;
    public final int b;

    public ve(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ve)) {
            return false;
        }
        ve veVar = (ve) obj;
        return this.a == veVar.a && this.b == veVar.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("AudioFileDownloadDeletedColdEvent(bookId=");
        sbA.append(this.a);
        sbA.append(", bookFileId=");
        return ui1.a(sbA, this.b, ')');
    }
}
