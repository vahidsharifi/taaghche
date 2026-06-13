package defpackage;

import android.content.Context;
import android.os.Build;
import defpackage.gl3;

/* JADX INFO: loaded from: classes.dex */
public final class e23 implements ul2 {
    public final ul2<Context> a;
    public final ul2<cu0> b;
    public final ul2<x13> c;
    public final ul2<m40> d;

    public e23(ul2 ul2Var, ul2 ul2Var2, ul2 ul2Var3) {
        gl3 gl3Var = gl3.a.a;
        this.a = ul2Var;
        this.b = ul2Var2;
        this.c = ul2Var3;
        this.d = gl3Var;
    }

    @Override // defpackage.ul2
    public final Object get() {
        Context context = this.a.get();
        cu0 cu0Var = this.b.get();
        x13 x13Var = this.c.get();
        return Build.VERSION.SDK_INT >= 21 ? new xm1(context, cu0Var, x13Var) : new q4(context, cu0Var, this.d.get(), x13Var);
    }
}
