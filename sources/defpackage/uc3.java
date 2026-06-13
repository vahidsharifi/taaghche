package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class uc3 {
    private final String websiteSession;

    public uc3(String str) {
        kb.f(str, "websiteSession");
        this.websiteSession = str;
    }

    public static /* synthetic */ uc3 copy$default(uc3 uc3Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = uc3Var.websiteSession;
        }
        return uc3Var.copy(str);
    }

    public final String component1() {
        return this.websiteSession;
    }

    public final uc3 copy(String str) {
        kb.f(str, "websiteSession");
        return new uc3(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof uc3) && kb.a(this.websiteSession, ((uc3) obj).websiteSession);
    }

    public final String getWebsiteSession() {
        return this.websiteSession;
    }

    public int hashCode() {
        return this.websiteSession.hashCode();
    }

    public String toString() {
        return b7.a(p12.a("SmartLoginRequest(websiteSession="), this.websiteSession, ')');
    }
}
