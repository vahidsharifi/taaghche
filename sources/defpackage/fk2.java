package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class fk2 {
    private final boolean autoLogin;
    private final String errorMessage;
    private final boolean forceShowDialog;

    public fk2(String str, boolean z, boolean z2) {
        kb.f(str, "errorMessage");
        this.errorMessage = str;
        this.autoLogin = z;
        this.forceShowDialog = z2;
    }

    public final boolean getAutoLogin() {
        return this.autoLogin;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final boolean getForceShowDialog() {
        return this.forceShowDialog;
    }

    public /* synthetic */ fk2(String str, boolean z, boolean z2, int i, ah0 ah0Var) {
        this((i & 1) != 0 ? "" : str, z, z2);
    }
}
