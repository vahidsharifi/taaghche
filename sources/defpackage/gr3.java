package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gr3 extends sa {
    public String a;
    public String b;

    public gr3(String str, String str2) {
        kb.f(str, "msg");
        kb.f(str2, "url");
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr3)) {
            return false;
        }
        gr3 gr3Var = (gr3) obj;
        return kb.a(this.a, gr3Var.a) && kb.a(this.b, gr3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("UpdateDialogColdEvent(msg=");
        sbA.append(this.a);
        sbA.append(", url=");
        return b7.a(sbA, this.b, ')');
    }
}
