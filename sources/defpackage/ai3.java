package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ai3 {
    public final Integer a;
    public final Integer b;

    public ai3(kl3 kl3Var) {
        this.a = Integer.valueOf(Math.round(kl3Var.a));
        this.b = Integer.valueOf(Math.round(kl3Var.b));
    }

    public final String a(ai3 ai3Var) {
        return new ai3(this.a.intValue() - ai3Var.a.intValue(), this.b.intValue() - ai3Var.b.intValue()).toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ai3.class != obj.getClass()) {
            return false;
        }
        ai3 ai3Var = (ai3) obj;
        if (this.a.equals(ai3Var.a)) {
            return this.b.equals(ai3Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a + "," + this.b;
    }

    public ai3(int i, int i2) {
        this.a = Integer.valueOf(i);
        this.b = Integer.valueOf(i2);
    }
}
