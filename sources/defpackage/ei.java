package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ei {
    private p1 actionConfig;
    public String backgroundColor;
    private pk0 destination;
    public String footer;
    public String imageUrl;
    public String subfooter;
    public String videoUrl;

    public p1 getActionConfig() {
        if (this.actionConfig == null) {
            this.actionConfig = new p1();
        }
        return this.actionConfig;
    }

    public pk0 getDestination() {
        if (this.destination == null) {
            pk0 pk0Var = new pk0();
            this.destination = pk0Var;
            pk0Var.type = 0;
        }
        return this.destination;
    }
}
