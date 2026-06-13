package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class rv1 extends sa {
    public final int a;

    public rv1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rv1) && this.a == ((rv1) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return ui1.a(p12.a("LoggedOutColdEvent(accountId="), this.a, ')');
    }
}
