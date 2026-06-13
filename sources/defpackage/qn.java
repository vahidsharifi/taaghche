package defpackage;

import defpackage.sn;

/* JADX INFO: loaded from: classes2.dex */
public final class qn implements Runnable {
    public final /* synthetic */ eo2 a;
    public final /* synthetic */ sn.a b;

    public qn(sn.a aVar, eo2 eo2Var) {
        this.b = aVar;
        this.a = eo2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Runnable runnable;
        sn snVar = sn.this;
        snVar.notifyItemRemoved(snVar.b.indexOf(this.a));
        sn.this.b.remove(this.a);
        if (sn.this.b.size() != 0 || (runnable = sn.this.d) == null) {
            return;
        }
        runnable.run();
    }
}
