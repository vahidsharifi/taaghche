package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ne extends sa {
    public final int a;

    public ne(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ne) && this.a == ((ne) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return ui1.a(p12.a("AudioBookDownloadStartedColdEvent(bookId="), this.a, ')');
    }
}
