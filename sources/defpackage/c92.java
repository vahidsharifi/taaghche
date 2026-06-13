package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class c92 extends s51 {
    private final g1 account;
    private final x83 sessionInfo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c92(g1 g1Var, x83 x83Var) {
        super(0, 0, null, 7, null);
        kb.f(g1Var, Cdo.COL_ACCOUNT);
        kb.f(x83Var, "sessionInfo");
        this.account = g1Var;
        this.sessionInfo = x83Var;
    }

    public static /* synthetic */ c92 copy$default(c92 c92Var, g1 g1Var, x83 x83Var, int i, Object obj) {
        if ((i & 1) != 0) {
            g1Var = c92Var.account;
        }
        if ((i & 2) != 0) {
            x83Var = c92Var.sessionInfo;
        }
        return c92Var.copy(g1Var, x83Var);
    }

    public final g1 component1() {
        return this.account;
    }

    public final x83 component2() {
        return this.sessionInfo;
    }

    public final c92 copy(g1 g1Var, x83 x83Var) {
        kb.f(g1Var, Cdo.COL_ACCOUNT);
        kb.f(x83Var, "sessionInfo");
        return new c92(g1Var, x83Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c92)) {
            return false;
        }
        c92 c92Var = (c92) obj;
        return kb.a(this.account, c92Var.account) && kb.a(this.sessionInfo, c92Var.sessionInfo);
    }

    public final g1 getAccount() {
        return this.account;
    }

    public final x83 getSessionInfo() {
        return this.sessionInfo;
    }

    public int hashCode() {
        return this.sessionInfo.hashCode() + (this.account.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("NewLoginResponse(account=");
        sbA.append(this.account);
        sbA.append(", sessionInfo=");
        sbA.append(this.sessionInfo);
        sbA.append(')');
        return sbA.toString();
    }
}
