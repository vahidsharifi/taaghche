package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class cp3 extends s51 {
    private final boolean loginWithPassword;

    public cp3(boolean z) {
        super(0, 0, null, 7, null);
        this.loginWithPassword = z;
    }

    public static /* synthetic */ cp3 copy$default(cp3 cp3Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = cp3Var.loginWithPassword;
        }
        return cp3Var.copy(z);
    }

    public final boolean component1() {
        return this.loginWithPassword;
    }

    public final cp3 copy(boolean z) {
        return new cp3(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cp3) && this.loginWithPassword == ((cp3) obj).loginWithPassword;
    }

    public final boolean getLoginWithPassword() {
        return this.loginWithPassword;
    }

    public int hashCode() {
        boolean z = this.loginWithPassword;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    public String toString() {
        return p0.b(p12.a("TryLoginResponse(loginWithPassword="), this.loginWithPassword, ')');
    }
}
