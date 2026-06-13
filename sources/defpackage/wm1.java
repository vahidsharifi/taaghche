package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class wm1 extends an1 implements q60 {
    public final boolean b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm1(um1 um1Var) {
        super(true);
        boolean z = true;
        G(um1Var);
        e20 e20VarB = B();
        f20 f20Var = e20VarB instanceof f20 ? (f20) e20VarB : null;
        if (f20Var == null) {
            z = false;
            break;
        }
        an1 an1VarS = f20Var.s();
        while (!an1VarS.w()) {
            e20 e20VarB2 = an1VarS.B();
            f20 f20Var2 = e20VarB2 instanceof f20 ? (f20) e20VarB2 : null;
            if (f20Var2 == null) {
                z = false;
                break;
            }
            an1VarS = f20Var2.s();
        }
        this.b = z;
    }

    @Override // defpackage.an1
    public final boolean w() {
        return this.b;
    }

    @Override // defpackage.an1
    public final boolean z() {
        return true;
    }
}
