package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class v10 {
    public String buttonText;
    public String coupon;
    private pk0 destination;
    public String lastPrize;
    public String remainingSeconds;
    public int state;

    public pk0 getDestination() {
        if (this.destination == null) {
            pk0 pk0Var = new pk0();
            this.destination = pk0Var;
            pk0Var.type = 0;
        }
        return this.destination;
    }
}
