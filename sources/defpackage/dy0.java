package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class dy0 {
    private final int bookId;
    private final int id;
    private final int sequenceNo;
    private final int size;
    private final int type;

    public dy0(int i, int i2, int i3, int i4, int i5) {
        this.id = i;
        this.size = i2;
        this.type = i3;
        this.bookId = i4;
        this.sequenceNo = i5;
    }

    public static /* synthetic */ dy0 copy$default(dy0 dy0Var, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = dy0Var.id;
        }
        if ((i6 & 2) != 0) {
            i2 = dy0Var.size;
        }
        int i7 = i2;
        if ((i6 & 4) != 0) {
            i3 = dy0Var.type;
        }
        int i8 = i3;
        if ((i6 & 8) != 0) {
            i4 = dy0Var.bookId;
        }
        int i9 = i4;
        if ((i6 & 16) != 0) {
            i5 = dy0Var.sequenceNo;
        }
        return dy0Var.copy(i, i7, i8, i9, i5);
    }

    public final int component1() {
        return this.id;
    }

    public final int component2() {
        return this.size;
    }

    public final int component3() {
        return this.type;
    }

    public final int component4() {
        return this.bookId;
    }

    public final int component5() {
        return this.sequenceNo;
    }

    public final dy0 copy(int i, int i2, int i3, int i4, int i5) {
        return new dy0(i, i2, i3, i4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy0)) {
            return false;
        }
        dy0 dy0Var = (dy0) obj;
        return this.id == dy0Var.id && this.size == dy0Var.size && this.type == dy0Var.type && this.bookId == dy0Var.bookId && this.sequenceNo == dy0Var.sequenceNo;
    }

    public final int getBookId() {
        return this.bookId;
    }

    public final int getId() {
        return this.id;
    }

    public final int getSequenceNo() {
        return this.sequenceNo;
    }

    public final int getSize() {
        return this.size;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((this.id * 31) + this.size) * 31) + this.type) * 31) + this.bookId) * 31) + this.sequenceNo;
    }

    public String toString() {
        StringBuilder sbA = p12.a("File(id=");
        sbA.append(this.id);
        sbA.append(", size=");
        sbA.append(this.size);
        sbA.append(", type=");
        sbA.append(this.type);
        sbA.append(", bookId=");
        sbA.append(this.bookId);
        sbA.append(", sequenceNo=");
        return ui1.a(sbA, this.sequenceNo, ')');
    }
}
