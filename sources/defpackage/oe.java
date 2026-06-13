package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class oe extends sa {
    public final int a;

    public oe(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oe) && this.a == ((oe) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return ui1.a(p12.a("AudioBookDownloadsRemovedColdEvent(bookId="), this.a, ')');
    }
}
