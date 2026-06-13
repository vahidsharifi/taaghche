package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class se extends sa {
    public final jp a;

    public se(jp jpVar) {
        kb.f(jpVar, "book");
        this.a = jpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof se) && kb.a(this.a, ((se) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("AudioBookUrlExpiredColdEvent(book=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }
}
