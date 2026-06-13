package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class kd2 {
    private final String code;
    private final String contact;

    public kd2(String str, String str2) {
        kb.f(str, "contact");
        kb.f(str2, "code");
        this.contact = str;
        this.code = str2;
    }

    public static /* synthetic */ kd2 copy$default(kd2 kd2Var, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = kd2Var.contact;
        }
        if ((i & 2) != 0) {
            str2 = kd2Var.code;
        }
        return kd2Var.copy(str, str2);
    }

    public final String component1() {
        return this.contact;
    }

    public final String component2() {
        return this.code;
    }

    public final kd2 copy(String str, String str2) {
        kb.f(str, "contact");
        kb.f(str2, "code");
        return new kd2(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd2)) {
            return false;
        }
        kd2 kd2Var = (kd2) obj;
        return kb.a(this.contact, kd2Var.contact) && kb.a(this.code, kd2Var.code);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getContact() {
        return this.contact;
    }

    public int hashCode() {
        return this.code.hashCode() + (this.contact.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("OtpRequest(contact=");
        sbA.append(this.contact);
        sbA.append(", code=");
        return b7.a(sbA, this.code, ')');
    }
}
