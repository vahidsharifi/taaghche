package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class hi0 implements ul2 {
    public final ul2<Executor> a;
    public final ul2<rh> b;
    public final ul2<jx3> c;
    public final ul2<cu0> d;
    public final ul2<ei3> e;

    public hi0(ul2<Executor> ul2Var, ul2<rh> ul2Var2, ul2<jx3> ul2Var3, ul2<cu0> ul2Var4, ul2<ei3> ul2Var5) {
        this.a = ul2Var;
        this.b = ul2Var2;
        this.c = ul2Var3;
        this.d = ul2Var4;
        this.e = ul2Var5;
    }

    @Override // defpackage.ul2
    public final Object get() {
        return new gi0(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
