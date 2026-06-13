package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dp extends fc {
    public final jp a;

    public dp(jp jpVar) {
        this.a = jpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dp) && kb.a(this.a, ((dp) obj).a);
    }

    public final int hashCode() {
        jp jpVar = this.a;
        if (jpVar == null) {
            return 0;
        }
        return jpVar.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("BookMarkDeletedHotEvent(bookWrapper=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }
}
