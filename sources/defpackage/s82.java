package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class s82 {
    private final String code;
    private final String newPass;

    public s82(String str, String str2) {
        kb.f(str, "code");
        kb.f(str2, "newPass");
        this.code = str;
        this.newPass = str2;
    }

    public static /* synthetic */ s82 copy$default(s82 s82Var, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = s82Var.code;
        }
        if ((i & 2) != 0) {
            str2 = s82Var.newPass;
        }
        return s82Var.copy(str, str2);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.newPass;
    }

    public final s82 copy(String str, String str2) {
        kb.f(str, "code");
        kb.f(str2, "newPass");
        return new s82(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s82)) {
            return false;
        }
        s82 s82Var = (s82) obj;
        return kb.a(this.code, s82Var.code) && kb.a(this.newPass, s82Var.newPass);
    }

    public final String getCode() {
        return this.code;
    }

    public final String getNewPass() {
        return this.newPass;
    }

    public int hashCode() {
        return this.newPass.hashCode() + (this.code.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("NewChangePassRequest(code=");
        sbA.append(this.code);
        sbA.append(", newPass=");
        return b7.a(sbA, this.newPass, ')');
    }
}
