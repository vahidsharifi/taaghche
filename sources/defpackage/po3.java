package defpackage;

import defpackage.eh;
import defpackage.mo3;
import defpackage.vg;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class po3<T> implements ko3<T> {
    public final mo3 a;
    public final String b;
    public final nq0 c;
    public final eo3<T, byte[]> d;
    public final qo3 e;

    public po3(mo3 mo3Var, String str, nq0 nq0Var, eo3<T, byte[]> eo3Var, qo3 qo3Var) {
        this.a = mo3Var;
        this.b = str;
        this.c = nq0Var;
        this.d = eo3Var;
        this.e = qo3Var;
    }

    @Override // defpackage.ko3
    public final void schedule(it0<T> it0Var, uo3 uo3Var) {
        qo3 qo3Var = this.e;
        mo3 mo3Var = this.a;
        if (mo3Var == null) {
            throw new NullPointerException("Null transportContext");
        }
        String str = this.b;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        eo3<T, byte[]> eo3Var = this.d;
        if (eo3Var == null) {
            throw new NullPointerException("Null transformer");
        }
        nq0 nq0Var = this.c;
        if (nq0Var == null) {
            throw new NullPointerException("Null encoding");
        }
        ro3 ro3Var = (ro3) qo3Var;
        w13 w13Var = ro3Var.c;
        ug ugVar = (ug) it0Var;
        uk2 uk2Var = ugVar.b;
        mo3.a aVarA = mo3.a();
        aVarA.b(mo3Var.b());
        aVarA.c(uk2Var);
        eh.a aVar = (eh.a) aVarA;
        aVar.b = mo3Var.c();
        mo3 mo3VarA = aVar.a();
        vg.b bVar = new vg.b();
        bVar.f = new HashMap();
        bVar.f(ro3Var.a.a());
        bVar.h(ro3Var.b.a());
        bVar.g(str);
        bVar.e(new kq0(nq0Var, eo3Var.apply(ugVar.a)));
        bVar.b = null;
        w13Var.a(mo3VarA, bVar.c(), uo3Var);
    }

    @Override // defpackage.ko3
    public final void send(it0<T> it0Var) {
        schedule(it0Var, a8.d);
    }
}
