package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class bo1 extends nq1 {
    public tk0 device;
    public long lastFetchedNotificationId;
    public long remainingHighlightCount;
    public String signature;
    public String type;

    public bo1(String str, tk0 tk0Var, String str2, long j, String str3, long j2) {
        super(str, str3);
        this.type = "instantly";
        this.lastFetchedNotificationId = j;
        this.device = tk0Var;
        this.signature = str2;
        this.remainingHighlightCount = j2;
    }
}
