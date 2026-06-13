package defpackage;

import defpackage.xg0;

/* JADX INFO: loaded from: classes2.dex */
public final class wg0 implements Runnable {
    public final /* synthetic */ xg0.a a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xg0 c;

    public wg0(xg0 xg0Var, xg0.a aVar, int i) {
        this.c = xg0Var;
        this.a = aVar;
        this.b = i;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.HashMap, java.util.Map<java.lang.String, xg0$a>] */
    @Override // java.lang.Runnable
    public final void run() {
        xg0 xg0Var = this.c;
        xg0.a aVar = this.a;
        if (this.b == xg0Var.m && aVar == xg0Var.d.get(aVar.a)) {
            xg0Var.c(aVar);
        }
    }
}
