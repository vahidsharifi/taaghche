package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class re extends sa {
    public final jp a;

    public re(jp jpVar) {
        kb.f(jpVar, "book");
        this.a = jpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof re) && kb.a(this.a, ((re) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("AudioBookLinksUpdatedColdEvent(book=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }
}
