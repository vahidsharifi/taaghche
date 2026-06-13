package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class tx {
    private final int id;
    private final int parent;
    private final String title;

    public tx(int i, int i2, String str) {
        kb.f(str, "title");
        this.id = i;
        this.parent = i2;
        this.title = str;
    }

    public static /* synthetic */ tx copy$default(tx txVar, int i, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = txVar.id;
        }
        if ((i3 & 2) != 0) {
            i2 = txVar.parent;
        }
        if ((i3 & 4) != 0) {
            str = txVar.title;
        }
        return txVar.copy(i, i2, str);
    }

    public final int component1() {
        return this.id;
    }

    public final int component2() {
        return this.parent;
    }

    public final String component3() {
        return this.title;
    }

    public final tx copy(int i, int i2, String str) {
        kb.f(str, "title");
        return new tx(i, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tx)) {
            return false;
        }
        tx txVar = (tx) obj;
        return this.id == txVar.id && this.parent == txVar.parent && kb.a(this.title, txVar.title);
    }

    public final int getId() {
        return this.id;
    }

    public final int getParent() {
        return this.parent;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.title.hashCode() + (((this.id * 31) + this.parent) * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("Category(id=");
        sbA.append(this.id);
        sbA.append(", parent=");
        sbA.append(this.parent);
        sbA.append(", title=");
        return b7.a(sbA, this.title, ')');
    }
}
