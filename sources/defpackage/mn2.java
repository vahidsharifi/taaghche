package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mn2 implements Runnable {
    public final /* synthetic */ eo2 a;
    public final /* synthetic */ on2 b;

    public mn2(on2 on2Var, eo2 eo2Var) {
        this.b = on2Var;
        this.a = eo2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        on2 on2Var = this.b;
        eo2 eo2Var = this.a;
        int i = on2.Y;
        on2Var.k3(eo2Var);
        this.b.g3();
    }
}
