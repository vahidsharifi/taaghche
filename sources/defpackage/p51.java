package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class p51 extends gk2 {
    private Boolean isSuccess;
    private String message;
    private String oldPassword;
    private Boolean phoneNeeded;
    private Boolean sessionSaved;
    private Boolean setPassword;
    private Boolean showDialog;
    private fh3 subscriptionInfo;

    public p51() {
        this(null, null, 0L, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public /* synthetic */ p51(String str, String str2, long j, ki3[] ki3VarArr, Boolean bool, String str3, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, fh3 fh3Var, String str4, int i, ah0 ah0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? null : ki3VarArr, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : bool2, (i & 128) != 0 ? null : bool3, (i & 256) != 0 ? null : bool4, (i & 512) != 0 ? null : bool5, (i & 1024) != 0 ? null : fh3Var, (i & 2048) == 0 ? str4 : null);
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getOldPassword() {
        return this.oldPassword;
    }

    public final Boolean getPhoneNeeded() {
        return this.phoneNeeded;
    }

    public final Boolean getSessionSaved() {
        return this.sessionSaved;
    }

    public final Boolean getSetPassword() {
        return this.setPassword;
    }

    public final Boolean getShowDialog() {
        return this.showDialog;
    }

    public final fh3 getSubscriptionInfo() {
        return this.subscriptionInfo;
    }

    public final Boolean isSuccess() {
        return this.isSuccess;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setOldPassword(String str) {
        this.oldPassword = str;
    }

    public final void setPhoneNeeded(Boolean bool) {
        this.phoneNeeded = bool;
    }

    public final void setSessionSaved(Boolean bool) {
        this.sessionSaved = bool;
    }

    public final void setSetPassword(Boolean bool) {
        this.setPassword = bool;
    }

    public final void setShowDialog(Boolean bool) {
        this.showDialog = bool;
    }

    public final void setSubscriptionInfo(fh3 fh3Var) {
        this.subscriptionInfo = fh3Var;
    }

    public final void setSuccess(Boolean bool) {
        this.isSuccess = bool;
    }

    public p51(String str, String str2, long j, ki3[] ki3VarArr, Boolean bool, String str3, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, fh3 fh3Var, String str4) {
        super(str, str2, j, ki3VarArr);
        this.isSuccess = bool;
        this.message = str3;
        this.sessionSaved = bool2;
        this.setPassword = bool3;
        this.phoneNeeded = bool4;
        this.showDialog = bool5;
        this.subscriptionInfo = fh3Var;
        this.oldPassword = str4;
    }
}
