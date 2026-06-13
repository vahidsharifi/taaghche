package defpackage;

import defpackage.v62;

/* JADX INFO: loaded from: classes2.dex */
public final class x62 implements Runnable {
    public final /* synthetic */ d92 a;
    public final /* synthetic */ v62.b b;

    public x62(v62.b bVar, d92 d92Var) {
        this.b = bVar;
        this.a = d92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v62 v62Var = v62.this;
        d92 d92Var = this.a;
        int i = v62.S;
        v62Var.k3(d92Var);
        if (v62.this.X2() == 0) {
            v62.this.n3();
        }
    }
}
