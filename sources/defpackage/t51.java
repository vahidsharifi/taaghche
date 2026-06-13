package defpackage;

import defpackage.s51;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t51<T extends s51> implements r80<ox2<T>> {
    public final w8 a;
    public final g60 b;
    public final kx3 c;
    public final boolean d;

    public t51(w8 w8Var, g60 g60Var, kx3 kx3Var, boolean z) {
        kb.f(w8Var, "apiProvider");
        kb.f(g60Var, "commonServiceProxy");
        kb.f(kx3Var, "workerManager");
        this.a = w8Var;
        this.b = g60Var;
        this.c = kx3Var;
        this.d = z;
    }

    public abstract void a();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.r80
    public final void accept(Object obj) {
        s51 s51Var;
        ox2 ox2Var = (ox2) obj;
        jq3 jq3Var = null;
        if (ox2Var != null && (s51Var = (s51) ox2Var.b) != null) {
            if (ox2Var.b()) {
                if (s51Var.getStatus() != 0 && this.d) {
                    return;
                }
                int status = s51Var.getStatus();
                if (status == 0) {
                    c(s51Var);
                } else if (status == 1) {
                    b(s51Var);
                } else if (status == 2) {
                    c72 c72Var = this.a.a;
                    c72Var.getClass();
                    c72Var.b = "";
                    this.b.s(null, 0L);
                    this.b.p(g1.LoggedOutState());
                    this.c.e(true);
                    d();
                } else if (status == 3) {
                    this.b.d.d(new mw1());
                    e();
                }
            }
            jq3Var = jq3.a;
        }
        if (jq3Var == null) {
            a();
        }
    }

    public abstract void b(T t);

    public abstract void c(T t);

    public void d() {
    }

    public void e() {
    }
}
