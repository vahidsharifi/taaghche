package defpackage;

import android.content.Context;
import defpackage.fl3;
import defpackage.gl3;

/* JADX INFO: loaded from: classes.dex */
public final class wb0 implements ul2 {
    public final ul2<Context> a;
    public final ul2<m40> b;
    public final ul2<m40> c;

    public wb0(ul2 ul2Var) {
        fl3 fl3Var = fl3.a.a;
        gl3 gl3Var = gl3.a.a;
        this.a = ul2Var;
        this.b = fl3Var;
        this.c = gl3Var;
    }

    @Override // defpackage.ul2
    public final Object get() {
        return new vb0(this.a.get(), this.b.get(), this.c.get());
    }
}
