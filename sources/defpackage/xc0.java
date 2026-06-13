package defpackage;

import android.content.Context;
import defpackage.nu0;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class xc0 extends so3 {
    public ul2<Executor> a = lm0.a(nu0.a.a);
    public ul2<Context> b;
    public wb0 c;
    public ul2 d;
    public l23 e;
    public ul2<t03> f;
    public ul2<x13> g;
    public ul2<jx3> h;
    public ul2<gi0> i;
    public ul2<qr3> j;
    public ul2<gx3> k;
    public ul2<ro3> l;

    public xc0(Context context) {
        if (context == null) {
            throw new NullPointerException("instance cannot be null");
        }
        yi1 yi1Var = new yi1(context);
        this.b = yi1Var;
        wb0 wb0Var = new wb0(yi1Var);
        this.c = wb0Var;
        this.d = lm0.a(new a32(yi1Var, wb0Var));
        l23 l23Var = new l23(this.b);
        this.e = l23Var;
        ul2<t03> ul2VarA = lm0.a(new u03(l23Var));
        this.f = ul2VarA;
        d23 d23Var = new d23();
        this.g = d23Var;
        ul2<Context> ul2Var = this.b;
        e23 e23Var = new e23(ul2Var, ul2VarA, d23Var);
        this.h = e23Var;
        ul2<Executor> ul2Var2 = this.a;
        ul2 ul2Var3 = this.d;
        hi0 hi0Var = new hi0(ul2Var2, ul2Var3, e23Var, ul2VarA, ul2VarA);
        this.i = hi0Var;
        rr3 rr3Var = new rr3(ul2Var, ul2Var3, ul2VarA, e23Var, ul2Var2, ul2VarA);
        this.j = rr3Var;
        hx3 hx3Var = new hx3(ul2Var2, ul2VarA, e23Var, ul2VarA);
        this.k = hx3Var;
        this.l = lm0.a(new to3(hi0Var, rr3Var, hx3Var));
    }
}
