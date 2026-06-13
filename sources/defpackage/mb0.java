package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mb0 extends sa {
    public final d92 a;
    public final boolean b;

    public mb0(d92 d92Var, boolean z) {
        kb.f(d92Var, "notificationWrapper");
        this.a = d92Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mb0)) {
            return false;
        }
        mb0 mb0Var = (mb0) obj;
        return kb.a(this.a, mb0Var.a) && this.b == mb0Var.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final d92 n() {
        return this.a;
    }

    public final boolean o() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("CreateNotifColdEvent(notificationWrapper=");
        sbA.append(this.a);
        sbA.append(", showNotif=");
        return p0.b(sbA, this.b, ')');
    }
}
