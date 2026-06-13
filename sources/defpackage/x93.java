package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x93 implements r90 {
    public final String a;
    public final int b;
    public final s7 c;
    public final boolean d;

    public x93(String str, int i, s7 s7Var, boolean z) {
        this.a = str;
        this.b = i;
        this.c = s7Var;
        this.d = z;
    }

    @Override // defpackage.r90
    public final b90 a(kx1 kx1Var, gj gjVar) {
        return new k93(kx1Var, gjVar, this);
    }

    public final String toString() {
        StringBuilder sbA = p12.a("ShapePath{name=");
        sbA.append(this.a);
        sbA.append(", index=");
        return ui1.a(sbA, this.b, '}');
    }
}
