package defpackage;

import defpackage.fl3;
import defpackage.gl3;

/* JADX INFO: loaded from: classes.dex */
public final class to3 implements ul2 {
    public final ul2<m40> a;
    public final ul2<m40> b;
    public final ul2<w13> c;
    public final ul2<qr3> d;
    public final ul2<gx3> e;

    public to3(ul2 ul2Var, ul2 ul2Var2, ul2 ul2Var3) {
        fl3 fl3Var = fl3.a.a;
        gl3 gl3Var = gl3.a.a;
        this.a = fl3Var;
        this.b = gl3Var;
        this.c = ul2Var;
        this.d = ul2Var2;
        this.e = ul2Var3;
    }

    @Override // defpackage.ul2
    public final Object get() {
        return new ro3(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get());
    }
}
