package defpackage;

import defpackage.gu;

/* JADX INFO: loaded from: classes3.dex */
public abstract class pl2 extends gu implements ao1 {
    public pl2(Object obj) {
        super(obj, je0.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", true);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pl2) {
            pl2 pl2Var = (pl2) obj;
            return c().equals(pl2Var.c()) && this.d.equals(pl2Var.d) && this.e.equals(pl2Var.e) && kb.a(this.b, pl2Var.b);
        }
        if (obj instanceof ao1) {
            return obj.equals(a());
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + i0.a(this.d, c().hashCode() * 31, 31);
    }

    public final String toString() {
        tn1 tn1VarA = a();
        return tn1VarA != this ? tn1VarA.toString() : h0.a(p12.a("property "), this.d, " (Kotlin reflection is not available)");
    }

    public pl2() {
        super(gu.a.a, null, null, null, false);
    }
}
