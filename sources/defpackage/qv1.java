package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qv1 extends sa {
    public final int a;
    public final int b;

    public qv1(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qv1)) {
            return false;
        }
        qv1 qv1Var = (qv1) obj;
        return this.a == qv1Var.a && this.b == qv1Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + this.b;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("LoggedInColdEvent(currentAccountId=");
        sbA.append(this.a);
        sbA.append(", lastLoggedInAccountId=");
        return ui1.a(sbA, this.b, ')');
    }
}
