package defpackage;

import android.content.Context;
import defpackage.fl3;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class rr3 implements ul2 {
    public final ul2<Context> a;
    public final ul2<rh> b;
    public final ul2<cu0> c;
    public final ul2<jx3> d;
    public final ul2<Executor> e;
    public final ul2<ei3> f;
    public final ul2<m40> g;

    public rr3(ul2 ul2Var, ul2 ul2Var2, ul2 ul2Var3, ul2 ul2Var4, ul2 ul2Var5, ul2 ul2Var6) {
        fl3 fl3Var = fl3.a.a;
        this.a = ul2Var;
        this.b = ul2Var2;
        this.c = ul2Var3;
        this.d = ul2Var4;
        this.e = ul2Var5;
        this.f = ul2Var6;
        this.g = fl3Var;
    }

    @Override // defpackage.ul2
    public final Object get() {
        return new qr3(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get(), this.g.get());
    }
}
