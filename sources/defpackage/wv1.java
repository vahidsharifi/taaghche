package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wv1 extends sa {
    public final String a;

    public wv1(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wv1) && kb.a(this.a, ((wv1) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return b7.a(p12.a("LoginFailedColdEvent(msg="), this.a, ')');
    }
}
