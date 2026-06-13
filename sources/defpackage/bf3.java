package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class bf3 extends sa {
    public final int a;

    public bf3(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bf3) && this.a == ((bf3) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return ui1.a(p12.a("StatusInvokeKeepUpdateColdEvent(afterMinutes="), this.a, ')');
    }
}
