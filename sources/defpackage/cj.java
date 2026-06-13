package defpackage;

import io.realm.l;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cj {
    public final /* synthetic */ int a;
    public final y52 b;

    public cj(int i) {
        this.a = i;
        if (i == 1) {
            this.b = (y52) oa0.b();
            return;
        }
        if (i == 2) {
            this.b = (y52) oa0.b();
            return;
        }
        if (i == 3) {
            this.b = (y52) oa0.b();
        } else if (i != 4) {
            this.b = (y52) oa0.b();
        } else {
            this.b = (y52) oa0.b();
        }
    }

    public abstract Object a(jp jpVar, x90 x90Var);

    public abstract Object b(h43 h43Var, x90 x90Var);

    public abstract void c(l lVar, int[] iArr, rt0 rt0Var);

    public final void d(l lVar, Exception exc) {
        switch (this.a) {
            case 1:
                pa.d(exc);
                pa.i(exc);
                exc.printStackTrace();
                lVar.a();
                break;
            default:
                pa.d(exc);
                pa.i(exc);
                exc.printStackTrace();
                lVar.a();
                break;
        }
    }

    public abstract Object e(x90 x90Var);

    public abstract Object f(x90 x90Var);

    public final x52 g() {
        switch (this.a) {
        }
        return this.b;
    }

    public abstract void h(l lVar, gr1[] gr1VarArr, rt0 rt0Var);

    public abstract void i(l lVar, ep1 ep1Var);

    public abstract Object j(l lVar, cx3 cx3Var, x90 x90Var);

    public final vr2 k(l lVar) {
        switch (this.a) {
            case 0:
                kb.f(lVar, "realm");
                return lVar.m0(Cdo.class);
            case 1:
                kb.f(lVar, "realm");
                return lVar.m0(u23.class);
            default:
                kb.f(lVar, "realm");
                return lVar.m0(h43.class);
        }
    }
}
