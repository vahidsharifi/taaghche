package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class w22 {
    public x22 a;

    public final synchronized x22 a() {
        x22 x22Var = this.a;
        if (x22Var == null) {
            return null;
        }
        this.a = x22Var.a;
        return x22Var;
    }

    public final synchronized void b(int i) {
        x22 x22Var;
        while (true) {
            x22Var = this.a;
            if (x22Var == null || x22Var.b != i) {
                break;
            }
            this.a = x22Var.a;
            x22Var.d();
        }
        if (x22Var != null) {
            x22 x22Var2 = x22Var.a;
            while (x22Var2 != null) {
                x22 x22Var3 = x22Var2.a;
                if (x22Var2.b == i) {
                    x22Var.a = x22Var3;
                    x22Var2.d();
                } else {
                    x22Var = x22Var2;
                }
                x22Var2 = x22Var3;
            }
        }
    }

    public final synchronized void c(x22 x22Var) {
        x22 x22Var2 = this.a;
        if (x22Var2 == null) {
            this.a = x22Var;
            return;
        }
        while (true) {
            x22 x22Var3 = x22Var2.a;
            if (x22Var3 == null) {
                x22Var2.a = x22Var;
                return;
            }
            x22Var2 = x22Var3;
        }
    }
}
