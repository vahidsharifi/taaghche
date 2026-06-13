package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class df3 extends sa {
    public final String a;

    public df3(String str) {
        kb.f(str, "additionalData");
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof df3) && kb.a(this.a, ((df3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return b7.a(p12.a("StatusUpdateAccountColdEvent(additionalData="), this.a, ')');
    }
}
