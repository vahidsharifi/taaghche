package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class jj1 extends hj1 implements p40<Integer> {
    public static final a d = new a();
    public static final jj1 e = new jj1(1, 0);

    public static final class a {
    }

    public jj1(int i, int i2) {
        super(i, i2, 1);
    }

    public final boolean c(int i) {
        return this.a <= i && i <= this.b;
    }

    @Override // defpackage.p40
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Integer getEndInclusive() {
        return Integer.valueOf(this.b);
    }

    @Override // defpackage.p40
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final Integer getStart() {
        return Integer.valueOf(this.a);
    }

    @Override // defpackage.hj1
    public final boolean equals(Object obj) {
        if (obj instanceof jj1) {
            if (!isEmpty() || !((jj1) obj).isEmpty()) {
                jj1 jj1Var = (jj1) obj;
                if (this.a != jj1Var.a || this.b != jj1Var.b) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.hj1
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.a * 31) + this.b;
    }

    @Override // defpackage.hj1
    public final boolean isEmpty() {
        return this.a > this.b;
    }

    @Override // defpackage.hj1
    public final String toString() {
        return this.a + ".." + this.b;
    }
}
