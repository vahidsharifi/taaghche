package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class cp2 {
    public static final a Companion = new a(null);
    public static final String TYPE_ADD = "Add";
    public static final String TYPE_PIN = "Pin";
    public static final String TYPE_REMOVE = "Remove";
    public static final String TYPE_UNPIN = "Unpin";
    private final int bookId;
    private final String type;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ah0 ah0Var) {
            this();
        }
    }

    public cp2(int i, String str) {
        kb.f(str, "type");
        this.bookId = i;
        this.type = str;
    }

    public static /* synthetic */ cp2 copy$default(cp2 cp2Var, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = cp2Var.bookId;
        }
        if ((i2 & 2) != 0) {
            str = cp2Var.type;
        }
        return cp2Var.copy(i, str);
    }

    public final int component1() {
        return this.bookId;
    }

    public final String component2() {
        return this.type;
    }

    public final cp2 copy(int i, String str) {
        kb.f(str, "type");
        return new cp2(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp2)) {
            return false;
        }
        cp2 cp2Var = (cp2) obj;
        return this.bookId == cp2Var.bookId && kb.a(this.type, cp2Var.type);
    }

    public final int getBookId() {
        return this.bookId;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + (this.bookId * 31);
    }

    public String toString() {
        StringBuilder sbA = p12.a("ReadingDeskBodyItem(bookId=");
        sbA.append(this.bookId);
        sbA.append(", type=");
        return b7.a(sbA, this.type, ')');
    }
}
