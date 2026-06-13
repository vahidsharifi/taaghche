package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class nf extends sa {
    public final boolean a;

    public nf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nf) && this.a == ((nf) obj).a;
    }

    public final int hashCode() {
        boolean z = this.a;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public final String toString() {
        return p0.b(p12.a("AudioPlayerServiceBoundColdEvent(bound="), this.a, ')');
    }
}
