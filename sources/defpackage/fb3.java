package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fb3 extends sa {
    public final jp a;
    public final boolean b = false;

    public fb3(jp jpVar) {
        this.a = jpVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fb3)) {
            return false;
        }
        fb3 fb3Var = (fb3) obj;
        return kb.a(this.a, fb3Var.a) && this.b == fb3Var.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final int hashCode() {
        jp jpVar = this.a;
        int iHashCode = (jpVar == null ? 0 : jpVar.hashCode()) * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final String toString() {
        StringBuilder sbA = p12.a("ShowAudioBookTOCColdEvent(bookWrapper=");
        sbA.append(this.a);
        sbA.append(", isFromPlayer=");
        return p0.b(sbA, this.b, ')');
    }
}
