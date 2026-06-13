package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class hx3 implements ul2 {
    public final ul2<Executor> a;
    public final ul2<cu0> b;
    public final ul2<jx3> c;
    public final ul2<ei3> d;

    public hx3(ul2<Executor> ul2Var, ul2<cu0> ul2Var2, ul2<jx3> ul2Var3, ul2<ei3> ul2Var4) {
        this.a = ul2Var;
        this.b = ul2Var2;
        this.c = ul2Var3;
        this.d = ul2Var4;
    }

    @Override // defpackage.ul2
    public final Object get() {
        return new gx3(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
