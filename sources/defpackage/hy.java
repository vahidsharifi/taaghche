package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class hy implements Serializable {
    private static final long serialVersionUID = -3631075614693757768L;
    public List<hy> children;
    public String color;
    private pk0 destination;

    @j83("icon")
    public String iconUrl;
    public int id;
    public int parent;
    public String title;
    public int viewType;

    public hy() {
    }

    public void addChild(hy hyVar) {
        if (this.children == null) {
            this.children = new ArrayList();
        }
        this.children.add(hyVar);
    }

    public pk0 getDestination() {
        if (this.destination == null) {
            pk0 pk0Var = new pk0();
            this.destination = pk0Var;
            pk0Var.type = 0;
        }
        return this.destination;
    }

    public void setDestination(pk0 pk0Var) {
        this.destination = pk0Var;
    }

    public hy(int i, pk0 pk0Var, int i2, String str, String str2, String str3, int i3) {
        this.id = i;
        this.destination = pk0Var;
        this.parent = i2;
        this.title = str;
        this.color = str2;
        this.iconUrl = str3;
        this.viewType = i3;
    }
}
