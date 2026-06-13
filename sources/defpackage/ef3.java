package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ef3 extends sa {
    public final String a;

    public ef3(String str) {
        kb.f(str, "additionalData");
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ef3) && kb.a(this.a, ((ef3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return b7.a(p12.a("StatusUpdateSubscriptionColdEvent(additionalData="), this.a, ')');
    }
}
