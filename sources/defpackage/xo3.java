package defpackage;

import defpackage.ej;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class xo3 implements b90, ej.a {
    public final boolean a;
    public final List<ej.a> b = new ArrayList();
    public final int c;
    public final ej<?, Float> d;
    public final ej<?, Float> e;
    public final ej<?, Float> f;

    public xo3(gj gjVar, ca3 ca3Var) {
        ca3Var.getClass();
        this.a = ca3Var.f;
        this.c = ca3Var.b;
        ej<Float, Float> ejVarA = ca3Var.c.a();
        this.d = (gz0) ejVarA;
        ej<Float, Float> ejVarA2 = ca3Var.d.a();
        this.e = (gz0) ejVarA2;
        ej<Float, Float> ejVarA3 = ca3Var.e.a();
        this.f = (gz0) ejVarA3;
        gjVar.d(ejVarA);
        gjVar.d(ejVarA2);
        gjVar.d(ejVarA3);
        ejVarA.a(this);
        ejVarA2.a(this);
        ejVarA3.a(this);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.ArrayList, java.util.List<ej$a>] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.List<ej$a>] */
    @Override // ej.a
    public final void a() {
        for (int i = 0; i < this.b.size(); i++) {
            ((ej.a) this.b.get(i)).a();
        }
    }

    @Override // defpackage.b90
    public final void b(List<b90> list, List<b90> list2) {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList, java.util.List<ej$a>] */
    public final void d(ej.a aVar) {
        this.b.add(aVar);
    }
}
