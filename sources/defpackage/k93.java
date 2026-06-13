package defpackage;

import android.graphics.Path;
import defpackage.ej;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class k93 implements nf2, ej.a {
    public final boolean b;
    public final kx1 c;
    public final ej<?, Path> d;
    public boolean e;
    public final Path a = new Path();
    public r70 f = new r70();

    public k93(kx1 kx1Var, gj gjVar, x93 x93Var) {
        x93Var.getClass();
        this.b = x93Var.d;
        this.c = kx1Var;
        ej<l93, Path> ejVarA = x93Var.c.a();
        this.d = (r93) ejVarA;
        gjVar.d(ejVarA);
        ejVarA.a(this);
    }

    @Override // ej.a
    public final void a() {
        this.e = false;
        this.c.invalidateSelf();
    }

    @Override // defpackage.b90
    public final void b(List<b90> list, List<b90> list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            b90 b90Var = (b90) arrayList.get(i);
            if (b90Var instanceof xo3) {
                xo3 xo3Var = (xo3) b90Var;
                if (xo3Var.c == 1) {
                    this.f.a(xo3Var);
                    xo3Var.d(this);
                }
            }
            i++;
        }
    }

    @Override // defpackage.nf2
    public final Path getPath() {
        if (this.e) {
            return this.a;
        }
        this.a.reset();
        if (this.b) {
            this.e = true;
            return this.a;
        }
        this.a.set(this.d.f());
        this.a.setFillType(Path.FillType.EVEN_ODD);
        this.f.b(this.a);
        this.e = true;
        return this.a;
    }
}
