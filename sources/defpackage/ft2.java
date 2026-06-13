package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ft2 extends sa {
    public final int a;

    public ft2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ft2) && this.a == ((ft2) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return ui1.a(p12.a("RefreshedBookLinksColdEvent(bookId="), this.a, ')');
    }
}
