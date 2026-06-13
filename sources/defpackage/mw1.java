package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class mw1 extends sa {
    public final vv1 a = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mw1) && kb.a(this.a, ((mw1) obj).a);
    }

    public final int hashCode() {
        vv1 vv1Var = this.a;
        if (vv1Var == null) {
            return 0;
        }
        return vv1Var.hashCode();
    }

    public final String toString() {
        StringBuilder sbA = p12.a("LoginNeededColdEvent(loginCallback=");
        sbA.append(this.a);
        sbA.append(')');
        return sbA.toString();
    }
}
