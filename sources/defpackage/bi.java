package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class bi extends sa {
    public final String a;

    public bi(String str) {
        kb.f(str, "msg");
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bi) && kb.a(this.a, ((bi) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return b7.a(p12.a("BadContractColdEvent(msg="), this.a, ')');
    }
}
