package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class t10 extends p51 implements Serializable {
    public String buttonText;
    public String coupon;
    private pk0 destination;
    public boolean hasPrize;
    public String imageUri;
    public String message;
    public boolean phoneNeeded;
    public String title;

    public pk0 getDestination() {
        if (this.destination == null) {
            pk0 pk0Var = new pk0();
            this.destination = pk0Var;
            pk0Var.type = 0;
        }
        return this.destination;
    }
}
