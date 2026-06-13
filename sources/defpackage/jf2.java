package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jf2 {
    private final String contact;
    private final String password;

    public jf2(String str, String str2) {
        kb.f(str, "contact");
        kb.f(str2, "password");
        this.contact = str;
        this.password = str2;
    }

    public static /* synthetic */ jf2 copy$default(jf2 jf2Var, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = jf2Var.contact;
        }
        if ((i & 2) != 0) {
            str2 = jf2Var.password;
        }
        return jf2Var.copy(str, str2);
    }

    public final String component1() {
        return this.contact;
    }

    public final String component2() {
        return this.password;
    }

    public final jf2 copy(String str, String str2) {
        kb.f(str, "contact");
        kb.f(str2, "password");
        return new jf2(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jf2)) {
            return false;
        }
        jf2 jf2Var = (jf2) obj;
        return kb.a(this.contact, jf2Var.contact) && kb.a(this.password, jf2Var.password);
    }

    public final String getContact() {
        return this.contact;
    }

    public final String getPassword() {
        return this.password;
    }

    public int hashCode() {
        return this.password.hashCode() + (this.contact.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("PasswordRequest(contact=");
        sbA.append(this.contact);
        sbA.append(", password=");
        return b7.a(sbA, this.password, ')');
    }
}
