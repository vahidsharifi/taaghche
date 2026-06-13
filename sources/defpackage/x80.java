package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class x80 {
    private final String contact;

    public x80(String str) {
        kb.f(str, "contact");
        this.contact = str;
    }

    public static /* synthetic */ x80 copy$default(x80 x80Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = x80Var.contact;
        }
        return x80Var.copy(str);
    }

    public final String component1() {
        return this.contact;
    }

    public final x80 copy(String str) {
        kb.f(str, "contact");
        return new x80(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x80) && kb.a(this.contact, ((x80) obj).contact);
    }

    public final String getContact() {
        return this.contact;
    }

    public int hashCode() {
        return this.contact.hashCode();
    }

    public String toString() {
        return b7.a(p12.a("ContactRequest(contact="), this.contact, ')');
    }
}
