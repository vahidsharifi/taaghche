package defpackage;

import defpackage.gr2;

/* JADX INFO: loaded from: classes2.dex */
public final class ra2<E extends gr2> {
    public final E a;
    public final sa2 b;

    public ra2(E e, sa2 sa2Var) {
        this.a = e;
        this.b = sa2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ra2.class != obj.getClass()) {
            return false;
        }
        ra2 ra2Var = (ra2) obj;
        if (!this.a.equals(ra2Var.a)) {
            return false;
        }
        sa2 sa2Var = this.b;
        sa2 sa2Var2 = ra2Var.b;
        return sa2Var != null ? sa2Var.equals(sa2Var2) : sa2Var2 == null;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        sa2 sa2Var = this.b;
        return iHashCode + (sa2Var != null ? sa2Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("ObjectChange{object=");
        sbA.append(this.a);
        sbA.append(", changeset=");
        sbA.append(this.b);
        sbA.append('}');
        return sbA.toString();
    }
}
