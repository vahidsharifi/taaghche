package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ca3 implements r90 {
    public final String a;
    public final int b;
    public final l7 c;
    public final l7 d;
    public final l7 e;
    public final boolean f;

    public ca3(String str, int i, l7 l7Var, l7 l7Var2, l7 l7Var3, boolean z) {
        this.a = str;
        this.b = i;
        this.c = l7Var;
        this.d = l7Var2;
        this.e = l7Var3;
        this.f = z;
    }

    @Override // defpackage.r90
    public final b90 a(kx1 kx1Var, gj gjVar) {
        return new xo3(gjVar, this);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("Trim Path: {start: ");
        sbA.append(this.c);
        sbA.append(", end: ");
        sbA.append(this.d);
        sbA.append(", offset: ");
        sbA.append(this.e);
        sbA.append("}");
        return sbA.toString();
    }
}
