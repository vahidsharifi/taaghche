package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class vy0 {
    public boolean a;

    public vy0() {
        this(false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vy0) && this.a == ((vy0) obj).a;
    }

    public final int hashCode() {
        boolean z = this.a;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public final String toString() {
        return p0.b(p12.a("FireWrapper(fired="), this.a, ')');
    }

    public vy0(boolean z) {
        this.a = z;
    }
}
