package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ow0 extends sa {
    public final String a;

    public ow0(String str) {
        kb.f(str, "url");
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ow0) && kb.a(this.a, ((ow0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return b7.a(p12.a("ExternalLinkColdEvent(url="), this.a, ')');
    }
}
