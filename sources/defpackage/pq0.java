package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pq0 extends fc {
    public final int a;
    public final int b;

    public pq0(int i, int i2) {
        s6.c(i2, "bookType");
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pq0)) {
            return false;
        }
        pq0 pq0Var = (pq0) obj;
        return this.a == pq0Var.a && this.b == pq0Var.b;
    }

    public final int hashCode() {
        return t6.b(this.b) + (this.a * 31);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("EndReaderHotEvent(bookId=");
        sbA.append(this.a);
        sbA.append(", bookType=");
        sbA.append(i0.e(this.b));
        sbA.append(')');
        return sbA.toString();
    }
}
