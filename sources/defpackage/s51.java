package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class s51 {
    private final int errorType;
    private String message;
    private final int status;

    public s51() {
        this(0, 0, null, 7, null);
    }

    public s51(int i, int i2, String str) {
        this.status = i;
        this.errorType = i2;
        this.message = str;
    }

    public final int getErrorType() {
        return this.errorType;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatus() {
        return this.status;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public /* synthetic */ s51(int i, int i2, String str, int i3, ah0 ah0Var) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str);
    }
}
