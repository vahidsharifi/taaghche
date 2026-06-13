package defpackage;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public final class h93 {
    public pa0 a;
    public pa0 b;
    public pa0 c;
    public pa0 d;
    public gp0 e;
    public gp0 f;
    public gp0 g;
    public gp0 h;

    public h93() {
        this.a = b12.a();
        this.b = b12.a();
        this.c = b12.a();
        this.d = b12.a();
        this.e = new gp0();
        this.f = new gp0();
        this.g = new gp0();
        this.h = new gp0();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final boolean a() {
        boolean z = this.h.getClass().equals(gp0.class) && this.f.getClass().equals(gp0.class) && this.e.getClass().equals(gp0.class) && this.g.getClass().equals(gp0.class);
        pa0 pa0Var = this.a;
        float f = pa0Var.a;
        pa0 pa0Var2 = this.b;
        return z && ((pa0Var2.a > f ? 1 : (pa0Var2.a == f ? 0 : -1)) == 0 && (this.d.a > f ? 1 : (this.d.a == f ? 0 : -1)) == 0 && (this.c.a > f ? 1 : (this.c.a == f ? 0 : -1)) == 0) && ((pa0Var2 instanceof mz2) && (pa0Var instanceof mz2) && (this.c instanceof mz2) && (this.d instanceof mz2));
    }

    public final void b(pa0 pa0Var) {
        this.a = pa0Var.clone();
        this.b = pa0Var.clone();
        this.c = pa0Var.clone();
        this.d = pa0Var.clone();
    }

    public h93(h93 h93Var) {
        this.a = h93Var.a.clone();
        this.b = h93Var.b.clone();
        this.c = h93Var.c.clone();
        this.d = h93Var.d.clone();
        this.e = h93Var.e.clone();
        this.f = h93Var.f.clone();
        this.h = h93Var.h.clone();
        this.g = h93Var.g.clone();
    }
}
