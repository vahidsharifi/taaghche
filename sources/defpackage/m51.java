package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class m51 {
    public p1 actionConfig;
    public String color = "#000000";
    private pk0 destination;
    public String icon;
    public String title;

    public boolean equals(@Nullable Object obj) {
        m51 m51Var = (m51) obj;
        return m51Var.title.equals(this.title) && m51Var.icon.equals(this.icon) && m51Var.destination == this.destination;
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
