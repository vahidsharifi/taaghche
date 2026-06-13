package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class bp3 {
    private final String contact;
    private final boolean forceOtp;

    public bp3(String str, boolean z) {
        kb.f(str, "contact");
        this.contact = str;
        this.forceOtp = z;
    }

    public static /* synthetic */ bp3 copy$default(bp3 bp3Var, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bp3Var.contact;
        }
        if ((i & 2) != 0) {
            z = bp3Var.forceOtp;
        }
        return bp3Var.copy(str, z);
    }

    public final String component1() {
        return this.contact;
    }

    public final boolean component2() {
        return this.forceOtp;
    }

    public final bp3 copy(String str, boolean z) {
        kb.f(str, "contact");
        return new bp3(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp3)) {
            return false;
        }
        bp3 bp3Var = (bp3) obj;
        return kb.a(this.contact, bp3Var.contact) && this.forceOtp == bp3Var.forceOtp;
    }

    public final String getContact() {
        return this.contact;
    }

    public final boolean getForceOtp() {
        return this.forceOtp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.contact.hashCode() * 31;
        boolean z = this.forceOtp;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        StringBuilder sbA = p12.a("TryLoginRequest(contact=");
        sbA.append(this.contact);
        sbA.append(", forceOtp=");
        return p0.b(sbA, this.forceOtp, ')');
    }
}
