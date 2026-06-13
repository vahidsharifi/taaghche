package defpackage;

import defpackage.xg0;

/* JADX INFO: loaded from: classes2.dex */
public final class ga implements Runnable {
    public final /* synthetic */ la a;

    public ga(la laVar) {
        this.a = laVar;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.HashMap, java.util.Map<java.lang.String, xg0$a>] */
    @Override // java.lang.Runnable
    public final void run() {
        la laVar = this.a;
        xg0 xg0Var = laVar.j;
        xg0Var.b = laVar.c;
        if (xg0Var.j) {
            for (xg0.a aVar : xg0Var.d.values()) {
                if (aVar.f == xg0Var.g) {
                    xg0Var.c(aVar);
                }
            }
        }
        la laVar2 = this.a;
        laVar2.j.h(laVar2.n);
    }
}
