package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class pe extends sa {
    public final int a;

    public pe(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pe) && this.a == ((pe) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return ui1.a(p12.a("AudioBookFileResponseCodeColdEvent(code="), this.a, ')');
    }
}
