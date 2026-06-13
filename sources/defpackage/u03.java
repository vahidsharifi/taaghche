package defpackage;

import defpackage.fl3;
import defpackage.gl3;
import defpackage.gu0;

/* JADX INFO: loaded from: classes.dex */
public final class u03 implements ul2 {
    public final ul2<m40> a;
    public final ul2<m40> b;
    public final ul2<du0> c;
    public final ul2<k23> d;

    public u03(ul2 ul2Var) {
        fl3 fl3Var = fl3.a.a;
        gl3 gl3Var = gl3.a.a;
        gu0 gu0Var = gu0.a.a;
        this.a = fl3Var;
        this.b = gl3Var;
        this.c = gu0Var;
        this.d = ul2Var;
    }

    @Override // defpackage.ul2
    public final Object get() {
        return new t03(this.a.get(), this.b.get(), this.c.get(), this.d.get());
    }
}
