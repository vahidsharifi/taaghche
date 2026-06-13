package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class cp1 {
    private final String tag;
    private final int tagID;

    public cp1(int i, String str) {
        kb.f(str, w61.COL_TAG);
        this.tagID = i;
        this.tag = str;
    }

    public static /* synthetic */ cp1 copy$default(cp1 cp1Var, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cp1Var.tagID;
        }
        if ((i2 & 2) != 0) {
            str = cp1Var.tag;
        }
        return cp1Var.copy(i, str);
    }

    public final int component1() {
        return this.tagID;
    }

    public final String component2() {
        return this.tag;
    }

    public final cp1 copy(int i, String str) {
        kb.f(str, w61.COL_TAG);
        return new cp1(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp1)) {
            return false;
        }
        cp1 cp1Var = (cp1) obj;
        return this.tagID == cp1Var.tagID && kb.a(this.tag, cp1Var.tag);
    }

    public final String getTag() {
        return this.tag;
    }

    public final int getTagID() {
        return this.tagID;
    }

    public int hashCode() {
        return this.tag.hashCode() + (this.tagID * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("Label(tagID=");
        sbA.append(this.tagID);
        sbA.append(", tag=");
        return b7.a(sbA, this.tag, ')');
    }
}
