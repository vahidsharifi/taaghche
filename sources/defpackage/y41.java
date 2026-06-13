package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class y41 extends gu implements x41, wn1 {
    public final int g;
    public final int h;

    public y41(int i, Object obj, Class cls, String str, String str2) {
        super(obj, cls, str, str2, false);
        this.g = i;
        this.h = 0;
    }

    @Override // defpackage.gu
    public final tn1 b() {
        at2.a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y41) {
            y41 y41Var = (y41) obj;
            return this.d.equals(y41Var.d) && this.e.equals(y41Var.e) && this.h == y41Var.h && this.g == y41Var.g && kb.a(this.b, y41Var.b) && kb.a(c(), y41Var.c());
        }
        if (obj instanceof wn1) {
            return obj.equals(a());
        }
        return false;
    }

    @Override // defpackage.x41
    public final int getArity() {
        return this.g;
    }

    public final int hashCode() {
        return this.e.hashCode() + i0.a(this.d, c() == null ? 0 : c().hashCode() * 31, 31);
    }

    public final String toString() {
        tn1 tn1VarA = a();
        return tn1VarA != this ? tn1VarA.toString() : "<init>".equals(this.d) ? "constructor (Kotlin reflection is not available)" : h0.a(p12.a("function "), this.d, " (Kotlin reflection is not available)");
    }
}
