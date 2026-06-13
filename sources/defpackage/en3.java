package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class en3 {

    @j83("id")
    private final int id;

    @j83("title")
    private final String title;

    @j83("type")
    private final String type;

    public en3(int i, String str, String str2) {
        kb.f(str, "title");
        kb.f(str2, "type");
        this.id = i;
        this.title = str;
        this.type = str2;
    }

    public static /* synthetic */ en3 copy$default(en3 en3Var, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = en3Var.id;
        }
        if ((i2 & 2) != 0) {
            str = en3Var.title;
        }
        if ((i2 & 4) != 0) {
            str2 = en3Var.type;
        }
        return en3Var.copy(i, str, str2);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.type;
    }

    public final en3 copy(int i, String str, String str2) {
        kb.f(str, "title");
        kb.f(str2, "type");
        return new en3(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof en3)) {
            return false;
        }
        en3 en3Var = (en3) obj;
        return this.id == en3Var.id && kb.a(this.title, en3Var.title) && kb.a(this.type, en3Var.type);
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + i0.a(this.title, this.id * 31, 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("TransactionBook(id=");
        sbA.append(this.id);
        sbA.append(", title=");
        sbA.append(this.title);
        sbA.append(", type=");
        return b7.a(sbA, this.type, ')');
    }
}
