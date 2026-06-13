package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class z61 extends sa {
    public final String a;

    public z61(String str) {
        kb.f(str, "message");
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z61) && kb.a(this.a, ((z61) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return b7.a(p12.a("GoogleSignInColdEvent(message="), this.a, ')');
    }
}
